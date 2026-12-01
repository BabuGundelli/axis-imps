package olivecrypto.imps.reqpay.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;

@Service
@Slf4j
public class InwardFinKillService {
	
	PropertyService propertyService;

	public InwardFinKillService(PropertyService propertyService) {
		this.propertyService = propertyService;

	}

	public boolean checkFinKill(IMPSReqTrace reqTrace) {
		String finKillRc = propertyService.findBySourceAndPropertyName("inward.fin", "fin.kill.rc").getPropertyValue();
		long finKillTimeout = Long.parseLong(
				propertyService.findBySourceAndPropertyName("inward.fin", "fin.kill.timeout").getPropertyValue());
		long timeGap = reqTrace.getTimeGap();
		if (timeGap > finKillTimeout) {
			log.warn("{} :: {} Credit leg processing exceeded FIN Kill timeout. Time gap: {} ms, FIN Kill timeout: {} ms.",
					reqTrace.apiName, reqTrace.txnId, timeGap, finKillTimeout);
			reqTrace.addNewEntry("DECLINED_BY_FINKILL");
			reqTrace.responsecode = finKillRc;
			return true;
		}
		return false;
	}

}
