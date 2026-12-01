package olivecrypto.imps.serviceImpl;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.IFSCService;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.domain.IFSC;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.service.FindNbinService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
@Slf4j
public class FindNbinServiceImpl extends PublishResponseService implements FindNbinService {
	
	IFSCService ifscService;
	NBinService nBinService;
	
	public FindNbinServiceImpl(IFSCService ifscService,NBinService nBinService) {
		this.ifscService=ifscService;
		this.nBinService=nBinService;
	}
	@Override
	public boolean findNbin(P2ANamingInquiryRequest req) {
		try {
			IFSC ifsc = ifscService.findByIfsc(req.beneifsc);
			log.info("{}::{} Ifsc details from db :{}",req.reqTrace.apiName, req.reqTrace.txnId, Log.toJson(ifsc));		
			String nbin = null;
			if (ifsc != null && StringUtils.hasText(ifsc.getNbin()))
				nbin = ifsc.getNbin();
			if (nbin == null) {
				NBin findByNbin = nBinService.findByIfsc(req.beneifsc.substring(0, 4));
				if (findByNbin != null) {
					nbin = findByNbin.getNbin();
				} else {
					log.info("{}::{} Nbin details not present in tbl_Nbin table", req.reqTrace.apiName, req.reqTrace.txnId);
					throw new IMPSException(ResultCode.INVALID_IFSC, "Nbin Details not present");
				}
			}
			req.reqTrace.contextMap.put(ReqTraceFields.NBIN, nbin);
			return true;
		} catch (IMPSException e) {
			publishP2AResponse(e.getCode(), e.getDescription(), req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return false;
	}
}
