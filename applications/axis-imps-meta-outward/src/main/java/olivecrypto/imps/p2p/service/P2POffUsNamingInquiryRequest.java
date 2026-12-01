package olivecrypto.imps.p2p.service;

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
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.PrepareISOReq;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSConstants;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
public class P2POffUsNamingInquiryRequest extends PublishResponseService {
	
  private Logger log = LoggerFactory.getLogger(this.getClass());
	
	PrepareISOReq isoReq;
	OutwardRequestService outwardRequestService;
	PropertyService propertyService;
	private final ImpsProperties impsProperties;
	
	public P2POffUsNamingInquiryRequest(ImpsProperties impsProperties, PrepareISOReq isoReq,
			OutwardRequestService outwardRequestService, PropertyService propertyService) {
		this.impsProperties = impsProperties;
		this.isoReq = isoReq;
		this.outwardRequestService = outwardRequestService;
		this.propertyService = propertyService;
	}
	
	public void processP2POffUsNamingInquiryReq(P2PNamingEnquiryRequest req) {
		try {
			log.info("{} :: {} Processing P2PNamingInquiry as a OffUs",req.reqTrace.txnId,req.reqTrace.apiName);
			req.reqTrace.contextMap.put("TRANINFO", "P2PO");
			String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			String stan = (String)req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			ReqValAddData reqValAddData = new ReqValAddData();
			reqValAddData.setImpsReqTrace(req.reqTrace);
			Head head =new Head();
			head.setVer(IMPSConstants.version);
			head.setTs(DateUtil.getDate().toString());
			head.setOrgId(impsProperties.orgId());
			String 	bankName = propertyService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			head.setMsgId(bankName + UUID.randomUUID().toString().replaceAll("-", ""));
			head.setProdType(IMPSConstants.ProdType);
			reqValAddData.setHead(head);
			Txn txn = new Txn();
			txn.setId(req.reqTrace.txnId);
			txn.setNote("IMPS");
			txn.setCustRef(rrn); 
			txn.setRefId(stan);
			txn.setRefUrl("https://www.npci.org.in/");
			txn.setTs(DateUtil.getDate().toString());
			txn.setType(PayConstant.NAME_ENQ.name());
			txn.setInitiationMode(IMPSConstants.INITIATIONMODE);
			reqValAddData.setTxn(txn);
			reqValAddData.setPayer(getPayerTag(req));
			reqValAddData.setPayee(getP2PPayeeTag(req));
			reqValAddData.setImpsReqTrace(req.reqTrace);
			log.info("{}::{}  preparing reqvaladd data ", req.reqTrace.apiName, req.reqTrace.txnId);
			outwardRequestService.processNamingEnquiry(reqValAddData);
		} catch (Exception e) {
			log.error("{}::{} Exception while preparing reqvaladd data {}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	public Payer getPayerTag(P2PNamingEnquiryRequest request) {
		try {
			Payer payer = new Payer();
			ServiceProvider sp = (ServiceProvider)request.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String acquirerId=propertyService.findBySourceAndPropertyName("imps", "acquirerid").getPropertyValue();
			payer.setAddr(acquirerId + "@" + impsProperties.bankCode());
			payer.setName(request.remittername);
			payer.setSeqNum(IMPSConstants.PAYER_SEQNUM);
			payer.setType(OutwardUtil.getEntityType(sp.getMcc()).name());
			payer.setCode(sp.getMcc());
			String remiIFSC = impsProperties.remitterIfsc();
			payer.setIdentityId(request.remittername + "|" + remiIFSC);
			payer.setIdentityType(IdentityConstant.BANK.name());
			payer.setIdentityVerifiedName(request.remittername);
			payer.setRatingVerifiedAddress(WhiteListedConstant.TRUE.name());
			DeviceInfo device =new DeviceInfo();
			device.setMobile(request.remittermobilenumber);
			String bankName = propertyService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			String bankNamePart = bankName + " ";
			String mobileNumberPart = "MOB" + request.remittermobilenumber.substring(request.remittermobilenumber.length() - 10);
			String suffixPart = "IN";
			int fixedContentLength = bankNamePart.length() + mobileNumberPart.length() + suffixPart.length(); // 18
			int spacesToAdd = 40 - fixedContentLength;
			String paddingSpaces = " ".repeat(spacesToAdd);
			String result = bankNamePart + paddingSpaces + mobileNumberPart + suffixPart;
			device.setLocation(result);
			device.setApp(sp.getMcc());
			device.setCardAccTrId(bankName + request.remittermobilenumber.substring(request.remittermobilenumber.length() - (8 - bankName.length()))); 
			device.setCardAccIdCode(bankName + request.remittermobilenumber);
			device.setType(request.traninitchannelname);
			payer.setDevice(device);
			payer.acAddrType= AddressType.MOBILE.name();
			payer.actype = ReqTraceFields.SAVINGS;
			payer.mmid = request.remittermmid;
			payer.mobnum = request.remittermobilenumber.length()==10?"91" + request.remittermobilenumber:request.remittermobilenumber;
			return payer;
		} catch (Exception e) {
			log.error("{}::{} Exception while preparing reqvaladd data ", request.reqTrace.apiName, request.reqTrace.txnId);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, request);
			request.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return null;
	}
	
	private Payee getP2PPayeeTag(P2PNamingEnquiryRequest enquiryRequest) {
		try {
			Payee payee = new Payee();
			payee.setSeqNum(IMPSConstants.PAYEES_SEQNUM);
			payee.setCode("0000");
			payee.setType(PayerConstant.PERSON.name());
			payee.setIdentityType("");
			payee.setIdentityId(impsProperties.orgId());
			payee.setAcAddrType(AddressType.MOBILE.name());
			payee.setActype(ReqTraceFields.SAVINGS);
			payee.setMmid(enquiryRequest.benemmid);
			payee.setMobileNum(enquiryRequest.benemobilenumber);
			return payee;
		} catch (Exception e) {
			log.error("{}::{} Exception while preparing reqvaladd data ", enquiryRequest.reqTrace.apiName, enquiryRequest.reqTrace.txnId);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, enquiryRequest);
			enquiryRequest.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return null;
	}

}
