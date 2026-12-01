package olivecrypto.imps.service;

import org.jpos.iso.ISOUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.IFSCService;
import olivecrypto.imps.dao.service.IfscBlockedService;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.IFSC;
import olivecrypto.imps.domain.IfscBlocked;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.IMPSValidationException;
import olivecrypto.imps.util.MoneyUtil;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class ParameterValidationServiceImpl implements ParameterValidationService {

	ServiceProviderService serviceProviderService;
	IFSCService ifscService;
	NBinService nBinService;
	IfscBlockedService ifscBlockedService;
	PropertyService propertyService;
	OutwardUtil outwardUtil;
	
	public ParameterValidationServiceImpl(ServiceProviderService serviceProviderService, IFSCService ifscService,
			NBinService nBinService, IfscBlockedService ifscBlockedService, PropertyService propertyService, OutwardUtil outwardutil) {
		this.serviceProviderService = serviceProviderService;
		this.ifscService = ifscService;
		this.nBinService = nBinService;
		this.ifscBlockedService = ifscBlockedService;
		this.outwardUtil = outwardutil;
		this.propertyService = propertyService;
	}

	@Override
	public boolean parameterValidationP2AReqPay(P2AOutwardRequest req) throws IMPSValidationException, IMPSException {
		try {
			if (req.remitterMobileNumber.length() == 12)
			      req.remitterMobileNumber = req.remitterMobileNumber.substring(2); 
			if (req.remitterMobileNumber.length() < 10) {
				req.remitterMobileNumber = ISOUtil.zeropadRight(req.remitterMobileNumber, 10);
			} else if (req.remitterMobileNumber.length() > 10) {
				req.remitterMobileNumber = req.remitterMobileNumber
						.substring(req.remitterMobileNumber.length() - 10, req.remitterMobileNumber.length());
			}
			if (req.remitterMobileNumber.length() == 10) {
				req.remitterMobileNumber = "91" + req.remitterMobileNumber;
			}
			if(StringUtils.hasText(req.remitterName))
			req.remitterName = req.remitterName.length() > 99 ? req.remitterName.substring(0, 99) : req.remitterName;
			if(StringUtils.hasText(req.remarks))
			req.remarks = req.remarks.length() > 50 ? req.remarks.substring(0, 50) : req.remarks;

			if (StringUtils.hasText(req.amount)) {
				String amountinPaisa = MoneyUtil.toPaisa(req.amount);
				log.info(" Amount:{} converted to paisa :{}", req.amount, amountinPaisa);
				req.reqTrace.contextMap.put(ReqTraceFields.TXNAMOUNT, amountinPaisa);
			}
			if(StringUtils.hasText(req.rptCode))
				req.reqTrace.contextMap.put("RPTCODE", req.rptCode);
			if(StringUtils.hasText(req.chequeDetails))
				req.reqTrace.contextMap.put(ReqTraceFields.CHEQUEDETAILS, req.chequeDetails);
			req.remitterName=req.remitterName==null?"":req.remitterName;
			req.remarks=req.remarks==null?"":req.remarks;
			lobcrnExtraction(req.crnNumber, req.reqTrace, req.requestId);
			String[] bankrrn = outwardUtil.getRRN();
			req.reqTrace.contextMap.put(ReqTraceFields.RRN, bankrrn[0]);
			req.reqTrace.contextMap.put(ReqTraceFields.STAN, bankrrn[1]);
			req.reqTrace.addNewEntry("VALIDATION_COMPLETED");
		} catch (Exception e) {
			log.error("{}::{} Exception while validation params for P2AOutwardRequest error :{}", req.reqTrace.txnId,req.reqTrace.apiName, e);
			throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION);
		}
		return true;
	}

	@Override
	public  void  validateDatabeforeReqLogCapture(P2AOutwardRequest req) throws IMPSValidationException {
		ServiceProvider serviceProvider = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
		if (serviceProvider.getMspId().equals("AXISSUVIDHA")) {
			if (!serviceProvider.getAccountNumber().equals(req.remitterAccntNum)
					|| !serviceProvider.getMmid().equals(req.remitterMmid)
					|| !serviceProvider.getMobileNo().equals(req.remitterMobileNumber)) {
				log.info("{}::{} AXISSUVIDHA Txn Not Permitted",req.reqTrace.txnId,req.reqTrace.apiName);
				throw new IMPSValidationException("56", "Txn Not Permitted");
			}
			if (!StringUtils.hasText(req.remitterName))
				req.remitterName = "SUVIDHA";
		}

		if (serviceProvider.getMspId().equals("AXISUSSD")) {
			if (!StringUtils.hasText(req.remitterName))
				req.remitterName = "AXISREMIT";
		}
		req.reqTrace.contextMap.put(ReqTraceFields.MSPID, req.mobServiceProviderId);
		
		if (req.requestId.length() > 20) {
			log.info("{}::{} REQUEST_ID Length greater than 20 requestId:{} ",req.reqTrace.txnId,req.reqTrace.apiName,req.requestId);
			if (serviceProvider.getResponseEnabled().equals("1"))
				throw new IMPSValidationException("R12", "Invalid transaction", req.requestId);
			else
				throw new IMPSValidationException("R12", "Invalid transaction");
		}

		if (req.beneIfsc.length() > 11) {
			log.info("{}::{} BENE_IFSC Length greater than 11 digits beneIfsc:{}",req.reqTrace.txnId,req.reqTrace.apiName,req.beneIfsc);
			if (serviceProvider.getResponseEnabled().equals("1"))
				throw new IMPSValidationException("MJ", "INVALID BENEFICIARY IFSCCODE OR NBIN", req.requestId);
			else
				throw new IMPSValidationException("MJ", "INVALID BENEFICIARY IFSCCODE OR NBIN");

		}

		if (!StringUtils.hasText(req.beneAccntNum)) {
			log.info("{}::{} BENE_ACCNT_NUM is null,Need to decline",req.reqTrace.txnId,req.reqTrace.apiName);
			throw new IMPSValidationException("92", "BENE_ACCOUNT_NO NOT PRESENT");
		}

		if (StringUtils.hasText(req.remitterMmid) && req.remitterMmid.length() < 7) {
			log.info("{}::{} REMITTOR_MMID length miss match",req.reqTrace.txnId,req.reqTrace.apiName);
			throw new IMPSValidationException("D12", "REMITTOR_MMID LENGTH MISS MATCH");
		}

		if (serviceProvider.getValidateAccNo().equals("1")) {
			log.info("{}::{} ACCNT_NUM Txn Not Permitted",req.reqTrace.txnId,req.reqTrace.apiName);
			if ((serviceProvider.getAccountNumber().indexOf(req.remitterAccntNum) < 0)
					|| !serviceProvider.getMmid().equals(req.remitterMmid)
					|| !serviceProvider.getMobileNo().equals(req.remitterMobileNumber)) {
				throw new IMPSValidationException("56", "Txn Not Permitted");
			}
		}

		IfscBlocked blocked = ifscBlockedService.findByIfsc(req.beneIfsc);
		if (blocked != null) {
			log.info("{}::{} ENTRY IN IFSC_BLOCKED TABLE",req.reqTrace.txnId,req.reqTrace.apiName);

			if ("1".equals(serviceProvider.getResponseEnabled())) {
				throw new IMPSValidationException("MJ", "INVALID BENEFICIARY IFSC CODE OR NBIN", req.requestId);
			} else {
				throw new IMPSValidationException("MJ", "INVALID BENEFICIARY IFSC CODE OR NBIN");
			}
		}
		String nbin = null;
		// 1. Fetch NBIN using IFSC
		IFSC ifsc = ifscService.findByIfsc(req.beneIfsc);
		if (ifsc != null && StringUtils.hasText(ifsc.getNbin())) {
		    nbin = ifsc.getNbin();
		}
		// 2. If NBIN not found, fetch using IFSC prefix
		if (!StringUtils.hasText(nbin)) {
		    NBin findNBin = nBinService.findByIfsc(req.beneIfsc.substring(0, 4));
		    // handle both object null and value null
		    if (findNBin == null || !StringUtils.hasText(findNBin.getNbin())) {
		        log.info("{}::{} NO ENTRY IN NBIN TABLE", req.reqTrace.txnId, req.reqTrace.apiName);
		        if ("1".equals(serviceProvider.getResponseEnabled())) {
		            throw new IMPSValidationException("MJ", "INVALID BENEFICIARY IFSCCODE OR NBIN", req.requestId);
		        }else {
			        throw new IMPSValidationException("MJ", "INVALID BENEFICIARY IFSCCODE OR NBIN");
		        }
		    }
		    // assign only when valid
		    nbin = findNBin.getNbin();
		}
		 req.reqTrace.contextMap.put(ReqTraceFields.NBIN, nbin);
	}

	@Override
	public boolean parameterValidationP2AFirReqPay(P2AOutwardRequest req) throws IMPSException, IMPSValidationException {
		try {
			ServiceProvider serviceProvider = (ServiceProvider) req.reqTrace.contextMap
					.get(ReqTraceFields.SERVICEPROVIDER);
			// Find NBIN
			IFSC ifsc = null;
			ifsc = ifscService.findByIfsc(req.beneIfsc);
			if (ifsc == null || !StringUtils.hasText(ifsc.getNbin())) {
				NBin nbin = nBinService.findByIfsc(req.beneIfsc.substring(0, 4));
				if (nbin == null || !StringUtils.hasText( nbin.getNbin())) {
					// Fail the transaction with M1 as error code
					throw new IMPSValidationException("MJ", "INVALID BENEFICIARY IFSCCODE OR NBIN");
				}
			}
			// Check IFSC Blocked Table
			IfscBlocked blocked = ifscBlockedService.findByIfsc(req.beneIfsc);
			if (blocked != null) {
				throw new IMPSException("92", "INVALID NBIN");
			}
			// Validation for MSP AXISSUVIDHA
			if (serviceProvider.getMspId().equals("AXISSUVIDHA")) {
				if (!serviceProvider.getAccountNumber().equals(req.remitterAccntNum)
						|| !serviceProvider.getMmid().equals(req.remitterMmid)
						|| !serviceProvider.getMobileNo().equals(req.remitterMobileNumber)) {
					throw new IMPSValidationException("56", "Txn Not Permitted");
				}
				if (!StringUtils.hasText(req.remitterName))
					req.remitterName = "SUVIDHA";
			}

			if (serviceProvider.getMspId().equals("AXISUSSD")) {
				if (!StringUtils.hasText(req.remitterName))
					req.remitterName = "AXISREMIT";
			}
			if (StringUtils.hasText(req.amount)) {
				String amountinPaisa = MoneyUtil.toPaisa(req.amount);
				log.info(" Amount:{} converted to paisa :{}", req.amount, amountinPaisa);
				req.reqTrace.contextMap.put(ReqTraceFields.TXNAMOUNT, amountinPaisa);
			}
			
			if(StringUtils.hasText(req.remitterName))
				req.remitterName = req.remitterName.length() > 99 ? req.remitterName.substring(0, 99) : req.remitterName;
			if(StringUtils.hasText(req.remarks))
				req.remarks = req.remarks.length() > 50 ? req.remarks.substring(0, 50) : req.remarks;
				
			req.remitterName=req.remitterName==null?"":req.remitterName;
			req.remarks=req.remarks==null?"":req.remarks;
			String[] bankrrn = outwardUtil.getRRN();
			req.reqTrace.contextMap.put(ReqTraceFields.RRN, bankrrn[0]);
			req.reqTrace.contextMap.put(ReqTraceFields.STAN, bankrrn[1]);
			req.reqTrace.addNewEntry("VALIDATION_COMPLETED");
		} catch(IMPSValidationException e) {
			throw e;
		}catch (IMPSException e) {
		    throw e; 
		} catch (Exception e) {
			log.error("{}::{} Exception while validation params for FIR error :{}", req.reqTrace.txnId,req.reqTrace.apiName, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return true;
	}

	@Override
	public void validateFIRDatabeforeReqLogCapture(P2AOutwardRequest req) {
		if (req.remitterMobileNumber.length() == 12) {
			req.remitterMobileNumber = req.remitterMobileNumber.substring(2);
		} else if (req.remitterMobileNumber.length() < 10) {
			req.remitterMobileNumber = ISOUtil.zeropadRight(req.remitterMobileNumber, 10);
		} else if (req.remitterMobileNumber.length() > 10) {
			req.remitterMobileNumber = req.remitterMobileNumber.substring(req.remitterMobileNumber.length() - 10,
					req.remitterMobileNumber.length());
		}
		if(req.fir.originatorName.length() > 100) {
			req.fir.originatorName=req.fir.originatorName.substring(0, 100);
		}
		if(req.fir.beneficiaryCustomerName.length() > 100 ) {
			req.fir.beneficiaryCustomerName=req.fir.beneficiaryCustomerName.substring(0, 100) ;
		}
	}

	@Override
	public boolean parameterValidationP2PReqPay(P2POutwardRequest req) throws IMPSException, IMPSValidationException {
		if (req.remitterMobileNumber.length() == 10) {
			req.remitterMobileNumber = "91" + req.remitterMobileNumber;
		}
		if (StringUtils.hasText(req.amount)) {
			String amountinPaisa = MoneyUtil.toPaisa(req.amount);
			log.info(" Amount:{} converted to paisa :{}", req.amount, amountinPaisa);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNAMOUNT, amountinPaisa);
		}
		
		if(StringUtils.hasText(req.remitterName))
			req.remitterName = req.remitterName.length() > 99 ? req.remitterName.substring(0, 99) : req.remitterName;
		if(StringUtils.hasText(req.remarks))
			req.remarks = req.remarks.length() > 50 ? req.remarks.substring(0, 50) : req.remarks;
		
		req.remitterName=req.remitterName==null?"":req.remitterName;
		req.remarks=req.remarks==null?"":req.remarks;
		
		String[] bankrrn = outwardUtil.getRRN();
		req.reqTrace.contextMap.put(ReqTraceFields.MSPID, req.mobServiceProviderId);
		req.reqTrace.contextMap.put(ReqTraceFields.NBIN, req.beneMmid.substring(0, 4));
		req.reqTrace.contextMap.put(ReqTraceFields.RRN, bankrrn[0]);
		req.reqTrace.contextMap.put(ReqTraceFields.STAN, bankrrn[1]);
		req.reqTrace.addNewEntry("VALIDATION_COMPLETED");
		return true;
	}
	
	@Override
	public void parameterValidationP2AcheckStatus(P2ACheckStatus req) throws IMPSException {
		if (req.remittermobilenumber.length() == 10) {
			req.remittermobilenumber = "91" + req.remittermobilenumber;
		}
		req.reqTrace.addNewEntry("VALIDATION_COMPLETED");	
	}
	
	@Override
    public boolean parameterValidationP2PcheckStatus(P2PCheckStatus req) throws IMPSException {
    	if (req.remittermobilenumber.length() == 10) {
			req.remittermobilenumber = "91" + req.remittermobilenumber;
		}
		req.reqTrace.addNewEntry("VALIDATION_COMPLETED");
		return false;
	}
	
	private void lobcrnExtraction(String CRN_NUMBER, IMPSReqTrace trace, String requestid) {
		if (CRN_NUMBER != null && !CRN_NUMBER.isEmpty()) {
			String[] lob_crn = CRN_NUMBER.split("/");
			if(CRN_NUMBER.contains("/")) {
	        if (lob_crn.length > 1 && !lob_crn[1].isEmpty()) {
	            String LOB = lob_crn[0];
	            String CRN = lob_crn[1];
	            if(LOB.length()>2 && LOB.length()<=5) {
	            log.info("LOB VALUE:{} for requestid:{}",LOB,requestid);
	            trace.contextMap.put("LOB", LOB);
	            }
	            log.info("CRN VALUE:{} for requestid:{}",CRN,requestid);
	            trace.contextMap.put("CRN_NUMBER", CRN);
	        } else {
	            // LOB present but CRN missing after "/"
	            // Handle accordingly; here, you can decide to put only LOB or skip
	        	if(lob_crn[0].length()>2 && lob_crn[0].length()<=5) {
	        	log.info("LOB VALUE:{} for requestid :{}",lob_crn[0],requestid);
	        	trace.contextMap.put("LOB", lob_crn[0]);
	        	}
	            // No CRN to put since it's missing
	        }
			}else {
		        // Only CRN is present, no LOB
		    	log.info("CRN VALUE:{} for requestid:{}",CRN_NUMBER,requestid);
		    	trace.contextMap.put("CRN_NUMBER", CRN_NUMBER);
		    }
		    } 
	}
	
}
