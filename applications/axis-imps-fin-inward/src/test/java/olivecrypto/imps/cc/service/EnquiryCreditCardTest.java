
package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.test.util.ReflectionTestUtils;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;

import olivecrypto.imps.cc.virtual.post.vo.CreditCardResponseMain;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CreditCardTranlogService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.util.SSLUtil;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiry;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse2;

@ExtendWith(MockitoExtension.class)
class EnquiryCreditCardTest {

	private static final String CREDIT_CARD_SOURCE = "CREDITCARD";
	private static final String TOKEN_PROPERTY = "TOKEN";
	private static final String VIRTUAL_CARD_DISABLED_PROPERTY = "virtual.cc.disabled";
	private static final String VIRTUAL_CARD_NUMBER = "9112345678901234";
	private static final String REQUEST_URL = "http://dummy";
	private static final String ENCRYPTED_VALUE = "ENCRYPTED";
	private static final String SOAP_ACTION = "SOAP_ACTION";

	@Mock
	private TranLogService tranLogService;

	@Mock
	private PropertyService propertyService;

	@Mock
	private CreditClient creditCardApi;

	@Mock
	private CreditCardTranlogService creditCardTranlogService;

	@Mock
	private ESBPostUtil fastTagJsonPostUtil;

	@Mock
	private Jaxb2Marshaller jaxb2Marshaller;

	private Gson gson;
	private EnquiryCreditCard enquiryService;
	private IMPSReqTrace trace;
	private TranLog tranLog;

