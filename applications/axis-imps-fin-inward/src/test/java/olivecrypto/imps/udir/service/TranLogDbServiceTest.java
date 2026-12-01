package olivecrypto.imps.udir.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.reqpay.service.TestDataUtil;

@ExtendWith(MockitoExtension.class)
class TranLogDbServiceTest {

    @Mock
    TranLogService tranlogService;

    @Mock
    InwardUtil inwardUtil;

    @InjectMocks
    TranLogDbService tranLogDbService;

    ReqPayData data;

    @BeforeEach
    void setup() throws Exception {

        data = TestDataUtil.buildReqPayData("", "");
        
        data.payer.amountValue = "0.00";
        data.impsReqTrace = new IMPSReqTrace();
        data.impsReqTrace.contextMap = new HashMap<>();
        data.impsReqTrace.apiName = "UDIR_REVERSAL";
        data.impsReqTrace.txnId = "TXN123";

        data.getTxn().setId("TXN123");
        data.getTxn().setOrgRrn("RRN123");
        data.getPayer().setAmountValue("100.00");
    }

    // --------------------------------------------------
    // SUCCESS FLOW
    // --------------------------------------------------

    @Test
    void createImpsTranlog_success_shouldSaveTranlog() {

        // GIVEN
        when(inwardUtil.getServerIpPort())
                .thenReturn("127.0.0.1:8080");

        when(tranlogService.save(any(TranLog.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        // WHEN
        TranLog result = tranLogDbService.createImpsTranlog(data);

        // THEN
        assertNotNull(result);
        assertEquals("TXN123", result.getTxnid());
        assertEquals("0200", result.getMessagetype());
        assertEquals("NPCI", result.getSource());
        assertEquals("127.0.0.1:8080", result.getSourceIp());
        assertEquals(10000, result.getAmount()); // 100.00 → paisa

        verify(tranlogService).save(any(TranLog.class));
    }

    // --------------------------------------------------
    // EXCEPTION FLOW
    // --------------------------------------------------

    @Test
    void createImpsTranlog_exception_shouldHandleGracefully() {

        // GIVEN
        when(inwardUtil.getServerIpPort())
                .thenThrow(new RuntimeException("IP ERROR"));

        // WHEN
        TranLog result = tranLogDbService.createImpsTranlog(data);

        // THEN
        assertNotNull(result); // method must still return object
        verify(tranlogService, never()).save(any());
    }
}
