package olivecrypto.imps.udir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.CommonRequest;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.util.AES128Encryption;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ServerInfo;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class UdirServiceImplTest {

    @Mock
    private ImpsPropertyService propertyService;

    @Mock
    private ValidateService validateService;

    @Mock
    private MessageHandler messageHandler;

    @Mock
    private FinConnector finConnector;

    @Mock
    private ChannelProperties channelProperties;

    @InjectMocks
    private UdirServiceImpl service;

    @BeforeEach
    void init() {

        ReflectionTestUtils.setField(service, "udiroutwarddiasable", false);
        ReflectionTestUtils.setField(service, "raiseCompAes128EncEnabled", false);
        ReflectionTestUtils.setField(service, "chkStatusAes128EncEnabled", false);

        when(channelProperties.udirTimeOut()).thenReturn("30000");
    }

    private RaiseComplaint buildComplaint() {

        RaiseComplaint req = new RaiseComplaint();
        req.request_id = "REQ001";
        req.mob_service_provider_id = "OLIVE";
        req.rrn = "123456789012";
        req.reqTrace = new IMPSReqTrace("TXN1", "RAISECOMPLAINT");
        return req;
    }

    private ReqChkTxnStatus buildCheckStatus() {

        ReqChkTxnStatus req = new ReqChkTxnStatus();
        req.request_id = "REQ002";
        req.mob_service_provider_id = "OLIVE";
        req.rrn = "123456789012";
        req.reqTrace = new IMPSReqTrace("TXN2", "UDIR_CHECKSTATUS");
        return req;
    }

    @Test
    void shouldReturnWhenComplaintDisabled() {

        ReflectionTestUtils.setField(service, "udiroutwarddiasable", true);

        RaiseComplaint req = buildComplaint();

        DeferredResult<olivecrypto.imps.common.Result<String>> dr = new DeferredResult<>();

        service.processComplaintRequest(req, dr, "TXN1", false);

        verifyNoInteractions(validateService);
        verifyNoInteractions(finConnector);
    }
    
    @Test
    void shouldHandleNullRequestId() {

        RaiseComplaint req = buildComplaint();
        req.request_id = null;

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        service.processComplaintRequest(req, dr, "TXN1", false);

        verifyNoInteractions(finConnector);
    }
    
    @Test
    void shouldProcessComplaintSuccessfully() throws IMPSException {

        RaiseComplaint req = buildComplaint();

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        ServiceProviderDto dto = new ServiceProviderDto();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenReturn(dto);

        when(propertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("true"));

        try (MockedStatic<ServerInfo> server =
                     Mockito.mockStatic(ServerInfo.class)) {

            server.when(ServerInfo::getIpAddress)
                    .thenReturn("127.0.0.1");

            server.when(ServerInfo::getPort)
                    .thenReturn("8080");
            doAnswer(invocation -> {

                ResponseListener<Object> listener = invocation.getArgument(2);

                UdirResponse response = new UdirResponse();
                response.setCode("00");
                response.setResult("SUCCESS");
                response.setRequest_id(req.request_id);
                response.setTxnid("TXN123");

                listener.responseReceived(response);

                return null;

            }).when(messageHandler).subscribe(anyString(), anyLong(), any());
            service.processComplaintRequest(req, dr, "TXN1", false);

        }

        verify(validateService)
                .verifySeriveProvider(any(), any());

        verify(validateService)
                .verifyUdirCheckSum(any(), any(), any());

        verify(finConnector)
                .getComplaintResp(any());
    }
    
    
    @Test
    void shouldProcessComplaintexpired() throws IMPSException {

        RaiseComplaint req = buildComplaint();

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        ServiceProviderDto dto = new ServiceProviderDto();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenReturn(dto);

        when(propertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("true"));

        try (MockedStatic<ServerInfo> server =
                     Mockito.mockStatic(ServerInfo.class)) {

            server.when(ServerInfo::getIpAddress)
                    .thenReturn("127.0.0.1");

            server.when(ServerInfo::getPort)
                    .thenReturn("8080");
            doAnswer(invocation -> {

                ResponseListener<Object> listener = invocation.getArgument(2);

                listener.expired();

                return null;

            }).when(messageHandler).subscribe(anyString(), anyLong(), any());
            service.processComplaintRequest(req, dr, "TXN1", false);

        }

        verify(validateService)
                .verifySeriveProvider(any(), any());

        verify(validateService)
                .verifyUdirCheckSum(any(), any(), any());

        verify(finConnector)
                .getComplaintResp(any());
    }
    @Test
    void shouldHandleImpsException() throws IMPSException {

        RaiseComplaint req = buildComplaint();

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenThrow(new IMPSException("91", "Failure"));

        service.processComplaintRequest(req, dr, "TXN1", false);

        Object result = dr.getResult();

        assertNotNull(result);
    }
    @Test
    void shouldHandleGenericException() throws IMPSException {

        RaiseComplaint req = buildComplaint();

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenThrow(new RuntimeException());

        service.processComplaintRequest(req, dr, "TXN1", false);

        verify(validateService)
                .verifySeriveProvider(any(), any());
    }
    @Test
    void shouldProcessCheckStatus_ResponseReceived() throws IMPSException {

        ReqChkTxnStatus req = buildCheckStatus();
        DeferredResult<Result<String>> dr = new DeferredResult<>();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenReturn(new ServiceProviderDto());

        when(propertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("true"));

        // Execute the callback when subscribe() is called
        doAnswer(invocation -> {

            ResponseListener<Object> listener = invocation.getArgument(2);

            UdirResponse response = new UdirResponse();
            response.setCode("00");
            response.setResult("SUCCESS");
            response.setRequest_id(req.request_id);
            response.setTxnid("TXN123");

            listener.responseReceived(response);

            return null;

        }).when(messageHandler).subscribe(anyString(), anyLong(), any());

        service.processUdirCheckStatus(req, dr, "TXN123", false);

        Result<String> result = (Result<String>) dr.getResult();

        assertNotNull(result);
        assertEquals("00", result.getCode());
        assertEquals("SUCCESS", result.getResult());
    }


    
    @Test
    void shouldHandleCheckStatusImpsException() throws IMPSException {

        ReqChkTxnStatus req = buildCheckStatus();

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenThrow(new IMPSException("91", "Failure"));

        service.processUdirCheckStatus(req, dr, "TXN2", false);

        Result<String> result = (Result<String>) dr.getResult();

        assertNotNull(result);
        assertEquals("91", result.getCode());
    }
    @Test
    void shouldHandleCheckStatusRuntimeException() throws IMPSException {

        ReqChkTxnStatus req = buildCheckStatus();

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenThrow(new RuntimeException());

        service.processUdirCheckStatus(req, dr, "TXN2", false);

        Result<String> result = (Result<String>) dr.getResult();

        assertNotNull(result);
    }
    
    @Test
    void shouldProcessCheckStatus_expired_Response() throws IMPSException {

        ReqChkTxnStatus req = buildCheckStatus();
        DeferredResult<Result<String>> dr = new DeferredResult<>();

        when(validateService.verifySeriveProvider(any(), any()))
                .thenReturn(new ServiceProviderDto());

        when(propertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("true"));

        // Execute the callback when subscribe() is called
        doAnswer(invocation -> {

        	ResponseListener<Object> listener = invocation.getArgument(2);

            listener.expired();

            return null;

        }).when(messageHandler).subscribe(anyString(), anyLong(), any());

        service.processUdirCheckStatus(req, dr, "TXN123", false);

        Result<String> result = (Result<String>) dr.getResult();

        assertNotNull(result);
    }
    @Test
    void testProcessRaiseRequestEnc_Disabled() {

        ReflectionTestUtils.setField(service, "raiseCompAes128EncEnabled", false);

        CommonRequest req = new CommonRequest();
        req.requestid = "REQ123";

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        service.processRaiseRequestenc(req, dr, "TXN1", true);

        Result<String> result = (Result<String>) dr.getResult();

        assertNotNull(result);
        assertEquals("UD1", result.getCode());
        assertEquals("FAILURE", result.getResult());
    }
    @Test
    void testCheckStatusEncDisabled() {

        ReflectionTestUtils.setField(service, "chkStatusAes128EncEnabled", false);

        CommonRequest req = new CommonRequest();
        req.requestid = "REQ1";

        DeferredResult<Result<String>> dr = new DeferredResult<>();

        service.processUdirCheckStatusenc(req, dr, "TXN", true);

        Result<String> result = (Result<String>) dr.getResult();

        assertEquals("UD2", result.getCode());
    }
    @Test
    void testEncryptResponseSuccess() {

        try(MockedStatic<AES128Encryption> aes=Mockito.mockStatic(AES128Encryption.class)){

            aes.when(()->
                AES128Encryption.encryptAES128(anyString(),anyString()))
                .thenReturn("encrypted");

            DeferredResult<Result<String>> dr=new DeferredResult<>();

            Result<String> result=new Result<>();

            service.encryptResponse("REQ1",dr,result);

            Result<String> response=(Result<String>) dr.getResult();

            assertEquals("encrypted",response.getData());
            assertEquals("REQ1",response.getRequestid());

        }

    }
    @Test
    void testProcessRespComplaint() {

        IMPSReqTrace trace =
                new IMPSReqTrace("TXN","RAISECOMPLAINT");

        UdirResponse resp=new UdirResponse();
        resp.setCode("00");

        service.processRespComplaint(resp,trace);

        verify(messageHandler)
                .publish("TXN",resp);

    }
    @Test
    void testExpireTraceEnd() {

        IMPSReqTrace trace=new IMPSReqTrace("TXN","TEST");

        service.expireTraceEnd(trace);

        assertEquals(ChannelRespCode.ISSUER_INOPERATIVE,
                     trace.responsecode);

    }
}