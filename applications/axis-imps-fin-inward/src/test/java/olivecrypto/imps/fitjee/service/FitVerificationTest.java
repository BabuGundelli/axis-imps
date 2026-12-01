
package olivecrypto.imps.fitjee.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.MimeHeaders;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.MerchantPaymentStatusService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.MerchantPaymentStatus;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class FitVerificationTest {

	@Mock
	private PropertyService propertyService;

	@Mock
	private MerchantPaymentStatusService merchantPaymentStatusService;

	@Mock
	private ImpsProperties impsProperties;

	@InjectMocks
	private FitVerification service;

	private IMPSReqTrace trace;
	private TranLog tranLog;

	@BeforeEach
	void setup() {
		trace = new IMPSReqTrace();
		trace.txnId = "TXN001";
		trace.apiName = "FITJEE";

		tranLog = new TranLog();
		tranLog.setRrn("RRN001");
		tranLog.setBeneaccountnumber("1234567890");
		tranLog.setAmount(1000);
		tranLog.setRemarks("POLICY123");
		tranLog.setRequestid("REQ1");

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		lenient().when(impsProperties.note()).thenReturn("DEFAULT_NOTE");
	}

	private PropertyConfiguration prop(String value) {
		PropertyConfiguration property = new PropertyConfiguration();
		property.setPropertyValue(value);
		return property;
	}

	private void mockFitJeeProperties() {
		when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri")).thenReturn(prop("http://server"));

		when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeurl")).thenReturn(prop("http://url"));

		when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeaction")).thenReturn(prop("ACTION"));
	}

	private SOAPConnectionFactory mockSoapConnectionFactory(SOAPConnection soapConnection) throws Exception {

		SOAPConnectionFactory factory = mock(SOAPConnectionFactory.class);
		when(factory.createConnection()).thenReturn(soapConnection);
		return factory;
	}

	// ================= PROCESS FITJEE REQUEST =================

	@Test
	void processFitVerificationRequest_successResponseY() throws Exception {
		mockFitJeeProperties();

		SOAPMessage soapResponse = createSoapResponse("Y");
		SOAPConnection soapConnection = mock(SOAPConnection.class);

		when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(soapResponse);

		SOAPConnectionFactory factory = mockSoapConnectionFactory(soapConnection);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(factory);

			int result = service.processFitVerificationRequest(trace);

			assertEquals(1, result);

			verify(merchantPaymentStatusService, times(2)).save(any(MerchantPaymentStatus.class));

			verify(soapConnection).close();
		}
	}

	@Test
	void processFitVerificationRequest_responseNotY() throws Exception {
		mockFitJeeProperties();

		SOAPMessage soapResponse = createSoapResponse("N");
		SOAPConnection soapConnection = mock(SOAPConnection.class);

		when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(soapResponse);

		SOAPConnectionFactory factory = mockSoapConnectionFactory(soapConnection);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(factory);

			int result = service.processFitVerificationRequest(trace);

			assertEquals(0, result);
			assertEquals(ResultCode.INVALID_MAS, trace.contextMap.get(ReqTraceFields.RC));

			verify(soapConnection).close();
		}
	}

	@Test
	void processFitVerificationRequest_missingResponseNode() throws Exception {
		mockFitJeeProperties();

		SOAPMessage soapResponse = createSoapResponseWithoutResponseNode();
		SOAPConnection soapConnection = mock(SOAPConnection.class);

		when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(soapResponse);

		SOAPConnectionFactory factory = mockSoapConnectionFactory(soapConnection);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(factory);

			int result = service.processFitVerificationRequest(trace);

			assertEquals(0, result);
			assertEquals(ResultCode.ISSUER_INOPERATIVE, trace.contextMap.get(ReqTraceFields.RC));
		}
	}

	@Test
	void processFitVerificationRequest_missingResultNode() throws Exception {
		mockFitJeeProperties();

		SOAPMessage soapResponse = createSoapResponseWithoutResultNode();
		SOAPConnection soapConnection = mock(SOAPConnection.class);

		when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(soapResponse);

		SOAPConnectionFactory factory = mockSoapConnectionFactory(soapConnection);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(factory);

			int result = service.processFitVerificationRequest(trace);

			assertEquals(0, result);
		}
	}

	@Test
	void processFitVerificationRequest_propertyServiceException() {

		doThrow(new RuntimeException("Property service error")).when(propertyService)
				.findBySourceAndPropertyName("fitjee", "fitserveruri");

		int result = service.processFitVerificationRequest(trace);

		assertEquals(0, result);
		assertEquals(ResultCode.SYSTEM_MALFUNCTION, trace.contextMap.get(ReqTraceFields.RC));

		verify(propertyService).findBySourceAndPropertyName("fitjee", "fitserveruri");
	}

	@Test
	void processFitVerificationRequest_soapConnectionFactoryException() {
		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenThrow(new RuntimeException("SOAP connection error"));

			int result = service.processFitVerificationRequest(trace);

			assertEquals(0, result);
			assertEquals(ResultCode.SYSTEM_MALFUNCTION, trace.contextMap.get(ReqTraceFields.RC));
		}
	}

	@Test
	void processFitVerificationRequest_soapCallException() throws Exception {
		mockFitJeeProperties();

		SOAPConnection soapConnection = mock(SOAPConnection.class);

		when(soapConnection.call(any(SOAPMessage.class), anyString())).thenThrow(new SOAPException("SOAP call failed"));

		SOAPConnectionFactory factory = mockSoapConnectionFactory(soapConnection);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(factory);

			int result = service.processFitVerificationRequest(trace);

			assertEquals(0, result);
			assertEquals(ResultCode.SYSTEM_MALFUNCTION, trace.contextMap.get(ReqTraceFields.RC));

			verify(soapConnection).close();
		}
	}

	@Test
	void processFitVerificationRequest_closeConnectionException() throws Exception {
		mockFitJeeProperties();

		SOAPMessage soapResponse = createSoapResponse("Y");
		SOAPConnection soapConnection = mock(SOAPConnection.class);

		when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(soapResponse);

		doThrow(new SOAPException("Close failed")).when(soapConnection).close();

		SOAPConnectionFactory factory = mockSoapConnectionFactory(soapConnection);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(factory);

			int result = service.processFitVerificationRequest(trace);

			assertEquals(1, result);
			verify(soapConnection).close();
		}
	}

	@Test
	void processFitVerificationRequest_printSoapResponseException() throws Exception {
		mockFitJeeProperties();

		SOAPMessage soapResponse = mock(SOAPMessage.class);

		doThrow(new SOAPException("Unable to print SOAP response")).when(soapResponse).writeTo(any(OutputStream.class));

		SOAPConnection soapConnection = mock(SOAPConnection.class);

		when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(soapResponse);

		SOAPConnectionFactory factory = mockSoapConnectionFactory(soapConnection);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(factory);

			int result = service.processFitVerificationRequest(trace);

			assertEquals(0, result);
			assertEquals(ResultCode.SYSTEM_MALFUNCTION, trace.contextMap.get(ReqTraceFields.RC));

			verify(soapConnection).close();
		}
	}

	// ================= CREATE VALIDATION SOAP REQUEST =================

	@Test
	void createValidationSOAPRequest_success() throws Exception {
		trace.contextMap.put("SERVERURI", "http://server");

		SOAPMessage message = service.createValidationSOAPRequest("ACTION", tranLog, trace);

		assertNotNull(message);
		assertNotNull(message.getSOAPBody());
		assertNotNull(message.getMimeHeaders().getHeader("SOAPAction"));
	}

	@Test
	void createValidationSOAPRequest_nullRemarks_shouldUseDefaultNote() throws Exception {
		trace.contextMap.put("SERVERURI", "http://server");
		tranLog.setRemarks(null);

		SOAPMessage message = service.createValidationSOAPRequest("ACTION", tranLog, trace);

		assertNotNull(message);
		assertEquals("DEFAULT_NOTE", impsProperties.note());
	}

	@Test
	void createValidationSOAPRequest_nullTranLog_shouldReturnNull() throws Exception {
		trace.contextMap.put("SERVERURI", "http://server");

		SOAPMessage message = service.createValidationSOAPRequest("ACTION", null, trace);

		assertNull(message);
	}

	// ================= READ RESPONSE =================

	@Test
	void readResponse_missingResponseNode() throws Exception {
		SOAPMessage soapMessage = createSoapResponseWithoutResponseNode();

		int result = service.readResponse(soapMessage, trace, tranLog, null);

		assertEquals(0, result);
		assertEquals(ResultCode.ISSUER_INOPERATIVE, trace.contextMap.get(ReqTraceFields.RC));
	}

	@Test
	void readResponse_missingResultNode() throws Exception {
		SOAPMessage soapMessage = createSoapResponseWithoutResultNode();

		int result = service.readResponse(soapMessage, trace, tranLog, null);

		assertEquals(0, result);
		verifyNoInteractions(merchantPaymentStatusService);
	}

	@Test
	void readResponse_responseNotY_shouldSetInvalidMas() throws Exception {
		SOAPMessage soapMessage = createSoapResponse("N");
		MerchantPaymentStatus merchantPaymentStatus = new MerchantPaymentStatus();

		int result = service.readResponse(soapMessage, trace, tranLog, merchantPaymentStatus);

		assertEquals(0, result);
		assertEquals(ResultCode.INVALID_MAS, trace.contextMap.get(ReqTraceFields.RC));
		assertEquals("F", merchantPaymentStatus.getStatus());
	}

	@Test
	void readResponse_successWithMerchantPaymentStatus() throws Exception {
		SOAPMessage soapMessage = createSoapResponse("Y");
		MerchantPaymentStatus merchantPaymentStatus = new MerchantPaymentStatus();

		int result = service.readResponse(soapMessage, trace, tranLog, merchantPaymentStatus);

		assertEquals(1, result);

		assertEquals(merchantPaymentStatus, trace.contextMap.get(ReqTraceFields.MERCHANTPAYMENTSTATUS));

		assertNotNull(trace.contextMap.get("BENE_CUSTOMER"));
		assertNotNull(trace.contextMap.get("BENE_CUSTOMER_ACCOUNT_INFO"));

		verify(merchantPaymentStatusService).save(merchantPaymentStatus);
	}

	@Test
	void readResponse_successWithNullMerchantPaymentStatus() throws Exception {
		SOAPMessage soapMessage = createSoapResponse("Y");

		int result = service.readResponse(soapMessage, trace, tranLog, null);

		assertEquals(1, result);

		assertNotNull(trace.contextMap.get("BENE_CUSTOMER"));
		assertNotNull(trace.contextMap.get("BENE_CUSTOMER_ACCOUNT_INFO"));

		verifyNoInteractions(merchantPaymentStatusService);
	}

	// ================= SOAP RESPONSE HELPERS =================

	private SOAPMessage createSoapResponse(String response) throws Exception {
		String xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<soap:Body>"
				+ "<IMPSValidationServiceResponse>" + "<IMPSValidationServiceResult>" + "<Response>" + response
				+ "</Response>" + "</IMPSValidationServiceResult>" + "</IMPSValidationServiceResponse>" + "</soap:Body>"
				+ "</soap:Envelope>";

		return createSoapMessage(xml);
	}

	private SOAPMessage createSoapResponseWithoutResponseNode() throws Exception {
		String xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<soap:Body>"
				+ "<IMPSValidationServiceResponse>" + "<IMPSValidationServiceResult>" + "</IMPSValidationServiceResult>"
				+ "</IMPSValidationServiceResponse>" + "</soap:Body>" + "</soap:Envelope>";

		return createSoapMessage(xml);
	}

	private SOAPMessage createSoapResponseWithoutResultNode() throws Exception {
		String xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<soap:Body>"
				+ "<IMPSValidationServiceResponse>" + "</IMPSValidationServiceResponse>" + "</soap:Body>"
				+ "</soap:Envelope>";

		return createSoapMessage(xml);
	}

	private SOAPMessage createSoapMessage(String xml) throws Exception {
		MessageFactory messageFactory = MessageFactory.newInstance();

		return messageFactory.createMessage(new MimeHeaders(),
				new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
	}
}
