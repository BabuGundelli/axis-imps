
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class SendResponseServiceTest {

    @Mock
    private PrepareAndSendRespPayService prepareAndSendRespPayService;

    @Mock
    private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

    @Mock
    private UdirVo udirVo;

    private SendResponseService sendResponseService;

    @BeforeEach
    void setUp() {
        sendResponseService = new SendResponseService(
                prepareAndSendRespPayService,
                prepareAndSendRespChkTxnService);
    }

    @Test
    void sendResponseToNpci_ShouldSetFailureDetailsAndPrepareResponse() {

        ReqPayData data = new ReqPayData();
        IMPSReqTrace reqTrace = new IMPSReqTrace();

        reqTrace.apiName = "ReqPay";
        reqTrace.txnId = "123456789012";
        reqTrace.contextMap = new HashMap<>();

        data.impsReqTrace = reqTrace;

        String code = "12";
        String description = "Transaction failed";

        sendResponseService.sendResponseToNpci(data, code, description);

        assertEquals(code, reqTrace.contextMap.get(ReqTraceFields.RC));
        assertEquals(description, reqTrace.contextMap.get("FAILUREMSG"));
        assertEquals(description, reqTrace.failureMsg);

        verify(prepareAndSendRespPayService).prepareRespPay(data);
        verifyNoMoreInteractions(
                prepareAndSendRespPayService,
                prepareAndSendRespChkTxnService);
    }

    @Test
    void sendResponseToNPCI_ShouldSetFailureDetailsAndPrepareUdirResponse() {

        ReqChkTxnData data = new ReqChkTxnData();
        IMPSReqTrace reqTrace = new IMPSReqTrace();

        reqTrace.contextMap = new HashMap<>();

        data.impsReqTrace = reqTrace;

        String message = "Original transaction failed";
        String code = "12";

        sendResponseService.sendResponseToNPCI(
                data, message, code, udirVo);

        assertEquals(message, reqTrace.contextMap.get("FAILUREMSG"));
        assertEquals(code, reqTrace.contextMap.get(ReqTraceFields.RC));

        verify(udirVo).getFailureCodes(
                "RET", "120", "UR", ReqTraceFields.FAILURE, "");

        verify(prepareAndSendRespChkTxnService)
                .prepareUdirRespChkTxn(data);

        verifyNoMoreInteractions(
                prepareAndSendRespChkTxnService,
                prepareAndSendRespPayService,
                udirVo);
    }
}
