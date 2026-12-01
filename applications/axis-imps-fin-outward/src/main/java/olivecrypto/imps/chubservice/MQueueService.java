package olivecrypto.imps.chubservice;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Scope(value="prototype")
@Slf4j
public class MQueueService {
	
	@Value("${chub.appid:1002}")
	private String appid;
	
	@Value("${chub.apiKey:IMPSKEY23052023}")
	private String apikey;
	
	@Value("${chub.system:IMPS}")
	private String system;
	
	@Value("${chub.custom.channel:S}")
	private String channel;
	
	@Value("${chub.imps.quename}")
	
	private String quename;
	@Value("${chub.imps.appid:1132}")
	String chubAppId;
	String srcSys="IMPS"; 
	String frequency ="Real - Time";
	String intrFlag ="1";
	String priority="2";
	String priority2="1";
	String subdevId="IMPS";
	
	@Autowired
	@Qualifier("chubTemplate") 
    private JmsTemplate chebTemplate;
	
	@Autowired
	@Qualifier("sslChubTemplate") 
    public JmsTemplate sslchebTemplate;
	
	@Value("${chub.ssl.enable}")
	public boolean enable;
	
	
	public void sendMsgWithMQ(String line) {
		log.info("SMS req::{}", line);
		
		try {
			if (enable) {
				log.info("SMS Request SSL enable ::{} ",enable);
				sslchebTemplate.convertAndSend(quename, line);
				log.info("Send SMS Request");
			} else {
				log.info("SMS Request SSL enable ::{} ",enable);
				chebTemplate.convertAndSend(quename, line);
			}
			log.info("SMS send");
		} catch (Exception e) {
			log.error("Error::", e);
		}
	}
	
	public MQueueReq prepareMQueueReq(String senderId, String templateId, String ch, String phoneNum,String eventname,String divisonId ) {
		
		MQueueReq req= new MQueueReq();
		
		MQueueAuth auth= new MQueueAuth();
		auth.appId=appid;
		auth.apiKey=apikey;
		req.auth=auth;
		
		MQueueLogInfo logInfo= new MQueueLogInfo();
		logInfo.system=system;
		DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy'T'HH:mm:ss.S");  
		logInfo.msgGenTime= dateFormat.format(new Date());
//		logInfo.msgPutTime= dateFormat.format(new Date());
		req.logInfo=logInfo;
		
		MQueueContext context= new  MQueueContext();
		context.priority=priority;
		context.senderId=senderId;
		context.templateId=templateId;
		context.transId = chubAppId+ChubUtil.getOrderID(); //AppID+TransID
		req.context=context;
		
		req.collection = new ArrayList<>();
		MQueueData data= new MQueueData();
		
		MQueueDataVal val = new MQueueDataVal();
		val.custom = new MQueueCustom();
		val.custom.CHANNEL = ch;
		if(("E").equalsIgnoreCase(ch)) {
			DateFormat dateFormat1 = new SimpleDateFormat("dd-MM-yyyy");  
			val.custom.Debit_Date = dateFormat1.format(new Date());
		}
		
		val.custom.SRC_SYS_NAME = srcSys;
		val.custom.FREQUENCY = frequency;
		val.custom.DIVISION_ID = divisonId;
		val.custom.INTR_FLAG = intrFlag;
		//val.custom.PRIORITY = priority;
		val.custom.SUB_DIVISION_ID=subdevId;
		val.custom.EVENT_NAME=eventname;
		val.phoneno = phoneNum;
		data.data = val;
		req.collection.add(data);
		
		return req;
	}
	
}