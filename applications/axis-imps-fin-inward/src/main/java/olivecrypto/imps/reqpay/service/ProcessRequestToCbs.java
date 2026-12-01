package olivecrypto.imps.reqpay.service;

import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.PayUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class ProcessRequestToCbs {

	private static final String INVALID_MAS = ResultCode.INVALID_MAS;
	private static final String TXN_SUCCESS = ResultCode.TXN_SUCESS;
	private static final String ISSUER_INOPERATIVE = ResultCode.ISSUER_INOPERATIVE;

	private  AxisHandler axisHandler;
	private  ValidateSchemeCodesService validateSchemeCodesService;
	private  PrepareAndSendRespPayService prepareAndSendRespPayService;
	private  PropertyService propertyService;
	private  SMSSenderService senderService;
	private  PaymentPostingService paymentPostingService;
	private  CbsResponseCodeMapService cbsResponseCodeMapService;
	private  AccTypeValidationService accTypeValidationService;
	private TranLogService tranLogService;
	private ValidateFirSchemeCodesService validateFirSchemeCodes;
	private InwardFinKillService finKillService;

	private long cbstimeout;
	private String targetMux;
	private String nreAndnro;
	private Set<String> nreNroSet;

	@PostConstruct
	public void init() {
		cbstimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.timeout").getPropertyValue());
		targetMux = propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux").getPropertyValue();
		nreAndnro = propertyService.findBySourceAndPropertyName("nre.nro", "schemcode").getPropertyValue();
		nreNroSet = Arrays.stream(nreAndnro.split(",")).map(String::trim).collect(Collectors.toSet());
	}
	public ProcessRequestToCbs(AxisHandler axisHandler, ValidateSchemeCodesService validateSchemeCodesService, TranLogService tranLogService, ValidateFirSchemeCodesService validateFirSchemeCodes,
			PrepareAndSendRespPayService prepareAndSendRespPayService, PropertyService propertyService, AccTypeValidationService accTypeValidationService,
			SMSSenderService senderService, PaymentPostingService paymentPostingService, CbsResponseCodeMapService cbsResponseCodeMapService,InwardFinKillService finKillService) {
		this.axisHandler = axisHandler;
		this.validateSchemeCodesService = validateSchemeCodesService;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.propertyService = propertyService;
		this.senderService = senderService;
		this.paymentPostingService = paymentPostingService;
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
		this.accTypeValidationService = accTypeValidationService;
		this.tranLogService = tranLogService;
		this.validateFirSchemeCodes = validateFirSchemeCodes;
		this.finKillService = finKillService;
	}

	/**
	 * This method is intended for Account Enquiry of P2ANormal(excluding services), P2P, P2Fir Reqpay transactions
	 * 
	 */
	public void processAccEnqRequestToCbs(ReqPayData data, String beneAccountNo) {
		try {
			ISOMsg request = axisHandler.getAccEnqReq(beneAccountNo, data.getTxn().custRef, data.impsReqTrace);
			if(request == null) {
				failTxnWithRC(data, ResultCode.SYSTEM_MALFUNCTION);
				return;
			}
			data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, beneAccountNo);
			MUX mux = QMUX.getMUX(targetMux);
			data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg resp, Object arg1) {
					data.impsReqTrace.cbsIpPort= axisHandler.getCbsDetailsDetails(resp.getSource());
					processAccountEnquiryResponse(data, resp, beneAccountNo);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", data.getTxn().getId());
					data.impsReqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
					failTxnWithRC(data, ResultCode.INVALID_MAS);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("{} :: {} Exception in CBS Account Enquiry txnid:{} details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			failTxnWithRC(data, INVALID_MAS);
		}
	}

	/**
	 * Sending Credit request to Cbs with pool Account
	 */
	public void processCreditRequestToCbs(ReqPayData data,  String beneAccountNumber) {
		try {
			String remittorAccountNumber = propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitp2aaccount").getPropertyValue();
			ISOMsg request;
			if (AddressType.valueOf(data.getPayee().getAcAddrType()) == AddressType.ACCOUNT) {
				request = axisHandler.p2aInWard(remittorAccountNumber, beneAccountNumber,data.impsReqTrace,data.getTxn().custRef,data.getPayer().getAmountValue(),data.payee.mmid,data.payee.mobileNum,data.payee.acnum,data.payee.getAcAddrType());
				//request = axisHandler.p2aInWard(remittorAccountNumber, beneAccountNumber, data);
				targetMux = propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux").getPropertyValue();
			} else {
				targetMux = propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux").getPropertyValue();
				request = axisHandler.p2pInWard(remittorAccountNumber, beneAccountNumber, data.impsReqTrace,data.getTxn().custRef,data.getPayer().getAmountValue(),data.payee.mmid,data.payee.mobileNum,data.payee.acnum,data.payee.getAcAddrType());
				//request = axisHandler.p2pInWard(remittorAccountNumber, beneAccountNumber, data);
			}
			updateTranlogVo(data, remittorAccountNumber, targetMux);
			boolean finKillEnable = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("inward.fin", "fin.kill.enable").getPropertyValue());
			if (finKillEnable) {
				log.info("{}::{} FIN Kill enabled for Inward transactions. Enable : {}", data.impsReqTrace.apiName,data.impsReqTrace.txnId, finKillEnable);
				if (finKillService.checkFinKill(data.impsReqTrace)) {
					data.impsReqTrace.contextMap.put(ReqTraceFields.RC, data.impsReqTrace.responsecode);
					prepareAndSendRespPayService.prepareRespPay(data);
					return;
				}
			}		
			MUX mux = QMUX.getMUX(targetMux);
			data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					data.impsReqTrace.addNewEntry("CBS_RESP_RECEIVED");
					data.impsReqTrace.cbsIpPort= axisHandler.getCbsDetailsDetails(res.getSource());
					processCbsCreditResponse(res, data);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("{}::{} cbs credit request is expired:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, arg0);
					data.impsReqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
					data.impsReqTrace.contextMap.put("FAILUREMSG", "TIMEOUT");
					failTxnWithRC(data, ResultCode.ISSUER_INOPERATIVE);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("{} :: {} Exception in CBS Credit Request details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}

	public void updateTranlogVo( ReqPayData data,  String remittorAccountNumber,  String cbsmuxName) {
		try {
			TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String beneAccountNo = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
			String beneAccType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);
			tranLog.setBeneficiaryacctype(beneAccType != null ? beneAccType : data.payee.actype);
			tranLog.setCreditaccountnumber(beneAccountNo);
			tranLog.setDebitaccountnumber(remittorAccountNumber);
			tranLog.setCbsMuxName(cbsmuxName);
			data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		} catch (Exception e) {
			log.error("{} :: {} Exception while updating Tranlog vo details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);

		}
	}

	private void processAccountEnquiryResponse( ReqPayData data,  ISOMsg response,  String beneAccNmbr) {
		try {
			data.impsReqTrace.addNewEntry("CBS_AC_ENQUIRY_COMPLETED");
			if (response == null) {
				failTxnWithRC(data, ResultCode.INVALID_MAS);
				return;
			}
			String rc = response.getString(39);
			data.impsReqTrace.cbsRc=rc;
			if ("000".equals(rc)) {
				handleSuccessAccEnqResponse(data, response, beneAccNmbr);
			} else {
				log.warn("{}::{} Transaction got failed with error code:{}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, rc);
				handlefailedAccEnqResponse(data, rc);
			}
		} catch (IMPSException e) {
			log.warn("{}::{} Transaction Failed due to the : {}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e.getDescription());
			data.impsReqTrace.contextMap.put("FAILUREMSG", e.getDescription());
			failTxnWithRC(data, e.getCode());
		} catch (Exception e) {
			log.error("{} :: {} Exception in CBS Account Enquiry  details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			failTxnWithRC(data, INVALID_MAS);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}

	/**
	 * Success Account Enquiry response from cbs, validates beneficiary details
	 */
	private void handleSuccessAccEnqResponse( ReqPayData data,  ISOMsg response,  String beneAccNmbr) throws IMPSException {
		String s1 = response.getString(125);
		if (s1 == null) {
			throw new IMPSException(INVALID_MAS, "AC_INQUIRY_FAILED");
		}
		String[] cbsData = new String[] {
			s1.substring(6, 11), // scheme code
			s1.substring(45, 65), // beneficiary name
			s1.substring(0, 6) // scheme type
		};
		if(!AddressType.MOBILE.name().equalsIgnoreCase(data.payee.getAcAddrType())){
			cbsData[1] = s1.substring(45, 125);
		}
		data.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMA, cbsData[2]);
		data.impsReqTrace.contextMap.put(ReqTraceFields.BENENAME, cbsData[1]);
		
		TranLog tranlog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		tranlog.setProcessingcode(PayUtil.getProcessingCode(data.payer.actype, data.payee.actype, data.txn.initiationMode));
		tranlog.setBenename(cbsData[1]);
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
		
		data.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, cbsData[0]);
		String schemeType = cbsData[2].substring(0, 3);
		if (nreNroSet.contains(cbsData[0])) {
			log.info("{}::{} NRE/NRO Account identified schemecode:{} so, sending schemecode as schemetype", data.impsReqTrace.apiName, data.impsReqTrace.txnId,
					cbsData[0]);
			schemeType = cbsData[0];
			
		}
		String accTypeChangesConfig = propertyService.findBySourceAndPropertyName("account.type.validations.enable", "inward").getPropertyValue();
		String beneAccType = "true".equalsIgnoreCase(accTypeChangesConfig) ? accTypeValidationService.accountTypeValidations(schemeType, data.impsReqTrace) : data.payee.actype;
		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, beneAccType);
		
		String paymentServiceType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
		data.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, cbsData);
		if (ReqTraceFields.P2ANORMALTXN.equals(paymentServiceType) || ReqTraceFields.P2PTXN.equals(paymentServiceType)) {
			validateSchemeCodesService.validateSchemeCode(data);
		} else if (ReqTraceFields.P2AFIRTXN.equals(paymentServiceType)) {
			validateFirSchemeCodes.validateFIRBlockSchema(data);
			data.impsReqTrace.addNewEntry("FIR_BLOCKED_SCHEMCODES_CHECKED");
			validateFirSchemeCodes.validateFIRAllowSchema(data);
			data.impsReqTrace.addNewEntry("FIR_ALLOWED_SCHEMCODES_CHECKED");
		}
		processCreditRequestToCbs(data, beneAccNmbr);
	}

	/**
	 * Failed Account Enquiry response from cbs, txn declined with errorcode
	 */
	 void handlefailedAccEnqResponse( ReqPayData data, String rc) {
		try {
			String paymentServiceType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
			if ((ReqTraceFields.P2ANORMALTXN.equals(paymentServiceType) || ReqTraceFields.P2AFIRTXN.equals(paymentServiceType)) && ("114".equals(rc) || "52".equals(rc))) {
				rc = "52";
			} else {
				rc = ResultCode.INVALID_MAS;
				if(ResultCode.ISSUER_INOPERATIVE.equalsIgnoreCase(rc)) {
					
					return;
				}
			}
			data.impsReqTrace.contextMap.put(ReqTraceFields.RC, rc);
			prepareAndSendRespPayService.prepareRespPay(data);
		} catch (Exception e) {
			log.error("{} :: {} Exception while handling CBS Credit Response details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
		}
	}
/**
 *If the Transaction get Success response form CBS IMPS switch will process 
 *the payment postings for Account type transactions and sms will be sent
 *
  */
	public void processCbsCreditResponse( ISOMsg response,  ReqPayData data) {
		try {
			TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String rc = getNpciRc(response.getString(39), data);
			data.impsReqTrace.cbsRc=response.getString(39);
			data.impsReqTrace.contextMap.put(ReqTraceFields.RC, rc);
			tranLog.setAuxrc(rc);
			if ("A91".equals(rc) || ISSUER_INOPERATIVE.equals(rc)) {
				log.warn("{}::{} Txn got deemed, need not to send Response back to NPCI:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId,rc);
				tranLog.setResponsecode(rc);
				tranLogService.save(tranLog);
				data.impsReqTrace.logTrace("DEEMED_RESPONSE_FROM_CBS");
				return;
			}
			tranLog.setAuthcode(data.getTxn().custRef.substring(6));
			data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			String paymentServiceType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
			if (TXN_SUCCESS.equals(rc)) {
				if (!(paymentServiceType.equals(ReqTraceFields.P2ANORMALTXN)
						|| paymentServiceType.equals(ReqTraceFields.P2PTXN)
						|| paymentServiceType.equals(ReqTraceFields.P2AFIRTXN))) {
					// These line was added regarding the logging trace logs for all type of service transactions
					data.impsReqTrace.contextMap.put("ASYNC_REMAINING", new AtomicInteger(3));   
					paymentPostingService.processPaymentPostings(data.getPayee().getAcnum(),data.impsReqTrace);
				}
				else {
					data.impsReqTrace.contextMap.put("ASYNC_REMAINING", new AtomicInteger(2));
				}
				prepareAndSendRespPayService.prepareRespPay(data);
				data.impsReqTrace.contextMap.put("TIMESTAMP", data.txn.ts);
				String firTxnChubEnabled = propertyService.findBySourceAndPropertyName("inward.fir", "fir.chub.enabled").getPropertyValue();
				if (!ReqTraceFields.P2AFIRTXN.equalsIgnoreCase(paymentServiceType) || "true".equals(firTxnChubEnabled)) {
					senderService.sendSms(data.impsReqTrace);
					return;
				}
				data.impsReqTrace.log();
			} else {
				log.info("{}::{} ::{} serivce pay request failed with::Response {}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, paymentServiceType, rc);
				failTxnWithRC(data, rc);
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception in CBS CreditResponse details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}
	

	/**
	 * Helper method: Transaction will be declined with rc
	 */
	private void failTxnWithRC( ReqPayData data,  String rc) {
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, rc);
		prepareAndSendRespPayService.prepareRespPay(data);
	}

	public String getNpciRc( String cbsrc,  ReqPayData data) {
		try {
			CBSResponseCode cbsCode = cbsResponseCodeMapService.findByCbsRc(cbsrc);
			data.impsReqTrace.contextMap.put("FAILUREMSG", cbsCode != null && cbsCode.getDescription() != null ? cbsCode.getDescription() : "SYSTEM_FAILURE");
			return (cbsCode != null && cbsCode.getImpsrc() != null) ? cbsCode.getImpsrc() : ISSUER_INOPERATIVE;
		} catch (Exception e) {
			log.error("{} :: {} Exception in getting CBS Credit Response code details:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
		}
		return ISSUER_INOPERATIVE;
	}
}