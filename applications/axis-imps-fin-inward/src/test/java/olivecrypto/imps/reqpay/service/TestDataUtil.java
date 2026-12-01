package olivecrypto.imps.reqpay.service;

import java.util.HashMap;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.DeviceInfo;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.TranLog;

public class TestDataUtil {

    public static ReqPayData buildReqPayData(String accNo, String ifsc) {

        ReqPayData data = new ReqPayData();
        Head h = new Head();
        h.setMsgId("Ms");
        h.setOrgId("20240610120000");
        h.setTs("20240610120000");
        data.setHead(h);

        // ---- ReqTrace ----
        IMPSReqTrace trace = new IMPSReqTrace();
        trace.txnId = "TXN123";
        trace.apiName = "P2A";
        trace.contextMap = new HashMap<>();
        
        data.impsReqTrace = trace;
        TranLog tranlog = new TranLog();
		tranlog.setRrn("RRN123456");
		data.impsReqTrace.contextMap.put("TRANLOG", tranlog);
        // ---- Txn ----
        Txn txn = new Txn();
        txn.setId("TXN-ID-1");
        txn.setCustRef("RRN123456");
        txn.setOrgRrn("ORGRRN123456");
        txn.setAccountNumber("1234567890");
        data.setTxn(txn);

        // ---- Payee ----
        Payee payee = new Payee();
        payee.setAcnum(accNo);
        payee.setAcifsc(ifsc);
        payee.setMobileNum("9999999999");
        payee.setMmid("1234567");
        payee.setName("John Doe");
        data.setPayee(payee);
        
        Payer p = new Payer();
        p.setAcnum("1234567890");
        p.setAcifsc("IFSC0001");
        p.setName("Alice Smith");
        p.setMobnum("8888888888");
        p.setMmid("7654321");
        data.setPayer(p);
        DeviceInfo d = new DeviceInfo();
        d.setCardAccIdCode("01");
        d.setCardAccTrId("Mobile");
        d.mobile = "9999999999";
        p.setDevice(d);
        
        return data;
    }
    
    public static ReqChkTxnData buildReqPayData1(String accNo, String ifsc) {

    	ReqChkTxnData data = new ReqChkTxnData();

        // ---- ReqTrace ----
        IMPSReqTrace trace = new IMPSReqTrace();
        trace.txnId = "TXN123";
        trace.apiName = "P2A";
        trace.contextMap = new HashMap<>();
        
        data.impsReqTrace = trace;
        TranLog tranlog = new TranLog();
		tranlog.setRrn("RRN123456");
		data.impsReqTrace.contextMap.put("TRANLOG", tranlog);
        // ---- Txn ----
        Txn txn = new Txn();
        txn.setId("TXN-ID-1");
        txn.setCustRef("RRN123456");
        data.setTxn(txn);

        // ---- Payee ----
        Payee payee = new Payee();
        payee.setAcnum(accNo);
        payee.setAcifsc(ifsc);
        data.setPayee(payee);

        return data;
    }
}
