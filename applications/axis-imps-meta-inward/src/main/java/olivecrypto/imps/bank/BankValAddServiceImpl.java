package olivecrypto.imps.bank;

import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import org.jpos.iso.ISODate;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.ISOUtil;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.AccountsTypeConfigService;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.AccountsTypeConfig;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.meta.valadd.BankValAddService;
import olivecrypto.imps.meta.valadd.PrepareValAddResponse;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class BankValAddServiceImpl implements BankValAddService{
	
	PropertyService propertyService;
	AumService aumService;
	PrepareValAddResponse respValAddService;
	CbsResponseCodeMapService cbsResponseCodeService;
	AccountsTypeConfigService accountsTypeConfigService;
	
	String cbsTimeout;
	String beneNameLength;
	BankValAddServiceImpl(PropertyService propertyService, AumService aumService, PrepareValAddResponse respValAddService, CbsResponseCodeMapService cbsResponseCodeService, AccountsTypeConfigService accountsTypeConfigService){
		this.propertyService = propertyService;
		this.aumService =aumService;
		this.respValAddService = respValAddService;
		this.cbsResponseCodeService = cbsResponseCodeService;
		this.accountsTypeConfigService = accountsTypeConfigService;
	}
	
	@Override
	public void processP2A(ReqValAddData reqValAddData) {
		try {
			reqValAddData.impsReqTrace.addNewEntry("P2A NAMING ENQUIRY STARTED AT IMPS SWITCH");
			log.info("{} :: {} Proccesing inward P2A Naming enquiry request",reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName);
		    reqValAddData.impsReqTrace.addNewEntry("PREPAING CBS ENQUIRY CALL");
			 prepareCBSNamingEnquiry(reqValAddData, reqValAddData.payee.acnum, reqValAddData.getTxn().getCustRef());
		} catch (Exception e) {
			log.error("{} :: {} Exception in P2A Naming enquiry details:{} ",reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	@Override
	public void processP2P(ReqValAddData reqValAddData) {
		try {
			log.info("{} :: {} Sending AUM Service call for Verifying the Beneficiary details",reqValAddData.getTxn().getId(), reqValAddData.impsReqTrace.apiName);
			String accountNo = getAcnumber(reqValAddData);
			reqValAddData.impsReqTrace.addNewEntry("ACCOUNTNUMBER RECEIVED FROM AUM ");
			if (accountNo != null && StringUtils.hasText(accountNo)) {
				reqValAddData.impsReqTrace.contextMap.put("BENE_ACNUM", accountNo);
				reqValAddData.impsReqTrace.addNewEntry("PREPARING CBS ENQUIRY REQUEST");
				prepareCBSNamingEnquiry(reqValAddData, accountNo, reqValAddData.getTxn().getCustRef());
			}
			else {
	 			reqValAddData.impsReqTrace.responsecode=m1To12RcChanges(reqValAddData.payer.getAcifsc(), reqValAddData.impsReqTrace, ResultCode.INVALID_MAS);
				reqValAddData.impsReqTrace.addNewEntry("ACCOUNT NUMBER NOT RECIVED FROM AUM");
				respValAddService.prepareRespValAdd(reqValAddData);
			}
				
		} catch (Exception e) {
			log.error("{} :: {} Excpetion while getting BeneAccount from AUM service ::{}",reqValAddData.getTxn().getId(), reqValAddData.impsReqTrace.apiName, e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	private String getAcnumber(ReqValAddData reqValAddData) {
		try {
			String channelId = propertyService.findBySourceAndPropertyName("this.channelid","AUM").getPropertyValue();
			String action = propertyService.findBySourceAndPropertyName("this.action","AUM").getPropertyValue();
			String url = propertyService.findBySourceAndPropertyName("this.url","AUM").getPropertyValue();
			log.info("{} :: {} ChannelId :{} url:{} action:{}",reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, channelId, url, action);
			reqValAddData.impsReqTrace.addNewEntry("CALLING AUM SERVICE");
			return aumService.getByMobileNoNbinMas(channelId, url, reqValAddData, action);
		} catch (MalformedURLException e) {
			log.error("{} :: {} Exception while getting in AUM service details:{}", reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, e);
		} catch (Exception e) {
			log.error("{} :: {} Exception while getting in AUM service details:{}", reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, e);
		}
		return null;
	}

	public void prepareCBSNamingEnquiry(ReqValAddData reqValAddData, String beneAccountNo, String rrn) {
		try {
			 cbsTimeout=propertyService.findBySourceAndPropertyName("naming_enquiry", "naming_enquiry_cbs_timeout").getPropertyValue();
			reqValAddData.impsReqTrace.contextMap.put("BENE_ACNUM", beneAccountNo);
			String beneAccountNmbrFormatted = ISOUtil.strpad("211", 11) + ISOUtil.strpad(beneAccountNo.substring(0, 3), 8)
					+ ISOUtil.strpad(beneAccountNo, 19);
			ISOMsg request = prepareNaminEnquiry(beneAccountNmbrFormatted, rrn, reqValAddData.impsReqTrace);
			String targetMux = propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux").getPropertyValue();
			log.info("{} :: {} CBS Mux for Naming enquiry is :{}",reqValAddData.impsReqTrace.txnId,reqValAddData.impsReqTrace.apiName, targetMux);
			reqValAddData.impsReqTrace.contextMap.put(ReqTraceFields.TARGETMUX, targetMux);
			MUX mux=(MUX)QMUX.getMUX(targetMux);
			ISOResponseListener rl=new ISOResponseListener() {
		 		@Override
				public void responseReceived(ISOMsg res, Object arg1) {
		 			reqValAddData.impsReqTrace.addNewEntry("CBS_RESPONSE");
		 			processRespValAdd(res,request,reqValAddData);
		 		}
		 		@Override
				public void expired(Object arg0) {
		 			log.warn("TimedOut fetch Account,CBS timeout txnid: {}", reqValAddData.getTxn().getId()); 
		 			reqValAddData.impsReqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
		 			reqValAddData.impsReqTrace.responsecode=m1To12RcChanges(reqValAddData.payer.getAcifsc(), reqValAddData.impsReqTrace, "M1");
		 			respValAddService.prepareRespValAdd(reqValAddData);
				}
			};
		 mux.request(request, Long.parseLong(cbsTimeout), rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("{} :: {} Exception in CBS Naming Enquiry txnid:{} details:{}", reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);

		} catch (Exception e) {
			log.error("{} :: {} Exception in CBS Naming Enquiry txnid:{} details:{}", reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
 
	public void processRespValAdd(ISOMsg res, ISOMsg request, ReqValAddData reqValAddData) {
		try {
			String[] s = new String[3];
			CBSResponseCode cbsCode = cbsResponseCodeService.findByCbsRc(res.getString(39));
			String rc = (cbsCode != null && cbsCode.getImpsrc() != null) 
			              ? cbsCode.getImpsrc() 
			              : ResultCode.ISSUER_INOPERATIVE;
			reqValAddData.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, res.getString(39));
			if (ResultCode.APPROVED.equals(rc)||"000".equals(rc)) {
				String s1 = res.getString(125);
				if ("00".equals(rc) && (s1 == null || s1.length() < 46)) {
				log.info("{}::{} for CBS Success response Beneficiary Name not received from CBS",reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName);
				handleFailureResponse(reqValAddData);
				return;
			    }
				s[0] = s1.substring(6, 11);
				//s[1] = s1.substring(45, 145).trim(); //1139-Issue Regarding Truncated Beneficiary Name in Penny less API Response
				s[2] = s1.substring(0, 6);
			 if (s1 != null && s1.length() > 45) {
				 beneNameLength = propertyService.findBySourceAndPropertyName("naming_enquiry", "inward.benename.length").getPropertyValue();
				    s[1] = s1.substring(45, Math.min(Integer.parseInt(beneNameLength), s1.length())).trim();
			 }
				log.info("{}::{} SchemeType :{} Account holder name:{} SchemeCode:{}",reqValAddData.impsReqTrace.txnId,reqValAddData.impsReqTrace.apiName,s[0],s[1],s[2]);
				reqValAddData.impsReqTrace.contextMap.put(ReqTraceFields.BENENAME, s[1]); //key value must be as 'BENENAME'
				reqValAddData.impsReqTrace.responsecode=ResultCode.APPROVED;
				reqValAddData.payee.actype = accountTypeValidations(s[2], reqValAddData.impsReqTrace);
				respValAddService.prepareRespValAdd(reqValAddData);
			}else {
				handleFailureResponse(reqValAddData);
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception in ReqValAdd request details:{}", reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	private void handleFailureResponse(ReqValAddData reqValAddData) {
		reqValAddData.impsReqTrace.responsecode=m1To12RcChanges(reqValAddData.payer.getAcifsc(), reqValAddData.impsReqTrace, ResultCode.INVALID_MAS);
		log.info("{}::{} Response code to npci {}",reqValAddData.impsReqTrace.txnId, reqValAddData.impsReqTrace.apiName, ResultCode.INVALID_MAS);
		respValAddService.prepareRespValAdd(reqValAddData);
	}

	public ISOMsg prepareNaminEnquiry(String beneAccNmbr, String rrn, IMPSReqTrace reqTrace) {
		log.info("{} :: {} Preparing Naming CBS Request for rrn:{} and Account:{}", reqTrace.txnId, reqTrace.apiName, rrn, beneAccNmbr);
		ISOMsg msg = null;
		try {
			msg = new ISOMsg("1200");
			msg.setMTI("1200");
			msg.set(3, "970000");
			msg.set(11, rrn);
			msg.set(4, "0");
			Date date = new Date();
			SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
			String f12 = sf.format(date) + ISODate.getTime(date);
			msg.set(12, f12);
			msg.set(17, sf.format(date));
			msg.set(24, "200");
			msg.set(32, "211");
			msg.set(34, "9870888888");
			msg.set(41, "MSWICTH");
			msg.set(42, "IMPSP2MOUT");
			msg.set(43, "MCHEK");
			msg.set(49, "INR");
			msg.set(123, "MBK");
			msg.set(102, beneAccNmbr);
			msg.set(125, "01");
			return msg;
		} catch (ISOException e) {
			log.error("{} :: {} Exception while preparing enquiry request to cbs for rrn:{} error:{}",reqTrace.txnId, reqTrace.apiName, rrn, e);
			reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return msg;
	}
	public String m1To12RcChanges(String remitterIfsc, IMPSReqTrace req, String rc) {
		String responseconfig = propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward").getPropertyValue();
		String ifsccodes = propertyService.findBySourceAndPropertyName("m1.to.12.enable", "ifsccodes").getPropertyValue();
		if (StringUtils.hasText(ifsccodes)) {
			String[] ifscs = ifsccodes.split(",");
			boolean respcodechanges = org.springframework.util.StringUtils.hasText(responseconfig) && Boolean.parseBoolean(responseconfig);
			if (respcodechanges) {
					log.info("{}::{} Response code change from M1 to 12 enabled for remitterIfsc::{}", req.txnId, req.apiName, remitterIfsc);
				if (remitterIfsc != null && !Arrays.asList(ifscs).contains(remitterIfsc)) {
					if(ResultCode.INVALID_MAS.equalsIgnoreCase(rc))
						rc="12";
				}
			} else {
				log.info("{}::{} Response code change from M1 to 12 disabled for rrn:{}", req.txnId, req.apiName);
			}
		} else {
			log.info("{}::{} ifsccodes not configured for M1 to 12 disabled", req.txnId, req.apiName);
		}
		return rc;
	}
	
	
	public String accountTypeValidations(String schemeType, IMPSReqTrace reqTrace) {
		try {
			if (StringUtils.hasText(schemeType) && schemeType.trim().length() > 3) {
				schemeType = schemeType.substring(0, 3);
				log.info("{}::{} SchemeType:{} Received from CBS for Account Type Validations", reqTrace.txnId, reqTrace.apiName, schemeType);
				AccountsTypeConfig accconfig = accountsTypeConfigService.findBySchemetype(schemeType);
				if (accconfig != null) {
					log.info("{} ::{} Configured Acc Type:{} in tbl_accounts_configuration ", reqTrace.txnId, reqTrace.apiName, accconfig.getAccounttype());
					return accconfig.getAccounttype();
				} else {
					log.warn("{}::{}SchemaType Not Available in the tbl_accounts_configuration table for SchemeType:{} so AccType Setting as SAVINGS", reqTrace.txnId, reqTrace.apiName, schemeType);
					return "SAVINGS";
				}
			} else {
				log.warn("{}::{} SchemeType not Received from CBS so, AccType Setting as SAVINGS", reqTrace.txnId, reqTrace.apiName);
				return "SAVINGS";
			}
		} catch (Exception e) {
			log.error("EXCEPTION ::{}", reqTrace.apiName, reqTrace.txnId);
			return null;
		}
	}
	
 }
