package olivecrypto.imps.udir.service;

import java.math.BigDecimal;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.TxnSubType;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.UdirReversalService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class UdirReversalServiceImpl implements UdirReversalService {

	TranLogService tranlogService;

	AxisHandler axisHandler;

	PropertyService propertyService;

	NBinService nbinService;

	PrepareAndSendRespPayService prepareAndSendRespPayService;

	TranLogDbService tranLogDbService;

	CbsResponseCodeMapService cbsResponseCodeMapService;;

	@Value("${debit.reversal.response.stop:false}")
	boolean responsestop;

	public UdirReversalServiceImpl(TranLogService tranlogService, AxisHandler axisHandler,
			PropertyService propertyService, NBinService nbinService,
			PrepareAndSendRespPayService prepareAndSendRespPayService, TranLogDbService tranLogDbService,
			CbsResponseCodeMapService cbsResponseCodeMapService) {
		this.tranlogService = tranlogService;
		this.axisHandler = axisHandler;
		this.propertyService = propertyService;
		this.nbinService = nbinService;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.tranLogDbService = tranLogDbService;
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
	}

	@Override
	public void processUdirReqPayReversal(ReqPayData data) {
		try {
			String orgTxnId = data.getTxn().getOrgTxnId();
			TranLog tranlog = tranlogService.findBytxnId(orgTxnId);
			if(tranlog == null) {
				log.warn("{}::{} No Record found for orgTxnid in Tranlog :{} ", data.impsReqTrace.apiName, data.impsReqTrace.txnId, data.txn.orgTxnId);
				data.impsReqTrace.addNewEntry("NO_TRANLOG_FOUND");
				data.impsReqTrace.log();
				return;
			}
			data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			if (responsestop) {
				log.warn("{}::{} Reversal Response is stoped for orgTxnId : {} and orgrrn:{} ",
						data.impsReqTrace.apiName, data.impsReqTrace.txnId, orgTxnId, data.txn.custRef);
				return;
			}
			
			String amountInPaisa = InwardUtil.toPaisa(data.getPayee().getAmountValue());
			if (!tranlog.getAmount().equals(Integer.parseInt(amountInPaisa))) {
				log.warn("{}::{} Amount mismatch. Tranlog Amount : {}, Reversal Amount : {} for orgTxnId : {} and orgRrn : {}",
						data.impsReqTrace.apiName, data.impsReqTrace.txnId, tranlog.getAmount(), amountInPaisa, orgTxnId,data.txn.custRef);
				return;
			}
			if (tranlog != null && tranlog.isIsreversed()) {
				log.warn("{}::{} Transaction is already reversed for orgTxnId : {} and orgrrn:{} ",
						data.impsReqTrace.apiName, data.impsReqTrace.txnId, orgTxnId, data.txn.custRef);
				return;
			}
			if (TxnSubType.DR_REVERSAL.value().equalsIgnoreCase(data.getTxn().getSubType())) {

				creditReversalReqToCbs(data, tranlog);

			} else {
				log.info("{}::{} Response Code is not 91 so no need to send to cbs::" + "91");
			}
		} catch (NotFoundException | ISOException e) {
			log.error("{}::{} Exception while processing udir reversal request:{}", e);
		}
	}

	private void creditReversalReqToCbs(ReqPayData data, TranLog tranlog) throws NotFoundException, ISOException {
		try {
			ISOMsg prepareReversalCreditRequest = axisHandler.prepareReversalCreditRequest(data, tranlog);
			if(prepareReversalCreditRequest == null) {
				log.error("{}::{} Error in preparing reversal credit request for cbs, Reversal CreditRequest ISO is null", data.impsReqTrace.apiName, data.impsReqTrace.txnId);
				return;
			}
			MUX mux = (MUX) QMUX.getMUX(tranlog.getCbsMuxName());
			if (mux.isConnected()) {
				log.info("{}::{} targetMux::{}  is Connected proceed...", data.impsReqTrace.apiName, data.impsReqTrace.txnId, tranlog.getCbsMuxName());
			}
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg response, Object arg1) {
					data.impsReqTrace.addNewEntry("CBS_RESPONSE");
					data.impsReqTrace.cbsRc = response.getString(39);
					data.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, response.getString(39));
					CBSResponseCode cbsRc = cbsResponseCodeMapService.findByCbsRc(response.getString(39));
					if (response != null && cbsRc != null && ResultCode.TXN_SUCESS.equals(cbsRc.getImpsrc())) {
						log.info("{}::{} Success Response ::{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId,
								response.getString(39));
						data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.APPROVED);
						prepareDisputeResponse(data, tranlog);
					} else {
						log.info("{}::{} ::Response not received from cbs configuring as 91", data.impsReqTrace.apiName,
								data.impsReqTrace.txnId);
						data.impsReqTrace.addNewEntry("CBS_FAILURE_RESPONSE");
						data.impsReqTrace.log();
					}
				}

				@Override
				public void expired(Object arg0) {
					log.info("{}::{} Response not received from the CBS so not Responding to NPCI ",
							data.impsReqTrace.txnId, data.impsReqTrace.apiName);
					data.impsReqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");

				}
			};
			mux.request(prepareReversalCreditRequest, 300000L, rl, prepareReversalCreditRequest);
		} catch (NotFoundException | ISOException e) {
			log.error("{}::{}::EXCEPTION while processing udir reversal request to cbs:{}", data.impsReqTrace.apiName,
					data.impsReqTrace.txnId, e);
		}
	}

	private void prepareDisputeResponse(ReqPayData data, TranLog tranlog) {
		try {
			UdirVo udirVo = new UdirVo();
			String rc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			if ("00".equals(rc)) {
				tranlog.setAuxrc(rc);
				udirVo.getSuccessCodes("RRC", "501", "00", "SUCCESS", "00");
			} 
			data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, udirVo);
			prepareAndSendRespPayService.prepareRespPayAutoReversal(data);
		} catch (Exception e) {
			log.error("{}::{}::EXCEPTION while processing DISPUTE CBS Response{}", data.impsReqTrace.apiName,
					data.impsReqTrace.txnId, e);
		}
	}

}
