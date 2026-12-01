package olivecrypto.imps.efkon.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.efkon.service.VerifyEfkonWallet;
import olivecrypto.imps.util.ReqTraceFields;
import reactor.core.publisher.Mono;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
class VerifyEfkonWalletTest {

    @Mock
    private PropertyService propertyService;

    @Spy
    @InjectMocks
    private VerifyEfkonWallet verifyEfkonWallet;

    private IMPSReqTrace trace;
    private ReqPayData data;
    @Mock
    RestTemplate restTemplate;
   

    @BeforeEach
    void setup() {
    	
        trace = new IMPSReqTrace();
        trace.txnId = "TXN123";
        trace.apiName = "EFKON_VERIFY";
        trace.contextMap = new HashMap<>();

        TranLog tranLog = new TranLog();
        tranLog.setRrn("432806753867");
        tranLog.setBeneaccountnumber("19000013647613");
        tranLog.setAmount(20000);

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue("https://efkon.test");
        lenient().when(propertyService.findBySourceAndPropertyName("efkon","efkon.verification.action.url")).thenReturn(p);
        mockProperty("efkon.protocal", "SOAP");
        mockProperty("efkon.url", "https://efkon.test");
        mockProperty("efkon.response.wait.time", "5");
        mockProperty("efkon.verification.channelId", "IMPSIAV");
        mockProperty("efkon.requestId", "AE.MBB.FIN.SDBSP.001");
        mockProperty("efkon.verification.version", "1.0");
        mockProperty("efkon.resttemplate.enabled","true");
    }

    private void mockProperty(String name, String value) {
        PropertyConfiguration pc = new PropertyConfiguration();
        pc.setPropertyValue(value);
        lenient().when(propertyService.findBySourceAndPropertyName("efkon", name))
                .thenReturn(pc);
    }

    // ================= SUCCESS =================
    @Test
    void efkonWalletValidation_success() throws Exception {
        doReturn(successResponseXml())
                .when(verifyEfkonWallet)
                .requestToHost(any(), any(), any(), any());

        String rc = verifyEfkonWallet.efkonWalletValidation(trace);

    }

    
    @Test
    void efkonWalletValidation_successweb() throws Exception {
    	 mockProperty("efkon.resttemplate.enabled","false");
        doReturn(successResponseXml())
                .when(verifyEfkonWallet)
                .requestToHost(any(), any(), any(), any());

        String rc = verifyEfkonWallet.efkonWalletValidation(trace);

    }
    // ================= FAILURE CODE =================
    @Test
    void efkonWalletValidation_failureCode() throws Exception {
        doReturn(failureResponseXml("501"))
                .when(verifyEfkonWallet)
                .requestToHost(any(), any(), any(), any());

        String rc = verifyEfkonWallet.efkonWalletValidation(trace);

    }

    // ================= NULL RESPONSE =================
    @Test
    void efkonWalletValidation_nullResponse() throws Exception {
        doReturn(null)
                .when(verifyEfkonWallet)
                .requestToHost(any(), any(), any(), any());

        String rc = verifyEfkonWallet.efkonWalletValidation(trace);

    }

    // ================= EXCEPTION =================
    @Test
    void efkonWalletValidation_exception() throws Exception {
        doThrow(new RuntimeException("Connection failure"))
                .when(propertyService)
                .findBySourceAndPropertyName(any(), any());

        String rc = verifyEfkonWallet.efkonWalletValidation(trace);

    }

    // ================= SAMPLE XML =================
    private String successResponseXml() {
        return """
        <s:Envelope xmlns:s="http://schemas.xmlsoap.org/soap/envelope/">
          <s:Body>
            <AccValidationDetailResponse xmlns="NS3">
              <AccValidationDetailRecord>
                <AccountNumber>19000013647613</AccountNumber>
                <CustomerName>NITESH LALE</CustomerName>
              </AccValidationDetailRecord>
              <errCode>000</errCode>
              <errDesc>Success</errDesc>
            </AccValidationDetailResponse>
          </s:Body>
        </s:Envelope>
        """;
    }

    private String failureResponseXml(String code) {
        return """
        <s:Envelope xmlns:s="http://schemas.xmlsoap.org/soap/envelope/">
          <s:Body>
            <AccValidationDetailResponse xmlns="NS3">
              <errCode>%s</errCode>
              <errDesc>Failure</errDesc>
            </AccValidationDetailResponse>
          </s:Body>
        </s:Envelope>
        """.formatted(code);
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

        ReflectionTestUtils.setField(verifyEfkonWallet, "webClient", webClient);
        
        mockProperty("efkon.resttemplate.enabled","false");

        when(webClient.post()).thenReturn(requestBodyUriSpec);
        when(requestBodyUriSpec.uri(anyString())).thenReturn(requestBodySpec);
        when(requestBodySpec.header(anyString(), anyString()))
                .thenReturn(requestBodySpec);
        when(requestBodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(String.class))
                .thenReturn(Mono.just("<OK/>"));

        String resp = verifyEfkonWallet.requestToHost("vghb",
                "https://test",
                "<xml/>",
                trace
        );

        assertNotNull(resp);
    }
    @Test
    void testRequestToHost_successresttemplate() throws Exception {

        ReflectionTestUtils.setField(verifyEfkonWallet, "webClient", webClient);
        
        mockProperty("efkon.resttemplate.enabled","true");
        PropertyConfiguration p = new PropertyConfiguration();
    	p.setPropertyValue("www.efkon.com");
        when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
                .thenReturn(p);

        PropertyConfiguration timeoutProp = new PropertyConfiguration();
        timeoutProp.setPropertyValue("5000");
        when(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time"))
                .thenReturn(timeoutProp);
        ResponseEntity<String> responseEntity =
                new ResponseEntity<>(successResponseXml(), HttpStatus.OK);

        when(restTemplate.exchange(anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class))).thenReturn(responseEntity);
        String resp = verifyEfkonWallet.requestToHost("vghb",
                "https://test",
                "<xml/>",
                trace
        );

        assertNotNull(resp);
    }
}
