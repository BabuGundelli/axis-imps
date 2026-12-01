package olivecrypto.imps.css;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.cc.css.CSSValidationService;
import olivecrypto.imps.cc.css.CreateCreditCardTranlogService;
import olivecrypto.imps.cc.css.CreditAmountValidationRequest;
import olivecrypto.imps.cc.css.CreditAmountValidationResponse;
import olivecrypto.imps.cc.css.CssValidationClient;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.AESCryptoUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class CSSValidationServiceTest {

	private static final String TXN_ID = "TXNABC12345";
	private static final String RRN = "123456789012";

	private static final String NORMAL_CARD = "1234567890123456";
	private static final String VIRTUAL_CARD = "9112345678901234";

	private static final String AES_KEY = "12345678901234567890123456789012";


	private static final String ALGORITHM = "AES/GCM/NoPadding";

	@Mock
	private PropertyService propertyService;

	@Mock
	private CssValidationClient cssValidationClient;

	@Mock
	private CreateCreditCardTranlogService createCreditCardTranlogService;

	@Mock
	private PropertyConfiguration usernameProperty;

	@Mock
	private PropertyConfiguration passwordProperty;

	@Mock
	private PropertyConfiguration channelIdProperty;

	@Mock
	private PropertyConfiguration virtualCcDisabledProperty;

	private CSSValidationService service;
	private TranLog tranLog;
	private IMPSReqTrace trace;

	@BeforeEach
	void setUp() {

		service = new CSSValidationService(propertyService, cssValidationClient, createCreditCardTranlogService);

		tranLog = new TranLog();
		tranLog.setTxnid(TXN_ID);
		tranLog.setRrn(RRN);
		tranLog.setAmount(10000);
		tranLog.setBeneaccountnumber(NORMAL_CARD);

		trace = new IMPSReqTrace();
		trace.txnId = TXN_ID;
		trace.apiName = "CSS";
		trace.contextMap = new HashMap<>();

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, NORMAL_CARD);
	}

	// Successful processing

	@Test
	void testProcessCssPrimeEnquiry_Success() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);
		CreditAmountValidationResponse response = createValidResponse();

		doNothing().when(spyService).validateVirtualCreditCard(tranLog, trace);

		doReturn(response).when(spyService).invokeCssValidation(tranLog, trace);

		String result = spyService.processCssPrimeEnquiry(trace);

		assertEquals(ResultCode.TXN_SUCESS, result);
		assertEquals(NORMAL_CARD, tranLog.getCreditaccountnumber());

		verify(spyService).validateVirtualCreditCard(tranLog, trace);
		verify(spyService).invokeCssValidation(tranLog, trace);
	}

	// Invalid response handling

	@Test
	void testProcessCssPrimeEnquiry_InvalidResponse() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);

		doNothing().when(spyService).validateVirtualCreditCard(tranLog, trace);

		doReturn(createInvalidResponse()).when(spyService).invokeCssValidation(tranLog, trace);

		String result = spyService.processCssPrimeEnquiry(trace);

		assertEquals(ResultCode.INVALID_MAS, result);

		verify(spyService).invokeCssValidation(tranLog, trace);
	}

	// IMPS exception handling

	@Test
	void testProcessCssPrimeEnquiry_IMPSException() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);

		doThrow(new IMPSException(ResultCode.INVALID_MAS, "Virtual Credit Card Disabled")).when(spyService)
				.validateVirtualCreditCard(tranLog, trace);

		String result = spyService.processCssPrimeEnquiry(trace);

		assertEquals(ResultCode.INVALID_MAS, result);

		verify(spyService).validateVirtualCreditCard(tranLog, trace);

		verify(spyService, never()).invokeCssValidation(any(), any());
	}

	// Runtime exception handling

	@Test
	void testProcessCssPrimeEnquiry_RuntimeException() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);

		doThrow(new RuntimeException("Test Exception")).when(spyService).validateVirtualCreditCard(tranLog, trace);

		String result = spyService.processCssPrimeEnquiry(trace);

		assertEquals(ResultCode.INVALID_MAS, result);
	}

	// Null transaction handling

	@Test
	void testProcessCssPrimeEnquiry_NullTranLog() {

		trace.contextMap.put(ReqTraceFields.TRANLOG, null);

		String result = service.processCssPrimeEnquiry(trace);

		assertEquals(ResultCode.INVALID_MAS, result);
	}

	// Enabled virtual card

	@Test
	void testValidateVirtualCreditCard_Enabled() throws Exception {

		tranLog.setBeneaccountnumber(VIRTUAL_CARD);

		stubVirtualCardProperty("false");

		assertDoesNotThrow(() -> service.validateVirtualCreditCard(tranLog, trace));

		verify(propertyService).findBySourceAndPropertyName("creditcard", "virtual.cc.disabled");
	}

	// Disabled virtual card

	@Test
	void testValidateVirtualCreditCard_Disabled() {

		tranLog.setBeneaccountnumber(VIRTUAL_CARD);

		stubVirtualCardProperty("true");

		IMPSException exception = assertThrows(IMPSException.class,
				() -> service.validateVirtualCreditCard(tranLog, trace));

		assertEquals("Virtual Credit Card Disabled", exception.getDescription());
	}

	// Uppercase property handling

	@Test
	void testValidateVirtualCreditCard_DisabledUpperCase() {

		tranLog.setBeneaccountnumber(VIRTUAL_CARD);

		stubVirtualCardProperty("TRUE");

		IMPSException exception = assertThrows(IMPSException.class,
				() -> service.validateVirtualCreditCard(tranLog, trace));

		assertEquals("Virtual Credit Card Disabled", exception.getDescription());
	}

	// Normal card handling

	@Test
	void testValidateVirtualCreditCard_NormalCard() throws Exception {

		tranLog.setBeneaccountnumber(NORMAL_CARD);

		assertDoesNotThrow(() -> service.validateVirtualCreditCard(tranLog, trace));

		verify(propertyService, never()).findBySourceAndPropertyName("creditcard", "virtual.cc.disabled");
	}

	// Short account handling

	@Test
	void testValidateVirtualCreditCard_Non16DigitAccount() throws Exception {

		tranLog.setBeneaccountnumber("911234567890");

		assertDoesNotThrow(() -> service.validateVirtualCreditCard(tranLog, trace));

		verify(propertyService, never()).findBySourceAndPropertyName("creditcard", "virtual.cc.disabled");
	}

	// Null account handling

	@Test
	void testValidateVirtualCreditCard_NullAccount() {

	    tranLog.setBeneaccountnumber(null);

	    assertDoesNotThrow(() -> service.validateVirtualCreditCard(tranLog, trace));

	    verify(propertyService, never())
	            .findBySourceAndPropertyName("creditcard", "virtual.cc.disabled");
	}

	// Normal card request

	@Test
	void testPrepareCssValidationRequest_NormalCard() throws Exception {

		stubCssProperties();

		tranLog.setRrn(RRN);
		tranLog.setAmount(10000);
		tranLog.setBeneaccountnumber(NORMAL_CARD);

		CreditAmountValidationRequest request = service.prepareCssValidationRequest(tranLog, trace);

		assertNotNull(request);
		assertNotNull(request.getRequest());

		CreditAmountValidationRequest.Request req = request.getRequest();

		assertNotNull(req.getHeader());
		assertNotNull(req.getHeader().getSessionInfo());
		assertNotNull(req.getBody());
		assertNotNull(req.getBody().getCreditAmountValidation());

		CreditAmountValidationRequest.SessionInfo session = req.getHeader().getSessionInfo();

		CreditAmountValidationRequest.CreditAmountValidation validation = req.getBody().getCreditAmountValidation();

		assertEquals("username", session.getUserName());
		assertEquals("password", session.getPassword());
		assertEquals("IMPS", session.getChannelId());

		assertEquals("902" + RRN, validation.getReferenceId());
		assertEquals("IMPS", validation.getChannel());
		assertEquals("CC", validation.getProductCode());
		assertEquals("100.00", validation.getAmount());

		assertEquals("Card", validation.getIdentifierType());
		assertEquals("", validation.getMobileNo());
		assertEquals(NORMAL_CARD, validation.getCardNo());
		assertEquals("", validation.getCardLast4Digit());

		verifyPropertyLookups();
	}

	// Virtual card request

	@Test
	void testPrepareCssValidationRequest_VirtualCreditCard() throws Exception {

		stubCssProperties();

		tranLog.setRrn(RRN);
		tranLog.setAmount(25000);
		tranLog.setBeneaccountnumber(VIRTUAL_CARD);

		CreditAmountValidationRequest request = service.prepareCssValidationRequest(tranLog, trace);

		assertNotNull(request);

		CreditAmountValidationRequest.CreditAmountValidation validation = request.getRequest().getBody()
				.getCreditAmountValidation();

		assertEquals("902" + RRN, validation.getReferenceId());
		assertEquals("IMPS", validation.getChannel());
		assertEquals("CC", validation.getProductCode());
		assertEquals("250.00", validation.getAmount());

		assertEquals("Mobile", validation.getIdentifierType());
		assertEquals("1234567890", validation.getMobileNo());
		assertEquals(VIRTUAL_CARD, validation.getCardNo());
		assertEquals("1234", validation.getCardLast4Digit());

		verifyPropertyLookups();
	}

	// Short account request

	@Test
	void testPrepareCssValidationRequest_ShortAccount() throws Exception {

		stubCssProperties();

		tranLog.setAmount(12345);
		tranLog.setBeneaccountnumber("1234567890");

		CreditAmountValidationRequest request = service.prepareCssValidationRequest(tranLog, trace);

		assertNotNull(request);

		CreditAmountValidationRequest.CreditAmountValidation validation = request.getRequest().getBody()
				.getCreditAmountValidation();

		assertEquals("Card", validation.getIdentifierType());
		assertEquals("", validation.getMobileNo());
		assertEquals("1234567890", validation.getCardNo());
		assertEquals("", validation.getCardLast4Digit());
		assertEquals("123.45", validation.getAmount());
	}

	// Null account request

	@Test
	void testPrepareCssValidationRequest_NullBeneAccount() throws Exception {

		stubCssProperties();

		tranLog.setAmount(10000);
		tranLog.setBeneaccountnumber(null);

		CreditAmountValidationRequest request = service.prepareCssValidationRequest(tranLog, trace);

		assertNotNull(request);

		CreditAmountValidationRequest.CreditAmountValidation validation = request.getRequest().getBody()
				.getCreditAmountValidation();

		assertEquals("Card", validation.getIdentifierType());
		assertNull(validation.getCardNo());
		assertEquals("", validation.getMobileNo());
		assertEquals("", validation.getCardLast4Digit());
		assertEquals("100.00", validation.getAmount());
	}

	// Null amount handling

	@Test
	void testPrepareCssValidationRequest_NullAmount() {

		stubCssProperties();
		tranLog.setAmount(null);

		IMPSException exception = assertThrows(IMPSException.class,
				() -> service.prepareCssValidationRequest(tranLog, trace));

		assertEquals("Exception while preparing CSS API Request", exception.getDescription());
	}

	// Property exception handling

	@Test
	void testPrepareCssValidationRequest_PropertyException() {

	    when(propertyService.findBySourceAndPropertyName(
	            "imps.creditcard.css", "channel.username"))
	            .thenThrow(new RuntimeException("Property DB failure"));

	    IMPSException exception = assertThrows(IMPSException.class,
	            () -> service.prepareCssValidationRequest(tranLog, trace));

	    assertEquals("Exception while preparing CSS API Request",
	            exception.getDescription());
	}

	// Successful CSS invocation

	@Test
	void testInvokeCssValidation_Success() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);

		stubEncryptionProperties(spyService);

		CreditAmountValidationRequest request = new CreditAmountValidationRequest();

		CreditAmountValidationResponse response = createValidResponse();

		doReturn(request).when(spyService).prepareCssValidationRequest(tranLog, trace);

		doReturn(response).when(spyService).decryptResponse("encryptedResponse", AES_KEY, ALGORITHM, trace);

		doReturn(true).when(spyService).isValidResponse(response, trace);

		when(cssValidationClient.requestToHost("encryptedRequest", trace)).thenReturn("encryptedResponse");

		try (MockedStatic<AESCryptoUtil> crypto = Mockito.mockStatic(AESCryptoUtil.class)) {

			crypto.when(() -> AESCryptoUtil.encryptAES(anyString(), eq(AES_KEY),eq(ALGORITHM)))
					.thenReturn("encryptedRequest");

			CreditAmountValidationResponse result = spyService.invokeCssValidation(tranLog, trace);

			assertNotNull(result);
			assertSame(response, result);

			verify(spyService).prepareCssValidationRequest(tranLog, trace);

			verify(cssValidationClient).requestToHost("encryptedRequest", trace);

			verify(spyService).decryptResponse("encryptedResponse", AES_KEY, ALGORITHM,trace);

			verify(createCreditCardTranlogService).saveCreditCardTranLog(tranLog, response, trace, true);
		}
	}

	// Null CSS response

	@Test
	void testInvokeCssValidation_NullResponse() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);

		stubEncryptionProperties(spyService);

		doReturn(new CreditAmountValidationRequest()).when(spyService).prepareCssValidationRequest(tranLog, trace);

		when(cssValidationClient.requestToHost("encryptedRequest", trace)).thenReturn(null);

		try (MockedStatic<AESCryptoUtil> crypto = Mockito.mockStatic(AESCryptoUtil.class)) {

			crypto.when(() -> AESCryptoUtil.encryptAES(anyString(), anyString(),anyString()))
					.thenReturn("encryptedRequest");

			IMPSException exception = assertThrows(IMPSException.class,
					() -> spyService.invokeCssValidation(tranLog, trace));

			assertEquals("Invalid CSS Response", exception.getDescription());
			verify(cssValidationClient).requestToHost("encryptedRequest", trace);

			verify(spyService, never()).decryptResponse(anyString(), anyString(), anyString(),any());

			verify(createCreditCardTranlogService, never()).saveCreditCardTranLog(any(), any(), any(), anyBoolean());
		}
	}

	// Blank CSS response

	@Test
	void testInvokeCssValidation_BlankResponse() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);

		stubEncryptionProperties(spyService);

		doReturn(new CreditAmountValidationRequest()).when(spyService).prepareCssValidationRequest(tranLog, trace);

		when(cssValidationClient.requestToHost("encryptedRequest", trace)).thenReturn("   ");

		try (MockedStatic<AESCryptoUtil> crypto = Mockito.mockStatic(AESCryptoUtil.class)) {

			crypto.when(() -> AESCryptoUtil.encryptAES(anyString(), anyString(),anyString()))
					.thenReturn("encryptedRequest");

			IMPSException exception = assertThrows(IMPSException.class,
					() -> spyService.invokeCssValidation(tranLog, trace));

			assertEquals("Invalid CSS Response", exception.getDescription());		}
	}

	// Request preparation failure

	@Test
	void testInvokeCssValidation_PrepareRequestException() throws Exception {

		CSSValidationService spyService = Mockito.spy(service);

		stubEncryptionProperties(spyService);

		doThrow(new IMPSException(ResultCode.INVALID_MAS, "Request preparation failed")).when(spyService)
				.prepareCssValidationRequest(tranLog, trace);

		IMPSException exception = assertThrows(IMPSException.class,
				() -> spyService.invokeCssValidation(tranLog, trace));

		assertEquals("Request preparation failed", exception.getDescription());

		verify(cssValidationClient, never()).requestToHost(anyString(), any());
	}

	// Successful response decryption

	@Test
	void testDecryptResponse_Success() throws Exception {
		// Tests successful response decryption
		String decryptedJson = """
				{
				  "response": {
				    "header": {
				      "result": "Success",
				      "respCode": "000"
				    },
				    "body": {
				      "creditAmountValidationResponse": {
				        "isAllowed": "Yes"
				      }
				    }
				  }
				}
				""";

		try (MockedStatic<AESCryptoUtil> crypto = Mockito.mockStatic(AESCryptoUtil.class)) {

			crypto.when(() -> AESCryptoUtil.decryptAES(eq("encryptedResponse"), eq("key"),
					eq("AES/GCM/NoPadding"))).thenReturn(decryptedJson);

			CreditAmountValidationResponse result = service.decryptResponse("encryptedResponse", "key",
					"AES/GCM/NoPadding",trace);

			assertNotNull(result);

		}
	}

	// Decryption failure

	@Test
	void testDecryptResponse_InvalidEncryptedResponse() {

		try (MockedStatic<AESCryptoUtil> crypto = Mockito.mockStatic(AESCryptoUtil.class)) {

			crypto.when(() -> AESCryptoUtil.decryptAES(anyString(), anyString(),anyString()))
					.thenThrow(new RuntimeException("Decryption failed"));

			assertThrows(RuntimeException.class,
					() -> service.decryptResponse("encryptedResponse", "key", ALGORITHM,trace));
		}
	}

	// Invalid JSON handling

	@Test
	void testDecryptResponse_InvalidJson() {

		try (MockedStatic<AESCryptoUtil> crypto = Mockito.mockStatic(AESCryptoUtil.class)) {

			crypto.when(() -> AESCryptoUtil.decryptAES(anyString(), anyString(), anyString()))
					.thenReturn("invalid-json");

			assertThrows(Exception.class,
					() -> service.decryptResponse("encryptedResponse", "key", ALGORITHM, trace));
		}
	}

	// Valid response validation

	@Test
	void testIsValidResponse_Valid() {

		CreditAmountValidationResponse response = createValidResponse();

		assertTrue(service.isValidResponse(response, trace));
	}

	// Null response validation

	@Test
	void testIsValidResponse_NullResponse() {

		assertFalse(service.isValidResponse(null, trace));
	}

	// Missing response validation

	@Test
	void testIsValidResponse_NullResponseObject() {

		CreditAmountValidationResponse response = new CreditAmountValidationResponse();

		assertFalse(service.isValidResponse(response, trace));
	}

	// Missing header validation

	@Test
	void testIsValidResponse_NullHeader() {

		CreditAmountValidationResponse response = new CreditAmountValidationResponse();

		CreditAmountValidationResponse.Response responseObject = new CreditAmountValidationResponse.Response();

		response.setResponse(responseObject);

		assertFalse(service.isValidResponse(response, trace));
	}

	// Missing body validation

	@Test
	void testIsValidResponse_NullBody() {

		CreditAmountValidationResponse response = new CreditAmountValidationResponse();

		CreditAmountValidationResponse.Response responseObject = new CreditAmountValidationResponse.Response();

		responseObject.setHeader(new CreditAmountValidationResponse.Header());

		response.setResponse(responseObject);

		assertFalse(service.isValidResponse(response, trace));
	}

	// Missing validation data

	@Test
	void testIsValidResponse_NullCreditAmountValidation() {

		CreditAmountValidationResponse response = new CreditAmountValidationResponse();

		CreditAmountValidationResponse.Response responseObject = new CreditAmountValidationResponse.Response();

		responseObject.setHeader(new CreditAmountValidationResponse.Header());

		responseObject.setBody(new CreditAmountValidationResponse.Body());

		response.setResponse(responseObject);

		assertFalse(service.isValidResponse(response, trace));
	}

	// Invalid result validation

	@Test
	void testIsValidResponse_InvalidResult() {

		CreditAmountValidationResponse response = createValidResponse();

		response.getResponse().getHeader().setResult("Failed");

		assertFalse(service.isValidResponse(response, trace));
	}

	// Invalid response code

	@Test
	void testIsValidResponse_InvalidRespCode() {

		CreditAmountValidationResponse response = createValidResponse();

		response.getResponse().getHeader().setRespCode("999");

		assertFalse(service.isValidResponse(response, trace));
	}

	// Invalid allowed flag

	@Test
	void testIsValidResponse_InvalidAllowed() {

		CreditAmountValidationResponse response = createValidResponse();

		response.getResponse().getBody().getCreditAmountValidationResponse().setIsAllowed("No");

		assertFalse(service.isValidResponse(response, trace));
	}

	// Case insensitive validation

	@Test
	void testIsValidResponse_CaseInsensitive() {

		CreditAmountValidationResponse response = createValidResponse();

		response.getResponse().getHeader().setResult("SUCCESS");

		response.getResponse().getHeader().setRespCode("000");

		response.getResponse().getBody().getCreditAmountValidationResponse().setIsAllowed("YES");

		assertTrue(service.isValidResponse(response, trace));
	}

	// Property retrieval

	@Test
	void testGetProperty() {

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "channel.username"))
				.thenReturn(usernameProperty);

		when(usernameProperty.getPropertyValue()).thenReturn("testUser");

		String result = service.getProperty("imps.creditcard.css", "channel.username");

		assertEquals("testUser", result);

		verify(propertyService).findBySourceAndPropertyName("imps.creditcard.css", "channel.username");

		verify(usernameProperty).getPropertyValue();
	}

	// Null property configuration

	@Test
	void testGetProperty_NullConfiguration() {

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "channel.username")).thenReturn(null);

		assertThrows(NullPointerException.class, () -> service.getProperty("imps.creditcard.css", "channel.username"));
	}

	// Property service failure

	@Test
	void testGetProperty_PropertyServiceException() {

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "channel.username"))
				.thenThrow(new RuntimeException("Database error"));

		assertThrows(RuntimeException.class, () -> service.getProperty("imps.creditcard.css", "channel.username"));
	}

	// ==================== Helpers ====================

	private void stubCssProperties() {

		when(usernameProperty.getPropertyValue()).thenReturn("username");

		when(passwordProperty.getPropertyValue()).thenReturn("password");

		when(channelIdProperty.getPropertyValue()).thenReturn("IMPS");

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "channel.username"))
				.thenReturn(usernameProperty);

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "channel.password"))
				.thenReturn(passwordProperty);

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "channel.id"))
				.thenReturn(channelIdProperty);
	}

	private void verifyPropertyLookups() {

		verify(propertyService).findBySourceAndPropertyName("imps.creditcard.css", "channel.username");

		verify(propertyService).findBySourceAndPropertyName("imps.creditcard.css", "channel.password");

		verify(propertyService).findBySourceAndPropertyName("imps.creditcard.css", "channel.id");
	}

	private void stubVirtualCardProperty(String value) {

		when(virtualCcDisabledProperty.getPropertyValue()).thenReturn(value);

		when(propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled"))
				.thenReturn(virtualCcDisabledProperty);
	}

	private void stubEncryptionProperties(CSSValidationService spyService) {

		doReturn(AES_KEY).when(spyService).getProperty("imps.creditcard.css", "aes.256.key");

		doReturn(ALGORITHM).when(spyService).getProperty("imps.creditcard.css", "encryption.algorithm");

	}

	private CreditAmountValidationResponse createValidResponse() {

		CreditAmountValidationResponse response = new CreditAmountValidationResponse();

		CreditAmountValidationResponse.Response responseObject = new CreditAmountValidationResponse.Response();

		CreditAmountValidationResponse.Header header = new CreditAmountValidationResponse.Header();

		CreditAmountValidationResponse.Body body = new CreditAmountValidationResponse.Body();

		CreditAmountValidationResponse.CreditAmountValidation validation = new CreditAmountValidationResponse.CreditAmountValidation();

		header.setResult("Success");
		header.setRespCode("000");

		validation.setIsAllowed("Yes");

		body.setCreditAmountValidationResponse(validation);

		responseObject.setHeader(header);
		responseObject.setBody(body);

		response.setResponse(responseObject);

		return response;
	}

	private CreditAmountValidationResponse createInvalidResponse() {

		CreditAmountValidationResponse response = createValidResponse();

		response.getResponse().getHeader().setResult("Failed");

		return response;
	}
	@Test
	void testDecryptResponse_ResponseWithQuotes() throws Exception {

	    String decryptedJson = """
	        {
	          "response": {
	            "header": {
	              "result": "Success",
	              "respCode": "000"
	            },
	            "body": {
	              "creditAmountValidationResponse": {
	                "isAllowed": "Yes"
	              }
	            }
	          }
	        }
	        """;

	    try (MockedStatic<AESCryptoUtil> crypto = Mockito.mockStatic(AESCryptoUtil.class)) {

	        // Response received with surrounding quotes
	        crypto.when(() -> AESCryptoUtil.decryptAES(eq("encryptedResponse"), eq(AES_KEY),
	                eq(ALGORITHM)))
	              .thenReturn(decryptedJson);

	        CreditAmountValidationResponse result =
	                service.decryptResponse("\"encryptedResponse\"", AES_KEY, ALGORITHM,trace);

	        assertNotNull(result);
	    }
	}	

	//CSS Virtual	Credit Card validation enabled
	@Test
	void testIsCssVirtualCCEnabled_True() {

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css.enquiry", "virtual.cc.enable"))
				.thenReturn(virtualCcDisabledProperty);

		when(virtualCcDisabledProperty.getPropertyValue()).thenReturn("true");

		assertTrue(service.isCssVirtualCCEnabled());

		verify(propertyService).findBySourceAndPropertyName("imps.creditcard.css.enquiry", "virtual.cc.enable");
	}

	// CSS Virtual Credit Card validation disabled
	@Test
	void testIsCssVirtualCCEnabled_False() {

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css.enquiry", "virtual.cc.enable"))
				.thenReturn(virtualCcDisabledProperty);

		when(virtualCcDisabledProperty.getPropertyValue()).thenReturn("false");

		assertFalse(service.isCssVirtualCCEnabled());
	}
}