
package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.Writer;
import java.util.Date;

import javax.xml.transform.Result;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.lang3.time.DateUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

import jakarta.xml.soap.SOAPException;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TokenService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.Token;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicket;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicketResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicketResponse2;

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
	private PropertyConfiguration propertyConfiguration;
	private byte[] ticket;

	@BeforeEach
	void setUp() {
		trace = new IMPSReqTrace();
		trace.txnId = "TXN123";
		trace.apiName = "CREDITCARD";

		ticket = new byte[] { 1, 2, 3, 4 };

		propertyConfiguration = new PropertyConfiguration();
		propertyConfiguration.setPropertyValue("OLD_TOKEN");
	}

	private void mockEnvironment() {
		when(env.getProperty("ccTokenUrl")).thenReturn("http://test-url");
		when(env.getProperty("ccTokenAction")).thenReturn("TEST_ACTION");
	}

	private void mockMarshaller() throws Exception {
		doAnswer(invocation -> {
			StreamResult result = invocation.getArgument(1);
			Writer writer = result.getWriter();

			if (writer != null) {
				writer.write("<TestResponse>SUCCESS</TestResponse>");
			}
			return null;
		}).when(jaxb2Mashaller).marshal(any(), any(Result.class));
	}

	private AcquireTicketResponse createSuccessResponse() {
		AcquireTicketResponse2 response2 = new AcquireTicketResponse2();
		response2.setTicket(ticket);

		AcquireTicketResponse response = new AcquireTicketResponse();
		response.setAcquireTicketResult(response2);

		return response;
	}

	private void mockSuccessfulGeneration() throws Exception {
		mockEnvironment();
		mockMarshaller();

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString()))
				.thenReturn(createSuccessResponse());

		when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN")).thenReturn(propertyConfiguration);
	}

	private Token createToken(Date createdDate) {
		Token token = new Token();
		token.setId(1L);
		token.setToken(ticket);
		token.setCreatedDate(createdDate);
		return token;
	}

	// ================================================
	// generateToken(IMPSReqTrace)
	// ================================================

	@Test
	void generateToken_trace_success() throws Exception {
		when(service.findById(1L)).thenReturn(null);
		mockSuccessfulGeneration();

		assertDoesNotThrow(() -> tokenGeneration.generateToken(trace));

		verify(service).findById(1L);
		verify(service).save(any(Token.class));
		verify(propertyService).updatePropertyConfiguration(propertyConfiguration);
	}

	@Test
	void generateToken_trace_existingToken() throws SOAPException {
		Token existingToken = createToken(new Date());

		when(service.findById(1L)).thenReturn(existingToken);

		assertDoesNotThrow(() -> tokenGeneration.generateToken(trace));

		verify(service).findById(1L);
		verify(creditCardApi, never()).enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString());
	}

	@Test
	void generateToken_trace_serviceException() {
		when(service.findById(1L)).thenThrow(new RuntimeException("Database failure"));

		assertDoesNotThrow(() -> tokenGeneration.generateToken(trace));

		verify(service).findById(1L);
	}

	// ================================================
	// generateToken(Token, IMPSReqTrace)
	// ================================================

	@Test
	void generateToken_existingTokenSameDay() {
		Token existingToken = createToken(new Date());

		byte[] result = tokenGeneration.generateToken(existingToken, trace);

		assertArrayEquals(ticket, result);

		verifyNoInteractions(creditCardApi);
		verifyNoInteractions(jaxb2Mashaller);
	}

	@Test
	void generateToken_existingTokenDifferentDay() throws Exception {
		Token existingToken = createToken(DateUtils.addDays(new Date(), -1));

		mockSuccessfulGeneration();

		byte[] result = tokenGeneration.generateToken(existingToken, trace);

		assertArrayEquals(ticket, result);

		verify(creditCardApi).enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString());

		verify(service).save(any(Token.class));
	}

	@Test
	void generateToken_nullToken() throws Exception {
		mockSuccessfulGeneration();

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertArrayEquals(ticket, result);

		verify(creditCardApi).enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString());
	}

	@Test
	void generateToken_nullCreatedDate() throws Exception {
		Token existingToken = createToken(null);

		mockSuccessfulGeneration();

		byte[] result = tokenGeneration.generateToken(existingToken, trace);

		assertArrayEquals(ticket, result);
	}

	@Test
	void generateToken_marshallerException() throws Exception {
		mockEnvironment();

		doThrow(new RuntimeException("Marshaller failure")).when(jaxb2Mashaller).marshal(any(), any(Result.class));

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);
	}

	@Test
	void generateToken_nullTrace() {
		byte[] result = tokenGeneration.generateToken(null, null);

		assertNull(result);
	}

	// ================================================
	// tokenGeneration - API response scenarios
	// ================================================

	@Test
	void tokenGeneration_successResponse() throws Exception {
		mockSuccessfulGeneration();

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertArrayEquals(ticket, result);

		verify(service).save(any(Token.class));
		verify(propertyService).findBySourceAndPropertyName("CREDITCARD", "TOKEN");
		verify(propertyService).updatePropertyConfiguration(propertyConfiguration);
	}

	@Test
	void tokenGeneration_nullApiResponse() throws Exception {
		mockEnvironment();
		mockMarshaller();

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString())).thenReturn(null);

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verify(service, never()).save(any(Token.class));
		verify(propertyService, never()).updatePropertyConfiguration(any());
	}

	@Test
	void tokenGeneration_nullAcquireTicketResult() throws Exception {
		mockEnvironment();
		mockMarshaller();

		AcquireTicketResponse response = new AcquireTicketResponse();
		response.setAcquireTicketResult(null);

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString())).thenReturn(response);

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verify(service, never()).save(any(Token.class));
		verify(propertyService, never()).updatePropertyConfiguration(any());
	}

	@Test
	void tokenGeneration_nullTicket() throws Exception {
		mockEnvironment();
		mockMarshaller();

		AcquireTicketResponse2 response2 = new AcquireTicketResponse2();
		response2.setTicket(null);

		AcquireTicketResponse response = new AcquireTicketResponse();
		response.setAcquireTicketResult(response2);

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString())).thenReturn(response);

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verify(service).save(any(Token.class));
	}

	@Test
	void tokenGeneration_creditClientException() throws Exception {
		mockEnvironment();
		mockMarshaller();

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString()))
				.thenThrow(new RuntimeException("Credit API failure"));

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verify(service, never()).save(any(Token.class));
	}

	// ================================================
	// PropertyService scenarios
	// ================================================

	@Test
	void tokenGeneration_propertyConfigurationNull() throws Exception {
		mockEnvironment();
		mockMarshaller();

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString()))
				.thenReturn(createSuccessResponse());

		when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN")).thenReturn(null);

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verify(service).save(any(Token.class));
		verify(propertyService, never()).updatePropertyConfiguration(any());
	}

	@Test
	void tokenGeneration_propertyServiceException() throws Exception {
		mockEnvironment();
		mockMarshaller();

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString()))
				.thenReturn(createSuccessResponse());

		when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN"))
				.thenThrow(new RuntimeException("Property service failure"));

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verify(service).save(any(Token.class));
	}

	@Test
	void tokenGeneration_updatePropertyException() throws Exception {
		mockEnvironment();
		mockMarshaller();

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), anyString(), anyString()))
				.thenReturn(createSuccessResponse());

		when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN")).thenReturn(propertyConfiguration);

		doThrow(new RuntimeException("Update failure")).when(propertyService)
				.updatePropertyConfiguration(propertyConfiguration);

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verify(service).save(any(Token.class));
		verify(propertyService).updatePropertyConfiguration(propertyConfiguration);
	}

	// ================================================
	// Environment scenarios
	// ================================================

	@Test
	void tokenGeneration_environmentException() {
		when(env.getProperty("ccTokenUrl")).thenThrow(new RuntimeException("Environment failure"));

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertNull(result);

		verifyNoInteractions(creditCardApi);
	}

	@Test
	void tokenGeneration_nullEnvironmentProperties() throws Exception {
		when(env.getProperty("ccTokenUrl")).thenReturn(null);
		when(env.getProperty("ccTokenAction")).thenReturn(null);

		mockMarshaller();

		when(creditCardApi.enquiryCreditCard(any(AcquireTicket.class), isNull(), isNull()))
				.thenReturn(createSuccessResponse());

		when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN")).thenReturn(propertyConfiguration);

		byte[] result = tokenGeneration.generateToken(null, trace);

		assertArrayEquals(ticket, result);
	}
}
