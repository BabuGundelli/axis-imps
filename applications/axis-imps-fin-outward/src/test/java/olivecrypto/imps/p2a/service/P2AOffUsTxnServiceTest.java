
package olivecrypto.imps.p2a.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.CBSService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

// Import your actual IMPSReqTrace package.

@ExtendWith(MockitoExtension.class)
class P2AOffUsTxnServiceTest {

    @Mock
    PropertyService propertyService;

    @Mock
    CBSRequestService cbsRequestService;

    @Mock
    AxisHandler axisHandler;

    @Mock
    TranLogService tranLogService;

    @Mock
    ResultCodeService resultCodeService;

    @Mock
    GetServiceCharge getServiceCharge;

    @Mock
    ValidateSchemeCodesService validateSchemaService;

    @Mock
    CBSService cbsService;

    @Mock
    NameEnqSchema nameEnqSchema;

    @Mock
    ServiceProvider serviceProvider;

    @Mock
    ISOMsg cbsReq;

    @Mock
    IMPSException impsException;

    @Spy
    @InjectMocks
    P2AOffUsTxnService service;

    P2AOutwardRequest req;

    @BeforeEach
    void setUp() {

        req = new P2AOutwardRequest();

        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();

        req.reqTrace.contextMap.put(
                ReqTraceFields.SERVICEPROVIDER, serviceProvider);

        req.remitterAccntNum = "1234567890";
        req.beneAccntNum = "9876543210";
    }

    // 1. Successful transaction with rptCode

    @Test
    void processP2AOffUsTxn_successWithRptCode() throws Exception {

        req.rptCode = "RPT001";

        when(serviceProvider.getTargetMux()).thenReturn("CBS_MUX");

        when(axisHandler.getP2AOffusReq(
                req.reqTrace,
                req.remitterAccntNum,
                req.beneAccntNum))
                .thenReturn(cbsReq);

        service.processP2AOffUsTxn(req, nameEnqSchema);

        assertEquals("RPT001",
                req.reqTrace.contextMap.get("RPTCODE"));

        verify(validateSchemaService, times(1))
                .checkOffUsNreSchema(
                        req.reqTrace, nameEnqSchema, "P2AOFFUS");

        verify(axisHandler, times(1))
                .getP2AOffusReq(
                        req.reqTrace,
                        req.remitterAccntNum,
                        req.beneAccntNum);

        verify(cbsService, times(1))
                .storeCBSRequest(cbsReq, req.reqTrace);

        verify(cbsRequestService, times(1))
                .processP2AReqToCBS(
                        cbsReq, "CBS_MUX",
                        P2AOffUsTxnService.cbsTimeout, req);
    }

    // 2. Successful transaction without rptCode

    @Test
    void processP2AOffUsTxn_successWithoutRptCode() throws Exception {

        req.rptCode = null;

        when(serviceProvider.getTargetMux()).thenReturn("CBS_MUX");

        when(axisHandler.getP2AOffusReq(
                any(), anyString(), anyString()))
                .thenReturn(cbsReq);

        service.processP2AOffUsTxn(req, nameEnqSchema);

        assertFalse(req.reqTrace.contextMap.containsKey("RPTCODE"));

        verify(cbsService).storeCBSRequest(cbsReq, req.reqTrace);

        verify(cbsRequestService).processP2AReqToCBS(
                cbsReq, "CBS_MUX",
                P2AOffUsTxnService.cbsTimeout, req);
    }

    // 3. Empty rptCode

    @Test
    void processP2AOffUsTxn_emptyRptCode() throws Exception {

        req.rptCode = "";

        when(serviceProvider.getTargetMux()).thenReturn("CBS_MUX");

        when(axisHandler.getP2AOffusReq(
                any(), anyString(), anyString()))
                .thenReturn(cbsReq);

        service.processP2AOffUsTxn(req, nameEnqSchema);

        assertFalse(req.reqTrace.contextMap.containsKey("RPTCODE"));

        verify(cbsRequestService).processP2AReqToCBS(
                cbsReq, "CBS_MUX",
                P2AOffUsTxnService.cbsTimeout, req);
    }

    // 4. IMPSException during validation

