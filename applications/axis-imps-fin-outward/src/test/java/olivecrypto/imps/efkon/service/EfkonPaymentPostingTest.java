package olivecrypto.imps.efkon.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.axisbank.efkon.ProcessDataCIResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.SMSSenderService;
import olivecrypto.imps.util.ReqTraceFields;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class EfkonPaymentPostingTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private SMSSenderService senderService;

    @Spy
    @InjectMocks
    private EfkonPaymentPosting efkonPaymentPosting;
    
    @Mock
    RestTemplate restTemplate;

    private ReqPayData reqPayData;
    private IMPSReqTrace trace;
    private TranLog tranLog;
    P2AOutwardRequest req;
    @BeforeEach
    void setup() {
        trace = new IMPSReqTrace();
        trace.txnId = "432806753867";
        trace.apiName = "EFKON_POSTING";

        tranLog = new TranLog();
        tranLog.setRrn("432806753867");
        tranLog.setAmount(20000);
        tranLog.setRemittorname("NITESH");
        tranLog.setRemittormmid("9211000");
        tranLog.setBeneifsc("UTIB0000ETC");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        req= new P2AOutwardRequest();
        req.remitterAccntNum="123454321";
        req.beneAccntNum = "4321234321";
        req.remitterMmid= "921100";
        req.beneAccntType="SAVINGS";
        req.txnid= "321344323erre32wdfsd";
        req.reqTrace = trace;
    }

    // ---------------- SUCCESS FLOW ----------------

    @Test
    void efkonPaymentPosting_success() throws Exception {

        mockProperties();

        //  DO NOT EXECUTE WebClient
        doNothing().when(efkonPaymentPosting)
                .requestToHost(anyString(), anyString(), any());

        int result = efkonPaymentPosting.efkonPaymentPosting(req);

        assertEquals(0, result);

        verify(propertyService, atLeastOnce())
                .findBySourceAndPropertyName(eq("efkon"), anyString());

        verify(efkonPaymentPosting)
                .requestToHost(anyString(), anyString(), any());
    }

    // ---------------- readResponse SUCCESS ----------------

    @Test
    void readResponse_success() throws Exception {

        String responseXml =
                "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "<s:Body>" +
                "<ProcessDataCIResponse>" +
                "<ProcessDataCIResult>" +
                "<RESP_CODE>000</RESP_CODE>" +
                "<RESP_DESC>Payment Success</RESP_DESC>" +
                "</ProcessDataCIResult>" +
                "</ProcessDataCIResponse>" +
                "</s:Body></s:Envelope>";

       ProcessDataCIResponse response =
                efkonPaymentPosting.readResponse(responseXml);

        assertNotNull(response);
        assertEquals("000",
                response.getProcessDataCIResult().getRESPCODE());
    }

    // ---------------- readResponse EMPTY ----------------

    @Test
    void readResponse_noResult() throws Exception {
        ProcessDataCIResponse response =
                efkonPaymentPosting.readResponse("<xml></xml>");

        assertNull(response);
    }

    // ---------------- processEfkonResponse ----------------

    @Test
    void processEfkonResponse_success() {

        String responseXml =
                "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "<s:Body>" +
                "<ProcessDataCIResponse>" +
                "<ProcessDataCIResult>" +
                "<RESP_CODE>000</RESP_CODE>" +
                "</ProcessDataCIResult>" +
                "</ProcessDataCIResponse>" +
                "</s:Body></s:Envelope>";

        efkonPaymentPosting.processEfkonResponse(
                req, tranLog, responseXml
        );

        // No exception = success
    }

    // ---------------- PROPERTY MOCK ----------------

    private void mockProperties() {
        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenAnswer(inv -> {
                    PropertyConfiguration pc = new PropertyConfiguration();
                    pc.setPropertyValue("DUMMY");
                    return pc;
                });

        lenient().when(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time"))
                .thenReturn(prop("3"));
    }

    private PropertyConfiguration prop(String val) {
        PropertyConfiguration pc = new PropertyConfiguration();
        pc.setPropertyValue(val);
        return pc;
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
    void testRequestToHost_successweb() throws Exception {

        ReflectionTestUtils.setField(efkonPaymentPosting, "webClient", webClient);
        
        PropertyConfiguration p = new PropertyConfiguration();
    	p.setPropertyValue("www.efkon.com");
    	when(propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled")).thenReturn(prop("true"));
        when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
                .thenReturn(p);

        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("5000");
        lenient().when(propertyService.findBySourceAndPropertyName("efkon", "efkon_response_wait_time"))
                .thenReturn(timeoutProp);

        lenient().when(webClient.post()).thenReturn(requestBodyUriSpec);
        lenient().when(requestBodyUriSpec.uri(anyString())).thenReturn(requestBodySpec);
        lenient().when(requestBodySpec.header(anyString(), anyString()))
                .thenReturn(requestBodySpec);
        lenient().when(requestBodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);
        lenient().when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        lenient().when(responseSpec.bodyToMono(String.class))
                .thenReturn(Mono.just("<OK/>"));

         efkonPaymentPosting.requestToHost("vghb",
                "https://test",
                req
        );

    }
    
    @Test
    void testRequestToHost_success() throws Exception {

        ReflectionTestUtils.setField(efkonPaymentPosting, "webClient", webClient);
        
        when(propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled")).thenReturn(prop("false"));
        PropertyConfiguration p = new PropertyConfiguration();
    	p.setPropertyValue("www.efkon.com");
        when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
                .thenReturn(p);

        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("5000");
        when(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time"))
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

        efkonPaymentPosting.requestToHost("vghb",
                "https://test",
                req
        );

    }
    
    @Test
    public void testcallByresttemplate() throws Exception {
		
		ReflectionTestUtils.setField(efkonPaymentPosting, "restTemplate", restTemplate);
		
		PropertyConfiguration p = new PropertyConfiguration();
		p.setPropertyValue("www.efkon.com");
		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled")).thenReturn(prop("true"));
		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
				.thenReturn(p);

		PropertyConfiguration timeoutProp = new PropertyConfiguration();
		timeoutProp.setPropertyValue("5000");
		lenient().when(propertyService.findBySourceAndPropertyName("efkon", "efkon_response_wait_time"))
				.thenReturn(timeoutProp);
		String reqXML = "<xml>test</xml>";
		 HttpHeaders headers = new HttpHeaders();
	        headers.set("Content-Type", "text/xml; charset=utf-8");
	        headers.set("SOAPAction", "action");
	        HttpEntity<String> requestEntity = new HttpEntity<>(reqXML, headers);
		
		when(restTemplate.exchange(p.getPropertyValue(),HttpMethod.POST, requestEntity, String.class)).thenReturn(ResponseEntity.ok("<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "<s:Body>" +
                "<ProcessDataCIResponse>" +
                "<ProcessDataCIResult>" +
                "<RESP_CODE>000</RESP_CODE>" +
                "</ProcessDataCIResult>" +
                "</ProcessDataCIResponse>" +
                "</s:Body></s:Envelope>"));
		efkonPaymentPosting.requestToHost(reqXML, "action", req);
	}
    
}

