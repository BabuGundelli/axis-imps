package olivecrypto.imps.service.impl;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.service.FindNbinService;
import olivecrypto.imps.util.ReqTraceFields;

/*
 * This service is responsible for determining whether a transaction is ONUS or OFFUS based on the NBIN value in the request trace.
 */
@Service
@Slf4j
public class FindNbinServiceImpl implements FindNbinService {

	PropertyService propertyService;
	String axisNbin;

	public FindNbinServiceImpl(PropertyService propertyService) {
		this.propertyService = propertyService;
	}
	
	@PostConstruct
	public void init() {
		axisNbin = propertyService.findBySourceAndPropertyName("imps", "axisbin").getPropertyValue();
	}
	
	@Override
	public void findNbin(IMPSReqTrace trace) throws IMPSException {
		if (trace == null || trace.contextMap == null) {
	        throw new IMPSException("request trace or contextMap is null");
	    }
		String nbin = (String) trace.contextMap.get(ReqTraceFields.NBIN);
		if (axisNbin.equalsIgnoreCase(nbin)) {
			log.info("{} ::{} ONUS request Nbin:{} matches AxisNbin:{}",trace.apiName, trace.txnId, nbin, axisNbin);
			trace.contextMap.put("ONUSOFFUS", "ONUS");
		} else {
			log.info("{} ::{} OFFUS request Nbin:{} matches AxisNbin:{}",trace.apiName, trace.txnId, nbin, axisNbin);
			trace.contextMap.put("ONUSOFFUS", "OFFUS");
		}
	}
}