	@BeforeEach
	void setup() {
		gson = new Gson();

		enquiryService = new EnquiryCreditCard(tranLogService, propertyService, gson, fastTagJsonPostUtil,
				creditCardTranlogService, creditCardApi);

		ReflectionTestUtils.setField(enquiryService, "jaxb2Mashaller", jaxb2Marshaller);
		ReflectionTestUtils.setField(enquiryService, "ccCardSatuss", "ACTIVE,OPEN");
		ReflectionTestUtils.setField(enquiryService, "publicKey", "dummyKey");
		ReflectionTestUtils.setField(enquiryService, "ccurl", REQUEST_URL);
		ReflectionTestUtils.setField(enquiryService, "printResponse", false);
		ReflectionTestUtils.setField(enquiryService, "requestId", "REQ123");
		ReflectionTestUtils.setField(enquiryService, "version", "1.0");
		ReflectionTestUtils.setField(enquiryService, "channelid", "ESB");

		trace = new IMPSReqTrace();
		trace.apiName = "IMPS";
		trace.txnId = "TXN123";
		trace.contextMap = new HashMap<>();

		tranLog = new TranLog();
		tranLog.setRrn("RRN123");
		tranLog.setAmount(1000);
		tranLog.setBeneaccountnumber(VIRTUAL_CARD_NUMBER);

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, VIRTUAL_CARD_NUMBER);
	}

	@Test
	void processEnquiry_virtualCard_success_shouldReturn00() throws Exception {

		mockTokenProperty();

		when(propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled"))
				.thenReturn(createProperty("false"));

		when(fastTagJsonPostUtil.jsonPost(anyString(), eq(REQUEST_URL))).thenReturn("{\"dummy\":\"response\"}");

		CreditCardResponseMain responseMain = TestCcData.creditCardSuccessResponse(ENCRYPTED_VALUE);

		Gson gsonSpy = spy(gson);
		enquiryService.gson = gsonSpy;

		doReturn(responseMain).when(gsonSpy).fromJson(any(JsonReader.class), eq(CreditCardResponseMain.class));

		try (MockedStatic<CreditCardUtil> creditCardUtil = mockStatic(CreditCardUtil.class);
				MockedStatic<SSLUtil> sslUtil = mockStatic(SSLUtil.class)) {

			creditCardUtil.when(() -> CreditCardUtil.encryptAES128(anyString(), anyString()))
					.thenReturn(ENCRYPTED_VALUE);

			creditCardUtil.when(() -> CreditCardUtil.decryptAES128(anyString(), anyString()))
					.thenReturn(TestCcData.decryptedSuccessJson());

			String result = enquiryService.processEnquiry(trace);

			assertEquals("00", result);

			assertNotNull(trace.contextMap.get(ReqTraceFields.VIRTUALCREDITCARDNUM));

			verify(fastTagJsonPostUtil).jsonPost(anyString(), eq(REQUEST_URL));

			verify(creditCardTranlogService).save(any());
		}
	}

	@Test
	void processEnquiry_virtualCard_disabled_shouldReturnInvalidMAS() {
		mockTokenProperty();

		when(propertyService.findBySourceAndPropertyName("creditcard", VIRTUAL_CARD_DISABLED_PROPERTY))
				.thenReturn(createProperty("true"));

		String result = enquiryService.processEnquiry(trace);

		assertEquals(ResultCode.INVALID_MAS, result);
	}

	@Test
	void processEnquiry_virtualCard_nullResponse_shouldReturnInvalidMAS() {

		mockTokenProperty();

		// Enable virtual-card processing.
		when(propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled"))
				.thenReturn(createProperty("false"));

		when(fastTagJsonPostUtil.jsonPost(anyString(), eq(REQUEST_URL))).thenReturn(null);

		try (MockedStatic<SSLUtil> sslUtil = mockStatic(SSLUtil.class);
				MockedStatic<CreditCardUtil> creditCardUtil = mockStatic(CreditCardUtil.class)) {

			creditCardUtil.when(() -> CreditCardUtil.encryptAES128(anyString(), anyString()))
					.thenReturn(ENCRYPTED_VALUE);

			String result = enquiryService.processEnquiry(trace);

			assertEquals(ResultCode.INVALID_MAS, result);
			assertEquals(ResultCode.INVALID_MAS, tranLog.getResponsecode());
		}

		verify(fastTagJsonPostUtil).jsonPost(anyString(), eq(REQUEST_URL));
	}

	@Test
	void processEnquiry_virtualCard_nullParsedResponse() {

		mockTokenProperty();

		// Enable virtual-card processing.
		when(propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled"))
				.thenReturn(createProperty("false"));

		when(fastTagJsonPostUtil.jsonPost(anyString(), eq(REQUEST_URL))).thenReturn("{}");

		Gson gsonSpy = spy(gson);
		enquiryService.gson = gsonSpy;

		doReturn(null).when(gsonSpy).fromJson(any(JsonReader.class), eq(CreditCardResponseMain.class));

		try (MockedStatic<CreditCardUtil> creditCardUtil = mockStatic(CreditCardUtil.class);
				MockedStatic<SSLUtil> sslUtil = mockStatic(SSLUtil.class)) {

			creditCardUtil.when(() -> CreditCardUtil.encryptAES128(anyString(), anyString()))
					.thenReturn(ENCRYPTED_VALUE);

			String result = enquiryService.processEnquiry(trace);

			assertNull(result);
			assertEquals(ResultCode.INVALID_MAS, tranLog.getResponsecode());

			verify(fastTagJsonPostUtil).jsonPost(anyString(), eq(REQUEST_URL));
		}
	}

	@Test
	void processEnquiry_virtualCard_invalidCardStatus() throws Exception {

		mockTokenProperty();

		// Enable virtual-card processing.
		when(propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled"))
				.thenReturn(createProperty("false"));

		when(fastTagJsonPostUtil.jsonPost(anyString(), eq(REQUEST_URL))).thenReturn("{\"dummy\":\"response\"}");

		CreditCardResponseMain responseMain = TestCcData.creditCardSuccessResponse(ENCRYPTED_VALUE);

		Gson gsonSpy = spy(gson);
		enquiryService.gson = gsonSpy;

		doReturn(responseMain).when(gsonSpy).fromJson(any(JsonReader.class), eq(CreditCardResponseMain.class));

		try (MockedStatic<CreditCardUtil> creditCardUtil = mockStatic(CreditCardUtil.class);
				MockedStatic<SSLUtil> sslUtil = mockStatic(SSLUtil.class)) {

			creditCardUtil.when(() -> CreditCardUtil.encryptAES128(anyString(), anyString()))
					.thenReturn(ENCRYPTED_VALUE);

			creditCardUtil.when(() -> CreditCardUtil.decryptAES128(anyString(), anyString()))
					.thenReturn(TestCcData.decryptfailJson());

			String result = enquiryService.processEnquiry(trace);

			assertEquals(ResultCode.INVALID_MAS, result);
		}

		verify(fastTagJsonPostUtil).jsonPost(anyString(), eq(REQUEST_URL));
	}

	@Test
	void processEnquiry_virtualCard_exception_shouldReturnInvalidMAS() {
		mockTokenProperty();

		// The virtual-card feature must be enabled to reach the ESB call.
		when(propertyService.findBySourceAndPropertyName("creditcard", VIRTUAL_CARD_DISABLED_PROPERTY))
				.thenReturn(createProperty("false"));

		when(fastTagJsonPostUtil.jsonPost(anyString(), eq(REQUEST_URL))).thenThrow(new RuntimeException("ESB timeout"));

		try (MockedStatic<CreditCardUtil> creditCardUtil = mockStatic(CreditCardUtil.class);
				MockedStatic<SSLUtil> sslUtil = mockStatic(SSLUtil.class)) {

			creditCardUtil.when(() -> CreditCardUtil.encryptAES128(anyString(), anyString()))
					.thenReturn(ENCRYPTED_VALUE);

			String result = enquiryService.processEnquiry(trace);

			assertEquals(ResultCode.INVALID_MAS, result);
			verify(fastTagJsonPostUtil).jsonPost(anyString(), eq(REQUEST_URL));
		}
	}

	@Test
	void processEnquiry_nonVirtualCard_nullSoapResponse() throws Exception {
		mockTokenProperty();

		tranLog.setBeneaccountnumber("1234567890123456");
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "1234567890123456");

		when(propertyService.findBySourceAndPropertyName(CREDIT_CARD_SOURCE, "url"))
				.thenReturn(createProperty(REQUEST_URL));

		when(propertyService.findBySourceAndPropertyName(CREDIT_CARD_SOURCE, "soapAction"))
				.thenReturn(createProperty(SOAP_ACTION));

		when(creditCardApi.enquiryCreditCard(any(EntityInquiry.class), eq(REQUEST_URL), eq(SOAP_ACTION)))
				.thenReturn(null);

		String result = enquiryService.processEnquiry(trace);

		assertEquals("MQ", result);
		assertEquals("MQ", tranLog.getResponsecode());
	}

	@Test
	void processEnquiry_nonVirtualCard_soapException() throws Exception {
		mockTokenProperty();

		tranLog.setBeneaccountnumber("1234567890123456");
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "1234567890123456");

		when(propertyService.findBySourceAndPropertyName(CREDIT_CARD_SOURCE, "url"))
				.thenReturn(createProperty(REQUEST_URL));

		when(propertyService.findBySourceAndPropertyName(CREDIT_CARD_SOURCE, "soapAction"))
				.thenReturn(createProperty(SOAP_ACTION));

		when(creditCardApi.enquiryCreditCard(any(EntityInquiry.class), eq(REQUEST_URL), eq(SOAP_ACTION)))
				.thenThrow(new RuntimeException("SOAP service unavailable"));

		String result = enquiryService.processEnquiry(trace);

		assertEquals(ResultCode.INVALID_MAS, result);
	}

	@Test
	void testIsContains() {
		enquiryService.ccCardSatuss = "ACTIVE,OPEN,CLOSED";

		assertTrue(enquiryService.isContains("ACTIVE"));
		assertTrue(enquiryService.isContains("OPEN"));
		assertFalse(enquiryService.isContains("BLOCKED"));
	}

	@Test
	void storeCreditCardTranlog_success() {
		enquiryService.storeCreditCardTranlog("123456789", "9876543210", "1234", "RRN123", 1000, "00", "CC", trace);

		verify(creditCardTranlogService).save(any());
	}

	@Test
	void processEnquiry_nonVirtualCard_soapResponseWithErrorCode() throws Exception {

		mockNonVirtualCardProperties();

		EntityInquiryResponse2 response = mock(EntityInquiryResponse2.class, RETURNS_DEEP_STUBS);

		when(response.getEntityInquiryResult().getResult().getCode()).thenReturn(1);

		when(creditCardApi.enquiryCreditCard(any(EntityInquiry.class), eq(REQUEST_URL), eq(SOAP_ACTION)))
				.thenReturn(response);

		try (MockedStatic<CreditCardUtil> creditCardUtil = mockStatic(CreditCardUtil.class)) {

			creditCardUtil.when(() -> CreditCardUtil.getMaskedAccount(anyString(), anyString()))
					.thenReturn("MASKED_XML");

			String result = enquiryService.processEnquiry(trace);

			assertEquals(ResultCode.INVALID_MAS, result);
			assertEquals(ResultCode.INVALID_MAS, tranLog.getResponsecode());

			assertEquals(tranLog, trace.contextMap.get(ReqTraceFields.TRANLOG));

			verify(creditCardApi).enquiryCreditCard(any(EntityInquiry.class), eq(REQUEST_URL), eq(SOAP_ACTION));
		}
	}

	@Test
	void processEnquiry_nonVirtualCard_soapResponseWithSuccessCode() throws Exception {

		mockNonVirtualCardProperties();

		EntityInquiryResponse2 response = mock(EntityInquiryResponse2.class, RETURNS_DEEP_STUBS);

		when(response.getEntityInquiryResult().getResult().getCode()).thenReturn(0);

		when(creditCardApi.enquiryCreditCard(any(EntityInquiry.class), eq(REQUEST_URL), eq(SOAP_ACTION)))
				.thenReturn(response);

		try (MockedStatic<CreditCardUtil> creditCardUtil = mockStatic(CreditCardUtil.class)) {

			creditCardUtil.when(() -> CreditCardUtil.getMaskedAccount(anyString(), anyString()))
					.thenReturn("MASKED_XML");

			String result = enquiryService.processEnquiry(trace);

			assertEquals(ResultCode.TXN_SUCESS, result);

			assertEquals(tranLog, trace.contextMap.get(ReqTraceFields.TRANLOG));

			verify(creditCardApi).enquiryCreditCard(any(EntityInquiry.class), eq(REQUEST_URL), eq(SOAP_ACTION));
		}
	}

	@Test
	void storeCreditCardTranlog_exceptionHandled() {
		doThrow(new RuntimeException("Database unavailable")).when(creditCardTranlogService).save(any());

		enquiryService.storeCreditCardTranlog("123456789", "9876543210", "1234", "RRN123", 1000, "00", "CC", trace);

		verify(creditCardTranlogService).save(any());
	}

	private void mockTokenProperty() {
		when(propertyService.findBySourceAndPropertyName(CREDIT_CARD_SOURCE, TOKEN_PROPERTY))
				.thenReturn(createProperty("AAFF"));
	}

	private PropertyConfiguration createProperty(String value) {
		PropertyConfiguration property = new PropertyConfiguration();
		property.setPropertyValue(value);
		return property;
	}

	private void mockNonVirtualCardProperties() {

		mockTokenProperty();

		String accountNumber = "1234567890123456";

		tranLog.setBeneaccountnumber(accountNumber);

		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, accountNumber);

		when(propertyService.findBySourceAndPropertyName(CREDIT_CARD_SOURCE, "url"))
				.thenReturn(createProperty(REQUEST_URL));

		when(propertyService.findBySourceAndPropertyName(CREDIT_CARD_SOURCE, "soapAction"))
				.thenReturn(createProperty(SOAP_ACTION));
	}
}
