
package olivecrypto.imps.udir.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.TxnSubType;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.TestDataUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class UdirReversalServiceImplTest {

    @Mock
    private TranLogService tranlogService;

    @Mock
    private AxisHandler axisHandler;

    @Mock
    private PropertyService propertyService;

    @Mock
    private NBinService nbinService;

    @Mock
    private PrepareAndSendRespPayService prepareAndSendRespPayService;

    @Mock
    private TranLogDbService tranLogDbService;

    @Mock
    private CbsResponseCodeMapService cbsResponseCodeMapService;

    @Mock
    private MUX mux;

    @InjectMocks
    private UdirReversalServiceImpl service;

    private ReqPayData data;

    private TranLog tranlog;

    @BeforeEach
    void setup() throws Exception {

        data = TestDataUtil.buildReqPayData("", "");
        data.getTxn().setOrgTxnId("23456");
        data.getTxn().setOrgChkTxnId("23456");

        data.impsReqTrace = new IMPSReqTrace();
        data.impsReqTrace.apiName = "REQ_PAY";
        data.impsReqTrace.txnId = "TXN123";
        data.impsReqTrace.contextMap = new HashMap<>();

        tranlog = new TranLog();
        tranlog.setTxnid("23456");
        tranlog.setCbsMuxName("CBSMUX");
        tranlog.setIsreversed(false);

        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);

        // Ensure the response-stop flag does not block normal test execution.
        ReflectionTestUtils.setField(service, "responsestop", false);
    }

    private void mockExistingTranlog() {
        when(tranlogService.findBytxnId("23456")).thenReturn(tranlog);
    }

    private void prepareValidReversal() {

        data.getTxn().setSubType(TxnSubType.DR_REVERSAL.value());

        // Provide a valid amount because TestDataUtil may leave it null.
        data.getPayee().setAmountValue("100.00");

        String amountInPaisa =
                InwardUtil.toPaisa(data.getPayee().getAmountValue());

        tranlog.setAmount(Integer.valueOf(amountInPaisa));
        tranlog.setIsreversed(false);
        tranlog.setCbsMuxName("CBSMUX");
    }

    private void mockMuxRequest(
            ArgumentCaptor<ISOResponseListener> listenerCaptor) throws ISOException {

        doNothing().when(mux).request(
                any(ISOMsg.class),
                eq(300000L),
                listenerCaptor.capture(),
                any(ISOMsg.class));
    }

    // ---------------------------------------------------------
    // processUdirReqPayReversal
    // ---------------------------------------------------------

    @Test
    void processUdirReqPayReversal_whenTranlogNotFound() {

        when(tranlogService.findBytxnId("23456")).thenReturn(null);

        service.processUdirReqPayReversal(data);

        verify(tranlogService).findBytxnId("23456");
        verify(axisHandler, never())
                .prepareReversalCreditRequest(any(ReqPayData.class), any(TranLog.class));
        verify(prepareAndSendRespPayService, never())
                .prepareRespPayAutoReversal(any(ReqPayData.class));
    }

    @Test
    void processUdirReqPayReversal_whenResponseIsStopped() {

        mockExistingTranlog();
        ReflectionTestUtils.setField(service, "responsestop", true);

        service.processUdirReqPayReversal(data);

        verify(tranlogService).findBytxnId("23456");
        verify(axisHandler, never())
                .prepareReversalCreditRequest(any(ReqPayData.class), any(TranLog.class));
    }

    @Test
    void processUdirReqPayReversal_whenAmountMismatch() {

        mockExistingTranlog();

        data.getPayee().setAmountValue("100.00");

        data.getTxn().setSubType(TxnSubType.DR_REVERSAL.value());

        // Deliberately set an incorrect transaction amount.
        tranlog.setAmount(-1);

        service.processUdirReqPayReversal(data);

        verify(tranlogService).findBytxnId("23456");

        verify(axisHandler, never())
                .prepareReversalCreditRequest(any(ReqPayData.class), any(TranLog.class));

        verify(prepareAndSendRespPayService, never())
                .prepareRespPayAutoReversal(any(ReqPayData.class));
    }
    @Test
    void processUdirReqPayReversal_whenTransactionAlreadyReversed() {

        mockExistingTranlog();
        prepareValidReversal();

        tranlog.setIsreversed(true);

        service.processUdirReqPayReversal(data);

        verify(axisHandler, never())
                .prepareReversalCreditRequest(any(ReqPayData.class), any(TranLog.class));
    }

    @Test
    void processUdirReqPayReversal_whenSubtypeIsNotDebitReversal() {

        mockExistingTranlog();

        // Set a valid amount for the transaction.
        data.getPayee().setAmountValue("100.00");

        String amountInPaisa =
                InwardUtil.toPaisa(data.getPayee().getAmountValue());

        tranlog.setAmount(Integer.valueOf(amountInPaisa));
        data.getTxn().setSubType("OTHER");

        service.processUdirReqPayReversal(data);

        verify(tranlogService).findBytxnId("23456");

        verify(axisHandler, never())
                .prepareReversalCreditRequest(any(ReqPayData.class), any(TranLog.class));
    }
    // ---------------------------------------------------------
    // creditReversalReqToCbs
    // ---------------------------------------------------------

    @Test
    void creditReversalReqToCbs_whenPreparedRequestIsNull() throws ISOException {

        mockExistingTranlog();
        prepareValidReversal();

        when(axisHandler.prepareReversalCreditRequest(data, tranlog))
                .thenReturn(null);

        service.processUdirReqPayReversal(data);

        verify(axisHandler).prepareReversalCreditRequest(data, tranlog);
        verify(mux, never()).request(
                any(ISOMsg.class),
                eq(300000L),
                any(ISOResponseListener.class),
                any(ISOMsg.class));
        verify(prepareAndSendRespPayService, never())
                .prepareRespPayAutoReversal(any(ReqPayData.class));
    }

  

    @Test
    void creditReversalReqToCbs_whenMuxRequestThrowsIsoException()
            throws ISOException {

        mockExistingTranlog();
        prepareValidReversal();

        when(axisHandler.prepareReversalCreditRequest(data, tranlog))
                .thenReturn(new ISOMsg());

        try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {

            mockedQMUX.when(() -> QMUX.getMUX("CBSMUX")).thenReturn(mux);

            doThrow(new ISOException("CBS request error"))
                    .when(mux)
                    .request(
                            any(ISOMsg.class),
                            eq(300000L),
                            any(ISOResponseListener.class),
                            any(ISOMsg.class));

            service.processUdirReqPayReversal(data);

            // Verify that execution actually reached the CBS request.
            verify(mux).request(
                    any(ISOMsg.class),
                    eq(300000L),
                    any(ISOResponseListener.class),
                    any(ISOMsg.class));
        }

        verify(axisHandler).prepareReversalCreditRequest(data, tranlog);
        verify(prepareAndSendRespPayService, never())
                .prepareRespPayAutoReversal(any(ReqPayData.class));
    }

    @Test
    void creditReversalReqToCbs_whenMuxReturnsSuccessResponse()
            throws Exception {

        mockExistingTranlog();
        prepareValidReversal();

        when(axisHandler.prepareReversalCreditRequest(data, tranlog))
                .thenReturn(new ISOMsg());

        ArgumentCaptor<ISOResponseListener> listenerCaptor =
                ArgumentCaptor.forClass(ISOResponseListener.class);

        CBSResponseCode cbsResponseCode = new CBSResponseCode();
        cbsResponseCode.setImpsrc(ResultCode.TXN_SUCESS);
        cbsResponseCode.setCbsrc("000");

        when(cbsResponseCodeMapService.findByCbsRc("000"))
                .thenReturn(cbsResponseCode);

        try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {

            mockedQMUX.when(() -> QMUX.getMUX("CBSMUX")).thenReturn(mux);

            mockMuxRequest(listenerCaptor);

            service.processUdirReqPayReversal(data);

            assertNotNull(listenerCaptor.getValue());

            ISOMsg response = new ISOMsg();
            response.set(39, "000");

            listenerCaptor.getValue().responseReceived(response, null);
        }

        verify(axisHandler).prepareReversalCreditRequest(data, tranlog);
        verify(prepareAndSendRespPayService)
                .prepareRespPayAutoReversal(data);
    }

    @Test
    void creditReversalReqToCbs_whenMuxReturnsFailureResponse()
            throws Exception {

        mockExistingTranlog();
        prepareValidReversal();

        when(axisHandler.prepareReversalCreditRequest(data, tranlog))
                .thenReturn(new ISOMsg());

        ArgumentCaptor<ISOResponseListener> listenerCaptor =
                ArgumentCaptor.forClass(ISOResponseListener.class);

        CBSResponseCode cbsResponseCode = new CBSResponseCode();
        cbsResponseCode.setImpsrc("91");
        cbsResponseCode.setCbsrc("91");

        when(cbsResponseCodeMapService.findByCbsRc("91"))
                .thenReturn(cbsResponseCode);

        try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {

            mockedQMUX.when(() -> QMUX.getMUX("CBSMUX")).thenReturn(mux);

            mockMuxRequest(listenerCaptor);

            service.processUdirReqPayReversal(data);

            assertNotNull(listenerCaptor.getValue());

            ISOMsg response = new ISOMsg();
            response.set(39, "91");

            listenerCaptor.getValue().responseReceived(response, null);
        }

        verify(axisHandler).prepareReversalCreditRequest(data, tranlog);
        verify(prepareAndSendRespPayService, never())
                .prepareRespPayAutoReversal(any(ReqPayData.class));
    }

    @Test
    void creditReversalReqToCbs_whenResponseExpires()
            throws Exception {

        mockExistingTranlog();
        prepareValidReversal();

        when(axisHandler.prepareReversalCreditRequest(data, tranlog))
                .thenReturn(new ISOMsg());

        ArgumentCaptor<ISOResponseListener> listenerCaptor =
                ArgumentCaptor.forClass(ISOResponseListener.class);

        try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {

            mockedQMUX.when(() -> QMUX.getMUX("CBSMUX")).thenReturn(mux);

            mockMuxRequest(listenerCaptor);

            service.processUdirReqPayReversal(data);

            assertNotNull(listenerCaptor.getValue());

            listenerCaptor.getValue().expired(null);
        }

        verify(axisHandler).prepareReversalCreditRequest(data, tranlog);
        verify(prepareAndSendRespPayService, never())
                .prepareRespPayAutoReversal(any(ReqPayData.class));
    }

    @Test
    void creditReversalReqToCbs_whenMuxIsNotConnected()
            throws Exception {

        mockExistingTranlog();
        prepareValidReversal();

        when(axisHandler.prepareReversalCreditRequest(data, tranlog))
                .thenReturn(new ISOMsg());

        when(mux.isConnected()).thenReturn(false);

        ArgumentCaptor<ISOResponseListener> listenerCaptor =
                ArgumentCaptor.forClass(ISOResponseListener.class);

        try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {

            mockedQMUX.when(() -> QMUX.getMUX("CBSMUX")).thenReturn(mux);

            mockMuxRequest(listenerCaptor);

            service.processUdirReqPayReversal(data);

            verify(mux).isConnected();
            verify(mux).request(
                    any(ISOMsg.class),
                    eq(300000L),
                    any(ISOResponseListener.class),
                    any(ISOMsg.class));
        }

        verify(axisHandler).prepareReversalCreditRequest(data, tranlog);
    }
    @Test
    void prepareDisputeResponse_whenPrepareRespPayThrowsException() throws Exception {

        mockExistingTranlog();
        prepareValidReversal();

        when(axisHandler.prepareReversalCreditRequest(data, tranlog))
                .thenReturn(new ISOMsg());

        ArgumentCaptor<ISOResponseListener> listenerCaptor =
                ArgumentCaptor.forClass(ISOResponseListener.class);

        CBSResponseCode cbsResponseCode = new CBSResponseCode();
        cbsResponseCode.setImpsrc(ResultCode.TXN_SUCESS);
        cbsResponseCode.setCbsrc("000");

        when(cbsResponseCodeMapService.findByCbsRc("000"))
                .thenReturn(cbsResponseCode);

        doThrow(new RuntimeException("Response preparation error"))
                .when(prepareAndSendRespPayService)
                .prepareRespPayAutoReversal(data);

        try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {

            mockedQMUX.when(() -> QMUX.getMUX("CBSMUX")).thenReturn(mux);

            mockMuxRequest(listenerCaptor);

            service.processUdirReqPayReversal(data);

            assertNotNull(listenerCaptor.getValue());

            ISOMsg response = new ISOMsg();
            response.set(39, "000");

            // Invokes prepareDisputeResponse() through the CBS success callback.
            listenerCaptor.getValue().responseReceived(response, null);
        }

        verify(prepareAndSendRespPayService)
                .prepareRespPayAutoReversal(data);
    }
   
}
