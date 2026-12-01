package olivecrypto.imps.chubservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;

@Service
public class ChubLogService {
	
	Logger chublogger=LoggerFactory.getLogger("CHUBLOG");
	
	
	Gson gson=new Gson();
	
	public void chubLogData(ChubLogData logdata) {
		chublogger.debug("Chub LogData Before Posting SMS:{}", gson.toJson(logdata));
	}
	

}
