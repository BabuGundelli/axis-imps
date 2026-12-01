package olivecrypto.imps.serviceImpl;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.ParameterValidationService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
@Slf4j
public class ParameterValidationServiceImpl extends PublishResponseService implements ParameterValidationService {

	public boolean parameterValidationP2PNameEnq(P2PNamingEnquiryRequest req) throws IMPSException {
		
			log.info("{} :: {} ParameterValidation of P2P Naming Enquiry", req.reqTrace.txnId,req.reqTrace.apiName);
			req.reqTrace.addNewEntry("VALIDATING REQ PARAMETERS");
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			if (sp.getMspId().equals("AXISSUVIDHA")) {
				if (!sp.getAccountNumber().equals(req.remitteraccntnum) || !sp.getMmid().equals(req.remittermmid)
						|| !sp.getMobileNo().equals(req.remittermobilenumber)) {
					throw new IMPSException(ResultCode.INVALID_ACCOUNT, "Txn Not Permitted");
				}
				if (!StringUtils.hasText(req.remittername))
					req.remittername = "SUVIDHA";
			}
			if (sp.getMspId().equals("AXISUSSD")) {
				if (!StringUtils.hasText(req.remittername))
					req.remittername = "AXISREMIT";
			}
			if (!StringUtils.hasText(req.remittername))
				req.remittername = "AXIS";
			
			if (req.remittermobilenumber.length() == 10) {
				req.remittermobilenumber = "91" + req.remittermobilenumber;
			}
			return true;
	}
	
	public boolean parameterValidationP2ANameEnq(P2ANamingInquiryRequest req) throws IMPSException {
		
			log.info("{} :: {} ParameterValidation of P2A Naming Enquiry", req.reqTrace.txnId,req.reqTrace.apiName);
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get("SERVICEPROVIDER");
			req.reqTrace.addNewEntry("VALIDATING REQ PARAMETERS");
			if (sp.getMspId().equals("AXISSUVIDHA")) {
				if (!sp.getAccountNumber().equals(req.remitteraccno) || !sp.getMmid().equals(req.remittermmid)|| !sp.getMobileNo().equals(req.remittermobilenumber)) {
					throw new IMPSException(ResultCode.INVALID_ACCOUNT, "Txn Not Permitted");
				}
				if (!StringUtils.hasText(req.remittername))
					req.remittername = "SUVIDHA";
			}

			if (sp.getMspId().equals("AXISUSSD")) {

				if (!StringUtils.hasText(req.remittername))
					req.remittername = "AXISREMIT";
			}

			if (!StringUtils.hasText(req.remittername))
				req.remittername = "AXIS";

			if (req.remittermobilenumber.length() == 10) {
				req.remittermobilenumber = "91" + req.remittermobilenumber;
			}
			return true;
		}
	
	
	public void parameterValidationP2AEnq(P2AEnquiryRequest req) {
		req.reqTrace.addNewEntry("VALIDATING REQ PARAMETERS");
		try {
			if (req.remittermobilenumber.length() == 10) {
				req.remittermobilenumber = "91" + req.remittermobilenumber;
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while ParameterValidation of Naming Enquiry txnid:{} details:{}", req.reqTrace.txnId,req.reqTrace.apiName, e);
			publishEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	public void parameterValidationP2PEnq(P2PEnquiryRequest req) {
		req.reqTrace.addNewEntry("VALIDATING REQ PARAMETERS");
		 try {
			if (req.remittermobilenumber.length() == 10) {
				 req.remittermobilenumber = "91" + req.remittermobilenumber;
			 }
		} catch (Exception e) {
			log.error("{} :: {} Exception while ParameterValidation of Naming Enquiry txnid:{} details:{}", req.reqTrace.txnId,req.reqTrace.apiName, e);
			publishP2PEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	
}
