package olivecrypto.imps.service;

import java.util.Date;

import org.jpos.iso.ISOMsg;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.CBSTranlog;
import olivecrypto.imps.mapper.CBSTranlogMapper;
import olivecrypto.imps.repository.CBSTranlogRepository;
import olivecrypto.imps.util.ISOHelper;
import olivecrypto.imps.util.Log;

/*
 * Service class responsible for handling CBS related operations, specifically for storing CBS request data in the database. 
 * It interacts with the CBSTranlogRepository to save the request details and uses CBSTranlogMapper to convert between entity and DTO formats. 
 * The main method, storeCBSRequest, takes an ISOMsg representing the CBS request and an IMPSReqTrace for tracing the transaction, and it returns the stored CBSTranlog details for future reference.
 */
@Service
public class CBSService {

	private Logger log = LoggerFactory.getLogger(CBSService.class);
	CBSTranlogRepository cbsTranlogRepository;
	CBSTranlogMapper cbsTranlogMapper;

	CBSService(CBSTranlogRepository cbsTranlogRepository, CBSTranlogMapper cbsTranlogMapper) {
		this.cbsTranlogRepository = cbsTranlogRepository;
		this.cbsTranlogMapper = cbsTranlogMapper;
	}

	//Method to store CBS request data in tbl_cbs_tranlog table for future reference. It takes ISOMsg request and IMPSReqTrace as input and returns the stored CBSTranlog details.
	@Async
	public void storeCBSRequest(ISOMsg cbsReq, IMPSReqTrace reqTrace) {
	
		try {
			CBSTranlog cbsTranlog = validateCBSRequest(reqTrace);
			if (cbsTranlog!=null) {
				log.info("{}::{} CBS request validation failed. CBS request data will not be stored in the database.", reqTrace.apiName, reqTrace.txnId);
				return;
			}
		    cbsTranlog = new CBSTranlog();
		    String packedString = ISOHelper.toPackedString(cbsReq);
			cbsTranlog.setCbsdata(packedString); //CBS request data in JSON format
			cbsTranlog.setCreateDate(new Date()); //Request received time
			cbsTranlog.setTxnid(reqTrace.txnId); //Transaction Id
			cbsTranlog.setIpport(reqTrace.getCbsIpPort()); //CBS IP and Port
			log.info("{}::{} CBSTranlog Debtails :{}",reqTrace.apiName,reqTrace.txnId,Log.toJson(cbsTranlog));
			olivecrypto.imps.model.CBSTranlog c = cbsTranlogMapper.convertToEntity(cbsTranlog);
			 cbsTranlogRepository.save(c);
		} catch (Exception e) {
			log.error("{}::{}Exception while saving CBS request data details {}", reqTrace.apiName,reqTrace.txnId, e);
		}
		
	}


	private CBSTranlog validateCBSRequest(IMPSReqTrace reqTrace) {
		CBSTranlog byTxnid = cbsTranlogMapper.convertToDto(cbsTranlogRepository.findByTxnid(reqTrace.txnId));
		if (byTxnid != null) {
			log.info("{}::{} A CBS request with the same Transaction ID already exists: ", reqTrace.apiName, reqTrace.txnId);
		}
		return byTxnid;
	}

}
