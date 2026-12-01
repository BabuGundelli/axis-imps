package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.io.StringWriter;
import java.util.Date;

import javax.xml.transform.stream.StreamResult;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TokenService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.Token;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.*;

@ExtendWith(MockitoExtension.class)
class TokenGenerationTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private TokenService service;

    @Mock
    private CreditClient creditCardApi;

    @Mock
    private Jaxb2Marshaller jaxb2Mashaller;

    @Mock
    private Environment env;

    @InjectMocks
    private TokenGeneration tokenGeneration;

    private IMPSReqTrace trace;

    @BeforeEach
    void setup() {
        trace = new IMPSReqTrace("PAY", "TXN12345");
    }

    @Test
    void testGenerateToken_mainSuccess() {
        Token token = new Token();
        token.setToken(new byte[]{1,2});
        token.setCreatedDate(new Date());

        when(service.findById(1L)).thenReturn(token);

        tokenGeneration.generateToken(trace);

        verify(service).findById(1L);
    }

    @Test
    void testGenerateToken_mainException() {
        when(service.findById(1L)).thenThrow(new RuntimeException());

        tokenGeneration.generateToken(trace);

        verify(service).findById(1L);
    }

    @Test
    void testGenerateToken_tokenNull() {
        byte[] result = tokenGeneration.generateToken(null, trace);
        assertNull(result);
    }

    @Test
    void testGenerateToken_sameDay() {
        Token token = new Token();
        token.setToken(new byte[]{10});
        token.setCreatedDate(new Date());

        byte[] result = tokenGeneration.generateToken(token, trace);

        assertArrayEquals(new byte[]{10}, result);
    }

    @Test
    void testGenerateToken_differentDay() {
        Token token = new Token();
        token.setToken(new byte[]{10});
        token.setCreatedDate(new Date(System.currentTimeMillis() - 86400000));

        byte[] result = tokenGeneration.generateToken(token, trace);

        assertNull(result);
    }

    @Test
    void testTokenGeneration_fullFlow() throws Exception {

        when(env.getProperty("ccTokenUrl")).thenReturn("url");
        when(env.getProperty("ccTokenAction")).thenReturn("action");

        doNothing().when(jaxb2Mashaller).marshal(any(), any(StreamResult.class));

        AcquireTicketResponse response = mock(AcquireTicketResponse.class);
        AcquireTicketResponse2 response2 = mock(AcquireTicketResponse2.class);

        byte[] ticket = new byte[]{1,2,3};

        when(response.getAcquireTicketResult()).thenReturn(response2);
        when(response2.getTicket()).thenReturn(ticket);

        when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString())).thenReturn(response);

        PropertyConfiguration pc = new PropertyConfiguration();
        when(propertyService.findBySourceAndPropertyName(any(), any())).thenReturn(pc);

        byte[] result = tokenGeneration.generateToken(null, trace);

        verify(service, atLeastOnce()).save(any());
        verify(propertyService).updatePropertyConfiguration(any());

        assertNotNull(result);
    }

    @Test
    void testTokenGeneration_responseNull() throws Exception {

        when(env.getProperty(any())).thenReturn("value");

        doNothing().when(jaxb2Mashaller).marshal(any(), any(StreamResult.class));

        when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString())).thenReturn(null);

        byte[] result = tokenGeneration.generateToken(null, trace);

        assertNull(result);
    }

    @Test
    void testTokenGeneration_exception() throws Exception {

        when(env.getProperty(any())).thenThrow(new RuntimeException());

        byte[] result = tokenGeneration.generateToken(null, trace);

        assertNull(result);
    }
}