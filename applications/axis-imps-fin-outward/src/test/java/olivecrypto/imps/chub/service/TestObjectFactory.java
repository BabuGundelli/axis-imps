package olivecrypto.imps.chub.service;


import java.util.ArrayList;
import java.util.List;

import olivecrypto.imps.chubservice.MQueueContext;
import olivecrypto.imps.chubservice.MQueueCustom;
import olivecrypto.imps.chubservice.MQueueData;
import olivecrypto.imps.chubservice.MQueueDataVal;
import olivecrypto.imps.chubservice.MQueueLogInfo;
import olivecrypto.imps.chubservice.MQueueReq;

public final class TestObjectFactory {

    private TestObjectFactory() {}

	public static MQueueReq mockMQueueReq() {

		MQueueReq req = new MQueueReq();

		req.logInfo = new MQueueLogInfo();
		req.logInfo.msgGenTime = System.currentTimeMillis() + "";
		req.context = new MQueueContext();
		req.context.transId = "CTX-123456";

		// ----- CUSTOM DATA -----
		MQueueCustom custom = new MQueueCustom();
		custom.amount = "100.00";
		custom.AccountNo = "1234";
		custom.Debit_Date = "01-01-25";
		custom.Debit_Time = "10:10:10";
		custom.Narration = "Test Narration";

		// ----- DATA -----
		List<MQueueData> collection = new ArrayList<MQueueData>();
		MQueueDataVal listco = new MQueueDataVal();
		listco.toEmailId = "test@test.com";
		MQueueData data = new MQueueData();
		data.data = listco;
		collection.add(data);
		collection.get(0).data.custom = custom;
		collection.get(0).data.toEmailId = "test@test.com";

		// ----- COLLECTION -----
		

		List<MQueueDataVal> list = new ArrayList<>();
		list.add(listco);
		collection.get(0).data.custom = custom;
		req.collection = collection;
		return req;
	}
}