    @Test
    void processP2AOffUsTxn_impsException() throws Exception {

        when(serviceProvider.getTargetMux()).thenReturn("CBS_MUX");

        when(axisHandler.getP2AOffusReq(
                any(), anyString(), anyString()))
                .thenThrow(impsException);

        when(impsException.getCode()).thenReturn("123");
        when(impsException.getDescription())
                .thenReturn("Validation failed");

        doNothing().when(service)
                .publishP2AResponse(
                        anyString(), anyString(), eq(req));

        service.processP2AOffUsTxn(req, nameEnqSchema);

        verify(service).publishP2AResponse(
                "123", "Validation failed", req);
    }

    // 5. Generic exception during validation

    @Test
    void processP2AOffUsTxn_genericException() {

        doThrow(new RuntimeException("Unexpected error"))
                .when(validateSchemaService)
                .checkOffUsNreSchema(
                        req.reqTrace, nameEnqSchema, "P2AOFFUS");

        doNothing().when(service)
                .publishP2AResponse(
                        anyString(), anyString(), eq(req));

        service.processP2AOffUsTxn(req, nameEnqSchema);

        verify(service, times(1))
                .publishP2AResponse(
                        ResultCode.SYSTEM_MALFUNCTION,
                        ReqTraceFields.SYSTEM_MALFUNCTION,
                        req);

        verifyNoInteractions(axisHandler, cbsService, cbsRequestService);
    }

    // 6. Generic exception while preparing CBS request

    @Test
    void processP2AOffUsTxn_exceptionWhilePreparingCBSRequest() throws Exception {

        when(serviceProvider.getTargetMux()).thenReturn("CBS_MUX");

        when(axisHandler.getP2AOffusReq(
                any(), anyString(), anyString()))
                .thenThrow(new RuntimeException("CBS request preparation failed"));

        doNothing().when(service)
                .publishP2AResponse(
                        anyString(), anyString(), eq(req));

        service.processP2AOffUsTxn(req, nameEnqSchema);

        verify(service).publishP2AResponse(
                ResultCode.SYSTEM_MALFUNCTION,
                ReqTraceFields.SYSTEM_MALFUNCTION,
                req);

        verify(cbsService, never())
                .storeCBSRequest(any(), any());
    }

    // 7. Generic exception while storing CBS request

    @Test
    void processP2AOffUsTxn_exceptionWhileStoringCBSRequest() throws Exception {

        when(serviceProvider.getTargetMux()).thenReturn("CBS_MUX");

        when(axisHandler.getP2AOffusReq(
                any(), anyString(), anyString()))
                .thenReturn(cbsReq);

        doThrow(new RuntimeException("CBS storage failed"))
                .when(cbsService)
                .storeCBSRequest(cbsReq, req.reqTrace);

        doNothing().when(service)
                .publishP2AResponse(
                        anyString(), anyString(), eq(req));

        service.processP2AOffUsTxn(req, nameEnqSchema);

        verify(service).publishP2AResponse(
                ResultCode.SYSTEM_MALFUNCTION,
                ReqTraceFields.SYSTEM_MALFUNCTION,
                req);

        verify(cbsRequestService, never())
                .processP2AReqToCBS(
                        any(), anyString(), anyLong(), any());
    }

    // 8. Generic exception while processing CBS request

    @Test
    void processP2AOffUsTxn_exceptionWhileProcessingCBSRequest() throws Exception {

        when(serviceProvider.getTargetMux()).thenReturn("CBS_MUX");

        when(axisHandler.getP2AOffusReq(
                any(), anyString(), anyString()))
                .thenReturn(cbsReq);

        doThrow(new RuntimeException("CBS processing failed"))
                .when(cbsRequestService)
                .processP2AReqToCBS(
                        any(), anyString(), anyLong(), any());

        doNothing().when(service)
                .publishP2AResponse(
                        anyString(), anyString(), eq(req));

        service.processP2AOffUsTxn(req, nameEnqSchema);

        verify(service).publishP2AResponse(
                ResultCode.SYSTEM_MALFUNCTION,
                ReqTraceFields.SYSTEM_MALFUNCTION,
                req);
    }
}
