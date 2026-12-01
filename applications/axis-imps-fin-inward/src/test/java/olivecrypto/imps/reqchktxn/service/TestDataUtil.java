package olivecrypto.imps.reqchktxn.service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.Txn;

public class TestDataUtil {

    public static ReqChkTxnData buildReqChkTxnData() {
        ReqChkTxnData data = new ReqChkTxnData();
        data.impsReqTrace = new IMPSReqTrace();
        data.impsReqTrace.apiName = "REQ_CHK_TXN";
        data.impsReqTrace.txnId = "TXN123";
        data.impsReqTrace.contextMap = new java.util.HashMap<>();

        data.setTxn(buildTxn());
        return data;
    }

    private static Txn buildTxn() {
        Txn txn = new Txn();
        txn.setOrgTxnId("ORG123");
        txn.setCustRef("RRN123");
        txn.setId("TXNID");
        return txn;
    }
}
