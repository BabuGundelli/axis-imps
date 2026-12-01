package olivecrypto.imps.aum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.p2P.P2POutwardRequest;
import reactor.core.publisher.Mono;

/**
 * Unit tests for AumServiceImpl
 */
class AumServiceImplTest {

	P2POutwardRequest req = new P2POutwardRequest();
	IMPSReqTrace trace = new IMPSReqTrace("","");
	
    private PropertyService propertyService;
    private AumServiceImpl aumService;
    @Mock
    RestTemplate restTemplate;

    // ---------------- SAMPLE SOAP RESPONSES ----------------

    private static final String FAILURE_XML =
            "<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>" +
            "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
            "<SOAP-ENV:Body>" +
            "<Get_AcntDtlResponse>" +
            "<return>" +
            "<Status>FAILURE</Status>" +
            "<Response_Code>001</Response_Code>" +
            "</return>" +
            "</Get_AcntDtlResponse>" +
            "</SOAP-ENV:Body>" +
            "</SOAP-ENV:Envelope>";

    private static final String SUCCESS_XML =
            "<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>" +
            "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
            "<SOAP-ENV:Body>" +
            "<Get_AcntDtlResponse>" +
            "<return>" +
            "<Status>SUCCESS</Status>" +
            "<Response_Code>000</Response_Code>" +
            "<Account_Number>1234567890</Account_Number>" +
            "<MobileNumber>9999999999</MobileNumber>" +
            "</return>" +
            "</Get_AcntDtlResponse>" +
            "</SOAP-ENV:Body>" +
            "</SOAP-ENV:Envelope>";

    // ---------------- SETUP ----------------

    @BeforeEach
    void setUp() {
    	req.remitterMmid="921100";
    	req.remitterMobileNumber ="92348921034";
        propertyService = mock(PropertyService.class);
        req.reqTrace = trace;
        PropertyConfiguration timeoutProperty = new PropertyConfiguration();
        timeoutProperty.setPropertyValue("5");
        // mock timeout property
        when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
                .thenReturn(timeoutProperty);
        MockitoAnnotations.openMocks(this);
        // SPY is important (do NOT mock)
        aumService = Mockito.spy(new AumServiceImpl(restTemplate,webClient,propertyService));
    }

    // ---------------- TESTS ----------------

    @Test
    void createSOAPRequest_shouldCreateValidSoap() throws Exception {
        String soap = aumService.createSOAPRequest("IMPS", "9999999999", "9211000");

        assertNotNull(soap);
        assertTrue(soap.contains("IMPS"));
        assertTrue(soap.contains("9999999999"));
        assertTrue(soap.contains("9211000"));
    }

    @Test
    void readRespons_failureResponse_shouldReturnNull() {
        AccDetails acc = aumService.readRespons(FAILURE_XML);
        assertNull(acc);
    }

    @Test
    void readRespons_successResponse_shouldReturnAccDetails() {
        AccDetails acc = aumService.readRespons(SUCCESS_XML);

        assertNotNull(acc);
        assertEquals("1234567890", acc.getAccountNumber());
        assertEquals("SUCCESS", acc.getStatus());
        assertEquals("9999999999", acc.getMobileNumber());
        assertEquals("000", acc.getResponseCode());
    }

    @Test
    void getByMobileNoNbinMas_success_shouldReturnAccountNumber() {


        doReturn(SUCCESS_XML)
                .when(aumService)
                .requestToHost1(anyString(), anyString(), anyString());
        String result = aumService.getByMobileNoNbinMas(
                "IMPS", "http://dummy-url", req.reqTrace, "ACTION", req.remitterMobileNumber, req.remitterMmid);

        assertEquals("1234567890", result);
    }

    @Test
    void getByMobileNoNbinMas_failure_shouldReturnNull() {

        doReturn(FAILURE_XML)
                .when(aumService)
                .requestToHost1(anyString(), anyString(), anyString());

        String result = aumService.getByMobileNoNbinMas(
                "IMPS", "http://dummy-url", req.reqTrace, "ACTION", req.remitterMobileNumber, req.remitterMmid);

        assertNull(result);
    }

    @Test
    void getByMobileNoNbinMas_exception_shouldReturnNull() {


        doThrow(new RuntimeException("timeout"))
                .when(aumService)
                .requestToHost1(anyString(), anyString(), anyString());

        String result = aumService.getByMobileNoNbinMas(
                "IMPS", "http://dummy-url", req.reqTrace, "ACTION", req.remitterMobileNumber, req.remitterMmid);

        assertNull(result);
    }
    @Test
    void getByMobileNoNbinMas_exception_req() {

        doThrow(new RuntimeException("timeout"))
                .when(aumService)
                .requestToHost1(anyString(), anyString(), anyString());

        String result = aumService.getByMobileNoNbinMas(
                "IMPS", "http://dummy-url", req.reqTrace, "ACTION", req.remitterMobileNumber, req.remitterMmid);

        assertNull(result);
    }
    
    @Mock
    private WebClient webClient;

    @Mock
    private WebClient.RequestBodyUriSpec requestBodyUriSpec;

    @Mock
    private WebClient.RequestBodySpec requestBodySpec;

    @SuppressWarnings("rawtypes")
    @Mock
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    @Test
    void testRequestToHost_success() throws Exception {

        ReflectionTestUtils.setField(aumService, "webClient", webClient);
        
        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("5000");
        when(propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time"))
                .thenReturn(timeoutProp);

        when(webClient.post()).thenReturn(requestBodyUriSpec);
        when(requestBodyUriSpec.uri(anyString())).thenReturn(requestBodySpec);
        when(requestBodySpec.header(anyString(), anyString()))
                .thenReturn(requestBodySpec);
        when(requestBodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(String.class))
                .thenReturn(Mono.just("<OK/>"));

         aumService.requestToHost1("vghb",
                "https://test",
                "<xml/>"
        );

    }
    @Test
    void testRequestToHost_successrest() throws Exception {

        ReflectionTestUtils.setField(aumService, "webClient", webClient);
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue("true");;
		when(propertyService.findBySourceAndPropertyName("aum", "resttemplate.enabled")).thenReturn(p);
        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("5000");
        when(propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time"))
                .thenReturn(timeoutProp);

        ResponseEntity<String> responseEntity =
                new ResponseEntity<>("<>success</>", HttpStatus.OK);

        when(restTemplate.exchange(anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class))).thenReturn(responseEntity);
         aumService.requestToHost1("vghb",
                "https://test",
                "<xml/>"
        );

    }
    @Test
    void getByMobileNoNbinMas_failure_shouldReturn() {

        doReturn(null)
                .when(aumService)
                .requestToHost1(anyString(), anyString(), anyString());

        String result = aumService.getByMobileNoNbinMas(
                "IMPS", "http://dummy-url", req.reqTrace, "ACTION", req.remitterMobileNumber, req.remitterMmid);

        assertNull(result);
    }
    @Test
    void testRequestToHost_successrestnull() throws Exception {

        ReflectionTestUtils.setField(aumService, "webClient", webClient);
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue("true");;
		when(propertyService.findBySourceAndPropertyName("aum", "resttemplate.enabled")).thenReturn(p);
        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("5000");
        when(propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time"))
                .thenReturn(timeoutProp);

        ResponseEntity<String> responseEntity =
                new ResponseEntity<>(null, HttpStatus.OK);

        when(restTemplate.exchange(anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class))).thenReturn(responseEntity);
         aumService.requestToHost1("vghb",
                "https://test",
                "<xml/>"
        );

    }
}
