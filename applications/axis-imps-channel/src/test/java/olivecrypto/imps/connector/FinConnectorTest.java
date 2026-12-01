package olivecrypto.imps.connector;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.RequestBodySpec;
import org.springframework.web.reactive.function.client.WebClient.RequestBodyUriSpec;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersSpec;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.UdirResponse;
import reactor.core.publisher.Mono;

class FinConnectorTest {

    @InjectMocks
    private FinConnector finConnector;

    @Mock
    private WebClient webClientFin;

    @Mock
    private WebClient.Builder webClientBuilder;

    @Mock
    private RequestBodyUriSpec requestBodyUriSpec;

    @Mock
    private RequestBodySpec requestBodySpec;

    @Mock
    private RequestHeadersSpec requestHeadersSpec;

    @Mock
    private ResponseSpec responseSpec;

    private RaiseComplaint raiseComplaint;
    private UdirResponse udirResponse;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Set properties
        ReflectionTestUtils.setField(finConnector, "webclientAddrFin", "http://localhost:8080");
        ReflectionTestUtils.setField(finConnector, "webClientMaxInMemorySize", 30);

        // Initialize WebClient
        when(webClientBuilder.baseUrl("http://localhost:8080")).thenReturn(webClientBuilder);
        //when(webClientBuilder.exchangeStrategies(any())).thenReturn(webClientBuilder);
        when(webClientBuilder.build()).thenReturn(webClientFin);
        finConnector.init();

        // Setup RaiseComplaint
        raiseComplaint = new RaiseComplaint();
        raiseComplaint.setTxnid("AXB1wer4r45455345yyffggnsh1w3edgdc");
        raiseComplaint.setOrgTxnId("ORG12345");
        raiseComplaint.setReqadjflag("RET");
        raiseComplaint.setReqadjcode("114");
        raiseComplaint.setInitiationMode("MOBILE");
        raiseComplaint.setSubType("COMPLAINT");
        raiseComplaint.setType("IMPS");
        raiseComplaint.setMob_service_provider_id("PROV001");
        raiseComplaint.setRequest_id("AXBSUDHEERABT09");
        raiseComplaint.setRequest_type("RAISE");
        raiseComplaint.setRemittor_mobile_number("9876543210");
        raiseComplaint.setRemittor_mmid("MMID1234");
        raiseComplaint.setRemittor_accnt_num("123456789012");
        raiseComplaint.setRemittor_name("John Doe");
        raiseComplaint.setAmount("9900");
        raiseComplaint.setRemarks("Test complaint");
        raiseComplaint.setTran_init_channel_name("APP");
        raiseComplaint.setRrn("407612345964");
        raiseComplaint.setTxndate("16-MAR-24 12.29.23.074000000PM");
        raiseComplaint.setChecksum("checksum123");
        raiseComplaint.setChannel("IMPS");
        raiseComplaint.setReqId("REQ001");
        raiseComplaint.setReqTrace(new IMPSReqTrace(null, "RAISECOMPLAINT"));

        // Setup UdirResponse
        udirResponse = new UdirResponse();
        udirResponse.setCode("00");
        udirResponse.setResult("SUCCESS");
      //  udirResponse.setRequestid("AXBSUDHEERABT09");
        udirResponse.setRrn("407612345964");
        udirResponse.setTxndate("16-MAR-24 12.29.23.074000000PM");
    }

    @Test
    void testGetComplaintRespSuccess() {
    	
        String uri = "/udir/raisecomplaint/txnId" + raiseComplaint.getTxnid();
        ParameterizedTypeReference<UdirResponse> responseType = 
                new ParameterizedTypeReference<UdirResponse>() {};
        when(webClientFin.post()).thenReturn(requestBodyUriSpec);
        when(requestBodyUriSpec.uri(eq(uri), eq(raiseComplaint.getTxnid()))).thenReturn(requestBodySpec);
        when(requestBodySpec.contentType(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);
        when(requestBodySpec.accept(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);
        when(requestBodySpec.bodyValue(raiseComplaint)).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(eq(responseType))).thenReturn(Mono.just(udirResponse));

        finConnector.getComplaintResp(raiseComplaint);

    }

    @Test
    void testGetComplaintRespInvalidInput() {
        // Arrange
        RaiseComplaint invalidReq = new RaiseComplaint(); // Missing required fields
        invalidReq.setReqTrace(new IMPSReqTrace(null, "RAISECOMPLAINT"));
        String uri = "/udir/raisecomplaint/txnId" + invalidReq.getTxnid();
        when(webClientFin.post()).thenReturn(requestBodyUriSpec);
        when(requestBodyUriSpec.uri(eq(uri), eq(invalidReq.getTxnid()))).thenReturn(requestBodySpec);
        when(requestBodySpec.contentType(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);
        when(requestBodySpec.accept(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);
        when(requestBodySpec.bodyValue(invalidReq)).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        //when(responseSpec.bodyToMono(any())).thenReturn(Mono.just(udirResponse));

        // Act
        UdirResponse result = finConnector.getComplaintResp(invalidReq);

        // Assert
        assertNotNull(result);
        assertEquals("00", result.getCode());
        assertEquals("SUCCESS", result.getResult());
        verify(webClientFin).post();
        verify(requestBodyUriSpec).uri(eq(uri), eq(invalidReq.getTxnid()));
    }

    @Test
    void testGetComplaintRespWebClientError() {
        // Arrange
        String uri = "/udir/raisecomplaint/txnId" + raiseComplaint.getTxnid();
        when(webClientFin.post()).thenReturn(requestBodyUriSpec);
        when(requestBodyUriSpec.uri(eq(uri), eq(raiseComplaint.getTxnid()))).thenReturn(requestBodySpec);
        when(requestBodySpec.contentType(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);
        when(requestBodySpec.accept(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);
        when(requestBodySpec.bodyValue(raiseComplaint)).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
       // when(responseSpec.bodyToMono(any())).thenReturn(Mono.error(new RuntimeException("WebClient error")));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> finConnector.getComplaintResp(raiseComplaint));
        verify(webClientFin).post();
        verify(requestBodyUriSpec).uri(eq(uri), eq(raiseComplaint.getTxnid()));
    }

    @Test
    void testWebClientInitialization() {
        // Assert
        assertNotNull(finConnector);
        assertEquals("http://localhost:8080", ReflectionTestUtils.getField(finConnector, "webclientAddrFin"));
        assertEquals(30, ReflectionTestUtils.getField(finConnector, "webClientMaxInMemorySize"));
        verify(webClientBuilder).baseUrl("http://localhost:8080");
        //verify(webClientBuilder).exchangeStrategies(any());
        verify(webClientBuilder).build();
    }
}