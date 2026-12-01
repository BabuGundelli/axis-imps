package olivecrypto.imps.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.util.ReqTraceFields;


@Service
@Slf4j
public class CreditCardCbsPostingSelector {

	PropertyService propertyService;
	
	CreditCardCbsPostingSelector(PropertyService propertyService){
		this.propertyService = propertyService;
	}
	
	public void finicalValidation(IMPSReqTrace req) {
		String finacleType = null;
		String targetCbsMux = propertyService.findBySourceAndPropertyName("axis.cbs", "cbsgooglepoolmux")
				.getPropertyValue();
		ServiceProvider sp = (ServiceProvider) req.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
		String targetMux = sp.getTargetMux();
		if (targetMux.equalsIgnoreCase(targetCbsMux)) {
			// TODO call this method prepareP2AOnusRequest 1--> for Debit amount
			// intradebitpool if 00 2-->for Credit intracreditpool
			finacleType = "NEWFINACLE";
			
		} else {
			finacleType = "OLDFINACLE";
			
		}
		req.contextMap.put("FINACLETYPE", finacleType);
	}
	
}
