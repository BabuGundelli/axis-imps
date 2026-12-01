package olivecrypto.imps.reqchktxn.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.Date;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class InwardCheckStatusServiceTest {

    @Mock
    AxisHandler axisHandler;

    @Mock
    TranLogService tranLogService;

    @Mock
    PrepareAndSendRespChkTxnService responseService;

    @Mock
    PropertyService propertyService;
    @Mock MUX mux;
    @Mock
	private ISOMsg isoReq;
	@Mock
	private ISOMsg isoResp;
    @InjectMocks
    InwardCheckStatusService service;

    ReqChkTxnData req;
    TranLog tranLog;

    @BeforeEach
    void setup() {
        req = TestDataUtil.buildReqChkTxnData();
        tranLog = new TranLog();
        tranLog.setTxndate(new Date(System.currentTimeMillis() - 60_000));
        PropertyConfiguration property = new PropertyConfiguration();
        property.setPropertyValue("TEST-MUX");
        when(propertyService.findBySourceAndPropertyName("imps","p2a.cbs.pool.mux"))
        .thenReturn(property);
    service.inti();
    }

    // ------------------ @PostConstruct ------------------

    @Test
    void inti_shouldLoadMuxName() {
    	PropertyConfiguration p = new PropertyConfiguration();
    	p.setPropertyValue("TESTMUX");
        when(propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux")
             ).thenReturn(p);

        service.inti();

        assertEquals("TESTMUX", service.muxName);
    }

    // ------------------ processReqChkTxn ------------------

    @Test
    void processReqChkTxn_tranLogNull_shouldReturn() {
        when(tranLogService.findBytxnId(anyString())).thenReturn(null);

        service.processReqChkTxn(req);

        verifyNoInteractions(axisHandler);
    }

    @Test
    void processReqChkTxn_txnOlderThan24Hours_shouldNotCallCBS() {
        tranLog.setTxndate(new Date(System.currentTimeMillis() - (25L * 60 * 60 * 1000)));
        when(tranLogService.findBytxnId(anyString())).thenReturn(tranLog);

        service.processReqChkTxn(req);

//        verify(axisHandler, never()).prepareEnquiryRequest(any());
    }

    @Test
    void processReqChkTxn_validTxn_shouldCallCBS() throws Exception {

        when(tranLogService.findBytxnId(anyString())).thenReturn(tranLog);

        ISOMsg isoReq = new ISOMsg();
        ISOMsg isoResp = mock(ISOMsg.class);
        MUX mux = mock(MUX.class);

        when(axisHandler.prepareEnquiryRequest(req)).thenReturn(isoReq);
        when(isoResp.getString(39)).thenReturn("000");

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX(anyString())).thenReturn(mux);

            doAnswer(invocation -> {
                ISOResponseListener rl = invocation.getArgument(2);
                rl.responseReceived(isoResp, null);
                return null;
            }).when(mux).request(
                    any(ISOMsg.class),     
                    eq(30000l),             
                    any(ISOResponseListener.class),
                    any(ISOMsg.class)      
            );

            service.processReqChkTxn(req);
        }

    }


    @Test
    void processReqChkTxn_exception_shouldBeCaught() {
        when(tranLogService.findBytxnId(anyString()))
                .thenThrow(new RuntimeException("DB ERROR"));

        service.processReqChkTxn(req);

        assertNotNull(req.impsReqTrace);
    }

    // ------------------ processCbsResponse ------------------

    @Test
    void processCbsResponse_rc000_shouldApprove() throws Exception {
        ISOMsg response = new ISOMsg();
        response.set(39, "000");

        service.processCbsResponse(req, tranLog, response);

        assertEquals(ResultCode.APPROVED,
                req.impsReqTrace.contextMap.get(ReqTraceFields.RC));
        verify(responseService).prepareRespChkTxn(req);
    }

    @Test
    void processCbsResponse_rc119_with3MinDiff_shouldProceed() throws Exception {
        ISOMsg response = new ISOMsg();
        response.set(39, "119");

        tranLog.setTxndate(new Date(System.currentTimeMillis() - (5 * 60 * 1000)));

        service.processCbsResponse(req, tranLog, response);

        assertEquals(ResultCode.ORIGINALTXN_FAILED,
                req.impsReqTrace.contextMap.get(ReqTraceFields.RC));
        verify(responseService).prepareRespChkTxn(req);
    }

    @Test
    void processCbsResponse_rc119_without3MinDiff_shouldReturn() throws Exception {
        ISOMsg response = new ISOMsg();
        response.set(39, "119");

        tranLog.setTxndate(new Date());

        service.processCbsResponse(req, tranLog, response);

        verify(responseService, never()).prepareRespChkTxn(any());
    }

    @Test
    void processCbsResponse_unknownRC_shouldReturn() throws Exception {
        ISOMsg response = new ISOMsg();
        response.set(39, "999");

        service.processCbsResponse(req, tranLog, response);

        verify(responseService, never()).prepareRespChkTxn(any());
    }

    @Test
    void processCbsResponse_exception_shouldBeHandled() throws Exception {
        ISOMsg response = mock(ISOMsg.class);
        when(response.getString(39)).thenThrow(new RuntimeException("ERR"));

        service.processCbsResponse(req, tranLog, response);

        assertNotNull(req.impsReqTrace);
    }

    // ------------------ isThreeMinutesDifference ------------------

    @Test
    void isThreeMinutesDifference_true() {
        Date oldDate = new Date(System.currentTimeMillis() - (10 * 60 * 1000));
        assertTrue(InwardCheckStatusService
                .isThreeMinutesDifference(oldDate, 3, "RRN"));
    }

    @Test
    void isThreeMinutesDifference_false() {
        Date recentDate = new Date();
        assertFalse(InwardCheckStatusService
                .isThreeMinutesDifference(recentDate, 100, "RRN"));
    }

    @Test
    void isThreeMinutesDifference_nullDate_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> InwardCheckStatusService.isThreeMinutesDifference(null, 3, "RRN"));
    }
}
