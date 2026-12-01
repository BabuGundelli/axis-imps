package olivecrypto.imps.falcon.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ImpsFalconService;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.vo.Decisions1_10;
import olivecrypto.imps.falcon.vo.FalconResponse;
import olivecrypto.imps.falcon.vo.Payload;
import olivecrypto.imps.falcon.vo.RespPayload;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class FalconOutwardpostingServiceTest {

    @Mock
    PropertyService propertyService;
    @Mock
    ImpsFalconService impsFalconService;
    @Mock
    ServiceProviderService serviceProviderService;
    @Mock
    RestTemplate restTemplate;
    @Mock
    WebClient webClient;

    FalconOutwardpostingService service;

    IMPSReqTrace trace;
    TranLog tranLog;

    @BeforeEach
    void setup() {

        service = spy(new FalconOutwardpostingService(
                propertyService, impsFalconService, serviceProviderService, restTemplate, webClient));

        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.txnId = "TXN1";
        trace.apiName = "API";

        tranLog = new TranLog();
        tranLog.setMspId("AXISRINET");
        tranLog.setTraninfo("P2A");
        tranLog.setTrantype("48");
        tranLog.setAmount(123456);
        tranLog.setRequestid("REQ1");
        tranLog.setRrn("RRN1");
        tranLog.setRemittoraccountnumber("1234567890");
        tranLog.setRemittorMobileNumber("9999999999");
        tranLog.setRemittorname("NAME");
        tranLog.setRemarks("remarks");
        tranLog.setBeneaccountnumber("1111111111");
        tranLog.setBeneifsc("ABCD1234");
        tranLog.setBenename("BENE");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        //  P2A request
        P2AOutwardRequest p2a = new P2AOutwardRequest();
        p2a.creditMessage = "msg";
        p2a.userData = "1234.56";
        p2a.externalTransactionId = "EXT";
        p2a.customerId = "CUST";
        p2a.deviceId = "DEV";
        p2a.creditPayerName = "payer";
        p2a.debitCustomerId = "DCUST";
        p2a.sessionId = "SESSION";

        trace.contextMap.put("P2AREQPAY", p2a);

        //  P2P request
        P2POutwardRequest p2p = new P2POutwardRequest();
        p2p.creditMessage = "msg";
        p2p.userData = "1000";
        p2p.externalTransactionId = "EXT2";
        p2p.customerId = "CUST2";
        p2p.deviceId = "DEV2";
        p2p.creditPayerName = "payer2";
        p2p.debitCustomerId = "DCUST2";
        p2p.sessionId = "SESSION2";

        trace.contextMap.put("P2PREQPAY", p2p);

        // PROPERTY CONFIG (REAL OBJECTS ✅)
        PropertyConfiguration restEnabled = new PropertyConfiguration();
        restEnabled.setPropertyValue("true");

        PropertyConfiguration timeout = new PropertyConfiguration();
        timeout.setPropertyValue("1000");

        PropertyConfiguration list = new PropertyConfiguration();
        list.setPropertyValue("AXISRINET");

        PropertyConfiguration dummy = new PropertyConfiguration();
        dummy.setPropertyValue("dummy");

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "rest.template.enabled"))
                .thenReturn(restEnabled);

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "falconrespblocktime"))
                .thenReturn(timeout);

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "list.mspids"))
                .thenReturn(list);

        lenient().when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(dummy);

        service.init();

        //  avoid actual API call
     //   doReturn(new FalconResponse()).lenient().when(service).requestToHost(any(), any());
    }

    // FULL FLOW
    @Test
    void testProcess_FullFlow_P2A() {
        String result = service.processOutwardFalconposting(trace);
        assertEquals(ResultCode.APPROVED, result);
    }

    //  P2P FLOW
    @Test
    void testProcess_FullFlow_P2P() {
        tranLog.setTraninfo("P2P");
        String result = service.processOutwardFalconposting(trace);
        assertEquals(ResultCode.APPROVED, result);
    }

    // DECLINE FLOW
    @Test
    void testProcess_Decline() throws Exception {
        FalconResponse resp = new FalconResponse();
        resp.payload = new RespPayload();

        Decisions1_10 d = new Decisions1_10();
        d.code = "decline";
        d.type = "authAdvice";

        resp.payload.decisions1_10 = List.of(d);

        doReturn(resp).when(service).requestToHost(any(), any());

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.FALCON_FAILURE, result);
    }

    // NULL TRANLOG
    @Test
    void testProcess_NullTranLog() {
        trace.contextMap.remove(ReqTraceFields.TRANLOG);
        assertEquals(ResultCode.ISSUER_INOPERATIVE, service.processOutwardFalconposting(trace));
    }

    // SERVICE DISABLED
    @Test
    void testProcess_ServiceDisabled() {
        ServiceProvider sp = new ServiceProvider();
        sp.setFalconServiceDisabled(true);
        trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        assertEquals(ResultCode.APPROVED, service.processOutwardFalconposting(trace));
    }

    // RESTRICTED MSP
    @Test
    void testProcess_Restricted() {
        //service.firfalconrestrictedmsps = "AXISRINET";
        assertEquals(ResultCode.APPROVED, service.processOutwardFalconposting(trace));
    }

    // RESPONSE CODE
    @Test
    void testGetResponseCode() {
        FalconResponse resp = new FalconResponse();
        resp.payload = new RespPayload();
        resp.payload.decisions1_10 = new ArrayList<>();

        assertEquals(ResultCode.APPROVED, service.getResponseCode(resp));
    }

    // RESPONSE DECLINE
    @Test
    void testGetResponseCode_Decline() {
        FalconResponse resp = new FalconResponse();
        resp.payload = new RespPayload();

        Decisions1_10 d = new Decisions1_10();
        d.code = "decline";
        d.type = "authAdvice";

        resp.payload.decisions1_10 = List.of(d);

        assertEquals(ResultCode.FALCON_FAILURE, service.getResponseCode(resp));
    }

    @Test
    void testRestrictTxn() {
        assertTrue(service.isFalconRestrictTxn("AXISRINET", "AXISRINET"));
        assertFalse(service.isFalconRestrictTxn("ABC", "XYZ"));
    }

    @Test
    void testGetAmount() {
        assertNull(service.getAmount(null));
        assertTrue(service.getAmount("1234").endsWith(".00"));
        assertTrue(service.getAmount("1234.567").contains("."));
        assertTrue(service.getAmount("1,234.56").contains("1234"));
    }

    // ✅ REST TEMPLATE SUCCESS
    @Test
    void testRestTemplate() {
        lenient().when(restTemplate.exchange(anyString(), any(), any(), eq(FalconResponse.class)))
                .thenReturn(ResponseEntity.ok(new FalconResponse()));

        FalconResponse response = service.requestToHostWithRestTemplate("req", "url", trace);

        assertNotNull(response);
    }
    @Test
    void testSetAdditionalParams_P2A_NullRequest() {

        tranLog.setTrantype("48");

        // REMOVE P2A request → will go to else block
        trace.contextMap.remove("P2AREQPAY");

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void testSetAdditionalParams_P2P_NullRequest() {

        tranLog.setTrantype("49"); // not 48 → goes to P2P

        trace.contextMap.remove("P2PREQPAY");

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void testP2P_MainElseBlock() {

        tranLog.setTrantype("49"); // triggers P2P branch

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void testWebClientFlow() throws Exception {

        PropertyConfiguration prop = new PropertyConfiguration();
        prop.setPropertyValue("false"); // ✅ WebClient path

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "rest.template.enabled"))
                .thenReturn(prop);

        // mock WebClient chain safely
        WebClient.RequestBodyUriSpec uriSpec = mock(WebClient.RequestBodyUriSpec.class);
        WebClient.RequestBodySpec bodySpec = mock(WebClient.RequestBodySpec.class);
        WebClient.RequestHeadersSpec headersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);

        lenient().when(webClient.post()).thenReturn(uriSpec);
        lenient().when(uriSpec.uri(anyString())).thenReturn(bodySpec);
        lenient().when(bodySpec.contentType(any())).thenReturn(bodySpec);
        lenient().when(bodySpec.accept(any())).thenReturn(bodySpec);
        lenient().when(bodySpec.bodyValue(any())).thenReturn(headersSpec);
        lenient().when(headersSpec.retrieve()).thenReturn(responseSpec);
        lenient().when(responseSpec.bodyToMono(FalconResponse.class)).thenReturn(mock());
        lenient().when(responseSpec.bodyToMono(FalconResponse.class).block(any()))
                .thenReturn(new FalconResponse());

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void testSetCommonFields() {

        Payload payload = new Payload();

        service.setCommonfeilds(payload, "cust", "device", "name");

        assertNotNull(payload.getCustomerIdFromHeader());
        assertNotNull(payload.getDeviceId());
    }
    @Test
    void test_setAdditionalParams_viaNotAllowedMsp() {

        // IMPORTANT: MSP NOT in allowed list
        PropertyConfiguration list = new PropertyConfiguration();
        list.setPropertyValue("OTHERMSP");

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "list.mspids"))
                .thenReturn(list);

        // Remove requests → req == null
        trace.contextMap.remove("P2AREQPAY");
        trace.contextMap.remove("P2PREQPAY");

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void test_setAdditionalParams_insideP2A_nullReq() {
       TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
        tranLog.setTrantype("48");
        tranLog.setMspId("AXISRINET");

        // MSP allowed
        PropertyConfiguration list = new PropertyConfiguration();
        list.setPropertyValue("AXISRINET,ESB");

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "list.mspids"))
                .thenReturn(list);

        // Force req null
        trace.contextMap.remove("P2AREQPAY");

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void test_webClient_success_block() {

        PropertyConfiguration rest = new PropertyConfiguration();
        rest.setPropertyValue("false"); // use WebClient

        PropertyConfiguration timeout = new PropertyConfiguration();
        timeout.setPropertyValue("1000");

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "rest.template.enabled"))
                .thenReturn(rest);

        lenient().when(propertyService.findBySourceAndPropertyName("falcon.outward", "falconrespblocktime"))
                .thenReturn(timeout);

        //  FULL chain mock
        WebClient.RequestBodyUriSpec uriSpec = mock(WebClient.RequestBodyUriSpec.class);
        WebClient.RequestBodySpec bodySpec = mock(WebClient.RequestBodySpec.class);
        WebClient.RequestHeadersSpec headersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);

        lenient().when(webClient.post()).thenReturn(uriSpec);
        lenient().when(uriSpec.uri(anyString())).thenReturn(bodySpec);
        lenient().when(bodySpec.contentType(any())).thenReturn(bodySpec);
        lenient().when(bodySpec.accept(any())).thenReturn(bodySpec);
        lenient().when(bodySpec.bodyValue(any())).thenReturn(headersSpec);
        lenient().when(headersSpec.retrieve()).thenReturn(responseSpec);

        // THIS PART YOU MISSED BEFORE
        lenient().when(responseSpec.bodyToMono(FalconResponse.class))
                .thenReturn(mock(Mono.class));

        Mono<FalconResponse> mono =
                mock(Mono.class);

        lenient().when(responseSpec.bodyToMono(FalconResponse.class)).thenReturn(mono);
        lenient().when(mono.block(any())).thenReturn(new FalconResponse());

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void test_workflow_block_covered() {

        ServiceProvider sp = new ServiceProvider();
        sp.setFalconworkflowval("WORKFLOW");

        trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void test_P2P_nullReq_setAdditionalParams() {

        tranLog.setTrantype("49");

        trace.contextMap.remove("P2PREQPAY");

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }

    @Test
    void cover_ifBlock_P2A_reqPresent() {

        tranLog.setMspId("AXISRINET");
        tranLog.setTrantype("48");

        P2AOutwardRequest req = new P2AOutwardRequest();
        req.externalTransactionId = "EXT";
        req.customerId = "C";
        req.deviceId = "D";
        req.creditPayerName = "NAME";
        req.debitCustomerId = "DC";
        req.sessionId = "S";

        trace.contextMap.put("P2AREQPAY", req);

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void cover_ifBlock_P2A_reqNull() {

        tranLog.setMspId("AXISRINET");
        tranLog.setTrantype("48");

        trace.contextMap.remove("P2AREQPAY");

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void cover_ifBlock_P2P_reqPresent() {

        tranLog.setMspId("AXISRINET");
        tranLog.setTrantype("49"); // NOT 48

        P2POutwardRequest req = new P2POutwardRequest();
        req.externalTransactionId = "EXT2";
        req.customerId = "C2";
        req.deviceId = "D2";
        req.creditPayerName = "NAME2";
        req.debitCustomerId = "DC2";
        req.sessionId = "S2";

        trace.contextMap.put("P2PREQPAY", req);

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    @Test
    void cover_ifBlock_P2P_reqNull() {

        tranLog.setMspId("AXISRINET");
        tranLog.setTrantype("49");

        trace.contextMap.remove("P2PREQPAY");

        String result = service.processOutwardFalconposting(trace);

        assertEquals(ResultCode.APPROVED, result);
    }
    
    @Test
    void covergetAmount() {
    	assertEquals("00000000000000000.00",service.getAmount(""));
    }
}