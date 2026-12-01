package olivecrypto.imps.normal.services;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class NormalTxnServiceTest {

    @InjectMocks
    NormalTxnService service;

    @Mock
    PropertyService propertyService;

    @Mock
    CBSRequestService cbsRequestService;

    @Mock
    TranLogService tranLogService;

    @Mock
    ResultCodeService resultCodeService;

    @Mock
    ValidateSchemeCodesService validateSchemaService;

    @Mock
    AxisOnusGroupService axisOnusGroupService;

    @Mock
    AxisHandler axisHandler;

    @Mock
    MUX mux;

    P2AOutwardRequest req;
    TranLog tranLog;
    NameEnqSchema schema;

    @BeforeEach
    void setup() {

        req = new P2AOutwardRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.txnId = "123";
        req.reqTrace.apiName = "TEST";

        tranLog = new TranLog();
        tranLog.setBeneaccountnumber("123456");
        tranLog.setRrn("RRN123");

        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        schema = new NameEnqSchema();
    }

    // ---------------- processP2ANormalTxn SUCCESS ----------------

    @Test
    void testProcessP2ANormalTxn_success() throws Exception {

        NormalTxnService spy = spy(service);

        doNothing().when(spy)
                .validateBeneNameSchemaByAccountNumber(any(), anyString(), anyString(), any());

        spy.processP2ANormalTxn(req, schema);

        verify(spy).validateBeneNameSchemaByAccountNumber(any(), anyString(), anyString(), any());
    }

    // ---------------- IMPSException CATCH ----------------

    @Test
    void testProcessP2ANormalTxn_IMPSException() throws Exception {

        NormalTxnService spy = spy(service);

        doThrow(new IMPSException("51", "FAIL"))
                .when(spy)
                .validateBeneNameSchemaByAccountNumber(any(), anyString(), anyString(), any());

        spy.processP2ANormalTxn(req, schema);

        verify(spy).publishP2AResponse(anyString(), any(), any());
    }

    @Test
    void testValidateBeneNameSchemaByAccountNumber_responseReceived() throws Exception {

        ISOMsg request = mock(ISOMsg.class);
        ISOMsg response = mock(ISOMsg.class);

        when(axisHandler.getAccEnqReq(anyString(), anyString(), any()))
                .thenReturn(request);

        PropertyConfiguration prop1 = mock(PropertyConfiguration.class);
        when(prop1.getPropertyValue()).thenReturn("MUX1");

        PropertyConfiguration prop2 = mock(PropertyConfiguration.class);
        when(prop2.getPropertyValue()).thenReturn("5000");

        when(propertyService.findBySourceAndPropertyName("CBS_MUX","target_mux"))
                .thenReturn(prop1);

        when(propertyService.findBySourceAndPropertyName("CBS_MUX","cbs_timeout"))
                .thenReturn(prop2);


        when(axisHandler.getCbsDetailsDetails(any())).thenReturn("127.0.0.1");

        MUX mux = mock(MUX.class);

        try(MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.validateBeneNameSchemaByAccountNumber(req,"123456","RRN123",schema);

            verify(mux).request(eq(request),eq(5000L),captor.capture(),eq(request));

            ISOResponseListener listener = captor.getValue();

            // mock CBS success response
            when(response.getString(39)).thenReturn("000");

            String data = String.format("%-100s","000000SCHEMENAME12345678901234567890");
            when(response.getString(125)).thenReturn(data);

            listener.responseReceived(response,null);

        }
    }
    // ---------------- GENERIC EXCEPTION ----------------

    @Test
    void testProcessP2ANormalTxn_Exception() throws Exception {

        NormalTxnService spy = spy(service);

        doThrow(new RuntimeException())
                .when(spy)
                .validateBeneNameSchemaByAccountNumber(any(), anyString(), anyString(), any());

        spy.processP2ANormalTxn(req, schema);

        verify(spy).publishP2AResponse(anyString(), anyString(), any());
    }

    // ---------------- processBeneAccEnquiryResponse SUCCESS ----------------

    @Test
    void testProcessBeneAccEnquiryResponse_success() throws Exception {

        ISOMsg res = mock(ISOMsg.class);

        when(res.getString(39)).thenReturn("000");

        String data = "123456SCHEME       ACCOUNTNAMEHERE        ";
        data = String.format("%-100s", data);

        when(res.getString(125)).thenReturn(data);

        service.processBeneAccEnquiryResponse(req, schema, res);

    }

    // ---------------- CBS RC FAILURE ----------------

    @Test
    void testProcessBeneAccEnquiryResponse_failure() {

        ISOMsg res = mock(ISOMsg.class);

        when(res.getString(39)).thenReturn("114");

        assertThrows(IMPSException.class, () ->
                service.processBeneAccEnquiryResponse(req, schema, res));
    }

    // ---------------- NULL RESPONSE ----------------

    @Test
    void testProcessBeneAccEnquiryResponse_null() {

        assertThrows(IMPSException.class, () ->
                service.processBeneAccEnquiryResponse(req, schema, null));
    }

    // ---------------- GENERIC EXCEPTION BRANCH ----------------

    @Test
    void testProcessBeneAccEnquiryResponse_genericException() throws Exception {

        ISOMsg res = mock(ISOMsg.class);

        when(res.getString(39)).thenReturn("000");
        when(res.getString(125)).thenThrow(new RuntimeException());

        service.processBeneAccEnquiryResponse(req, schema, res);
    }

    @Test
    void testValidateBeneNameSchemaByAccountNumber_expired() throws Exception {

        ISOMsg request = mock(ISOMsg.class);

        when(axisHandler.getAccEnqReq(anyString(), anyString(), any()))
                .thenReturn(request);

        PropertyConfiguration prop1 = mock(PropertyConfiguration.class);
        when(prop1.getPropertyValue()).thenReturn("MUX1");

        PropertyConfiguration prop2 = mock(PropertyConfiguration.class);
        when(prop2.getPropertyValue()).thenReturn("5000");

        when(propertyService.findBySourceAndPropertyName("CBS_MUX","target_mux"))
                .thenReturn(prop1);

        when(propertyService.findBySourceAndPropertyName("CBS_MUX","cbs_timeout"))
                .thenReturn(prop2);

        MUX mux = mock(MUX.class);

        try(MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.validateBeneNameSchemaByAccountNumber(req,"123456","RRN123",schema);

            verify(mux).request(eq(request),eq(5000L),captor.capture(),eq(request));

            ISOResponseListener listener = captor.getValue();

            // simulate CBS timeout
            listener.expired(null);

//            verify(service).publishP2AResponse(eq("RM1"),eq("BENE CBS ENQ EXPIRED"),any());
        }
    }
}