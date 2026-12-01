package olivecrypto.imps.p2a.service;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.data.DeviceInfo;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.meta.resp.service.OutwardRequestService;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.IdentityConstant;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayerConstant;
import olivecrypto.imps.msg.WhiteListedConstant;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSConstants;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class P2AOffUsNamingInquiryRequest extends PublishResponseService {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	PropertyService propConfigService;
	OutwardRequestService outwardRequestService;
	private final ImpsProperties impsProperties;

	public P2AOffUsNamingInquiryRequest(ImpsProperties impsProperties, PropertyService propConfigService,
			OutwardRequestService outwardRequestService) {
		this.impsProperties = impsProperties;
		this.propConfigService = propConfigService;
		this.outwardRequestService = outwardRequestService;
	}
	
	public void processOffUsNamingInquiryRequest(P2ANamingInquiryRequest req) {
		try {
			req.reqTrace.addNewEntry("STARTED OFFUS");
			req.reqTrace.contextMap.put("TRANINFO", "P2AO");
			log.info("{}::{} ReqValAdd for OutWard Case ", req.reqTrace.apiName, req.reqTrace.txnId);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			ReqValAddData request = new ReqValAddData();
			Head head = new Head();
			String bankName = propConfigService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			head.setMsgId(bankName + UUID.randomUUID().toString().replaceAll("-", ""));
			head.setOrgId(impsProperties.orgId());
			request.setHead(head);
			Txn txn = new Txn();
			txn.setId(req.txnid);
			txn.setNote(impsProperties.note()!=null ? impsProperties.note() : "IMPS");
			txn.setCustRef(rrn);
			txn.setRefId(stan);
			txn.setRefUrl("https://www.npci.org.in/");
			txn.setTs(DateUtil.getDate().toString());
			txn.setType(PayConstant.NAME_ENQ.name());
			txn.setInitiationMode(IMPSConstants.INITIATIONMODE);
			txn.setId(req.txnid);
			request.setTxn(txn);
			request.setPayer(getPayerTag(req));
			request.setPayee(getPayeeTag(req.beneaccno, req.beneifsc, req.remittername));
			request.setImpsReqTrace(req.reqTrace);
			log.info("{}::{} P2A ReqValAdd before sending to NPCI {}", req.reqTrace.apiName, req.reqTrace.txnId, Log.toXmlString(req));
			outwardRequestService.processNamingEnquiry(request);
			return;
		} catch (Exception e) {
			log.error("{}::{} Exception While sending ReqvalAdd to NPCI:{}", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, "System Malfunction", req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public Payer getPayerTag(P2ANamingInquiryRequest req) {
		try {
			Payer payer = new Payer();
			String acquirerId = propConfigService.findBySourceAndPropertyName("imps", "acquirerid").getPropertyValue();
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			payer.setAddr(acquirerId + "@" + impsProperties.bankCode());
			payer.setName(req.remittername);
			payer.setSeqNum(IMPSConstants.PAYER_SEQNUM);
			payer.setType(OutwardUtil.getEntityType(sp.getMcc()).name());
			payer.setCode(sp.getMcc());
			String remiIFSC = impsProperties.remitterIfsc();
			payer.setIdentityId(req.remitteraccno + "|" + remiIFSC);
			payer.setIdentityType(IdentityConstant.BANK.name());
			payer.setIdentityVerifiedName(req.remittername);
			payer.setRatingVerifiedAddress(WhiteListedConstant.TRUE.name());
			DeviceInfo device = new DeviceInfo();
			device.setMobile(req.remittermobilenumber);
			String bankName=propConfigService.find("imps", "bankname").getPropertyValue();
			String bankNamePart = bankName + " "; // Include a space after bankName
			String mobileNumberPart = "MOB"+ req.remittermobilenumber.substring(req.remittermobilenumber.length() - 10);
			String suffixPart = "IN";
			int fixedContentLength = bankNamePart.length() + mobileNumberPart.length() + suffixPart.length(); // 18
			int spacesToAdd = 40 - fixedContentLength; // 22 spaces
			String paddingSpaces = " ".repeat(spacesToAdd);
			String result = bankNamePart + paddingSpaces + mobileNumberPart + suffixPart;
			device.setLocation(result);
			device.setType(req.tranchannel);
			device.setCardAccTrId(bankName+ req.remittermobilenumber.substring(req.remittermobilenumber.length() - (8 - bankName.length())));
			device.setCardAccIdCode(bankName + req.remittermobilenumber);
			payer.setDevice(device);
			payer.acAddrType = AddressType.MOBILE.name();
			payer.actype = ReqTraceFields.SAVINGS;
			payer.mmid= req.remittermmid;
			payer.mobnum= req.remittermobilenumber.length()==10?"91" + req.remittermobilenumber:req.remittermobilenumber;
			return payer;
		} catch (Exception e) {
			log.error("{} :: {} Exception while preparing reqvaladd data {}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return null;
	}

	public Payee getPayeeTag(String beneAccno, String beneIfsc, String remittername) {
		Payee payee = new Payee();
		payee.setSeqNum(IMPSConstants.PAYEES_SEQNUM);
		payee.setCode("0000");
		payee.setType(PayerConstant.PERSON.name());
		payee.setIdentityId("");
		payee.setIdentityType(IdentityConstant.ACCOUNT.name());
		payee.setIdentityVerifiedName(remittername);
		payee.setActype(ReqTraceFields.SAVINGS);
		payee.setAcAddrType(AddressType.ACCOUNT.name());
		payee.setAcifsc(beneIfsc);
		payee.setAcnum(beneAccno);
		return payee;
	}

}
