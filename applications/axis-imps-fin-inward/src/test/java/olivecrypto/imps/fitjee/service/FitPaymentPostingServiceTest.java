
package olivecrypto.imps.fitjee.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.ByteArrayOutputStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class FitPaymentPostingServiceTest {

	@Mock
	private PropertyService propertyService;

	@InjectMocks
	private FitPaymentPostingService service;

	private IMPSReqTrace trace;
	private TranLog tranLog;

	@BeforeEach
	void setup() {
		trace = new IMPSReqTrace();
		trace.txnId = "TXN123";
		trace.apiName = "FITJEE";

		tranLog = new TranLog();
		tranLog.setRrn("RRN001");
		tranLog.setBeneaccountnumber("1234567890");
		tranLog.setAmount(100);
		tranLog.setRemarks("TEST");

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap.put(ReqTraceFields.RC, "00");
	}

	private PropertyConfiguration mockProp(String value) {
		PropertyConfiguration pc = new PropertyConfiguration();
		pc.setPropertyValue(value);
		return pc;
	}

	private void mockProperties() {
		when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri"))
				.thenReturn(mockProp("http://server"));

		when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeurl")).thenReturn(mockProp("http://url"));

		when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeaction")).thenReturn(mockProp("ACTION"));
	}

	private SOAPMessage createSoapResponse() throws Exception {
		return MessageFactory.newInstance().createMessage();
	}

	// ------------------------------------------------
	// processFitPaymentPosting
	// ------------------------------------------------

	@Test
	void testProcessFitPaymentPosting_tranLogNull() {
		trace.contextMap.remove(ReqTraceFields.TRANLOG);

		assertEquals(-1, service.processFitPaymentPosting(trace));
	}

	@Test
	void testProcessFitPaymentPosting_rcNull() {
		trace.contextMap.remove(ReqTraceFields.RC);

		assertEquals(-1, service.processFitPaymentPosting(trace));
	}

	@Test
	void testProcessFitPaymentPosting_bothNull() {
		trace.contextMap.remove(ReqTraceFields.TRANLOG);
		trace.contextMap.remove(ReqTraceFields.RC);

		assertEquals(-1, service.processFitPaymentPosting(trace));
	}

	@Test
	void testProcessFitPaymentPosting_success() throws Exception {
		mockProperties();

		SOAPConnection mockConnection = mock(SOAPConnection.class);
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		when(mockFactory.createConnection()).thenReturn(mockConnection);
		when(mockConnection.call(any(SOAPMessage.class), anyString())).thenReturn(createSoapResponse());

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			assertEquals(1, service.processFitPaymentPosting(trace));
			verify(mockConnection).call(any(SOAPMessage.class), anyString());
			verify(mockConnection, atLeastOnce()).close();
		}
	}

	@Test
	void testProcessFitPaymentPosting_soapResponseNull() throws Exception {
		mockProperties();

		SOAPConnection mockConnection = mock(SOAPConnection.class);
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		when(mockFactory.createConnection()).thenReturn(mockConnection);
		when(mockConnection.call(any(SOAPMessage.class), anyString())).thenReturn(null);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			assertEquals(-1, service.processFitPaymentPosting(trace));
			verify(mockConnection).close();
		}
	}

	@Test
	void testProcessFitPaymentPosting_connectionFactoryException() {
		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance)
					.thenThrow(new RuntimeException("Connection factory failure"));

			assertEquals(1, service.processFitPaymentPosting(trace));
		}
	}

	@Test
	void testProcessFitPaymentPosting_createConnectionException() throws Exception {
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		when(mockFactory.createConnection()).thenThrow(new SOAPException("Connection creation failure"));

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			assertEquals(1, service.processFitPaymentPosting(trace));
		}
	}

	@Test
	void testProcessFitPaymentPosting_propertyServiceException() {
		when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri"))
				.thenThrow(new RuntimeException("Property service failure"));

		SOAPConnection mockConnection = mock(SOAPConnection.class);
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			try {
				when(mockFactory.createConnection()).thenReturn(mockConnection);
			} catch (SOAPException e) {
				fail("Unexpected exception", e);
			}

			assertEquals(1, service.processFitPaymentPosting(trace));
		}
	}

	@Test
	void testProcessFitPaymentPosting_soapCallException() throws Exception {
		mockProperties();

		SOAPConnection mockConnection = mock(SOAPConnection.class);
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		when(mockFactory.createConnection()).thenReturn(mockConnection);
		when(mockConnection.call(any(SOAPMessage.class), anyString()))
				.thenThrow(new SOAPException("SOAP call failure"));

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			assertEquals(1, service.processFitPaymentPosting(trace));
			verify(mockConnection).close();
		}
	}

	@Test
	void testProcessFitPaymentPosting_closeException() throws Exception {
		mockProperties();

		SOAPConnection mockConnection = mock(SOAPConnection.class);
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		when(mockFactory.createConnection()).thenReturn(mockConnection);
		when(mockConnection.call(any(SOAPMessage.class), anyString())).thenReturn(createSoapResponse());

		doThrow(new SOAPException("Close failure")).when(mockConnection).close();

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			assertEquals(1, service.processFitPaymentPosting(trace));
		}
	}

	@Test
	void testProcessFitPaymentPosting_nullPropertyConfiguration() throws Exception {
		SOAPConnection mockConnection = mock(SOAPConnection.class);
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		when(mockFactory.createConnection()).thenReturn(mockConnection);
		when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri")).thenReturn(null);

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			assertEquals(1, service.processFitPaymentPosting(trace));
		}
	}

	@Test
	void testProcessFitPaymentPosting_nullPropertyValue() throws Exception {
		SOAPConnection mockConnection = mock(SOAPConnection.class);
		SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);

		when(mockFactory.createConnection()).thenReturn(mockConnection);
		when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri")).thenReturn(mockProp(null));

		try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {

			mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

			assertEquals(1, service.processFitPaymentPosting(trace));
		}
	}

	// ------------------------------------------------
	// createConfirmationSOAPRequest
	// ------------------------------------------------

	@Test
	void testCreateConfirmationSOAPRequest_success() throws Exception {
		SOAPMessage message = service.createConfirmationSOAPRequest("ACTION", tranLog, "http://test", trace);

		assertNotNull(message);
		assertNotNull(message.getSOAPBody());
	}

	@Test
	void testCreateConfirmationSOAPRequest_nullSoapAction() throws Exception {
		SOAPMessage message = service.createConfirmationSOAPRequest(null, tranLog, "http://test", trace);

		assertNotNull(message);
	}

	@Test
	void testCreateConfirmationSOAPRequest_nullTranLog() throws Exception {
		SOAPMessage message = service.createConfirmationSOAPRequest("ACTION", null, "http://test", trace);

		assertNull(message);
	}

	@Test
	void testCreateConfirmationSOAPRequest_nullServerURI() throws Exception {
		SOAPMessage message = service.createConfirmationSOAPRequest("ACTION", tranLog, null, trace);

		assertNull(message);
	}

	// ------------------------------------------------
	// readResponse
	// ------------------------------------------------

	@Test
	void testReadResponse_validXml() throws Exception {
		String xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<soap:Body>"
				+ "<IMPSConfirmationServiceResponse xmlns=\"http://test\">" + "<IMPSConfirmationServiceResult>"
				+ "<TxnID>1</TxnID>" + "<TxnNo>2</TxnNo>" + "<AccountNo>123</AccountNo>" + "<Amount>100</Amount>"
				+ "<Remarks>OK</Remarks>" + "<Response>SUCCESS</Response>" + "<ReqDateTime>2026</ReqDateTime>"
				+ "</IMPSConfirmationServiceResult>" + "</IMPSConfirmationServiceResponse>"
				+ "</soap:Body></soap:Envelope>";

		assertDoesNotThrow(() -> service.readResponse(xml));
	}

	@Test
	void testReadResponse_emptyBody() throws Exception {
		String xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">"
				+ "<soap:Body></soap:Body></soap:Envelope>";

		assertDoesNotThrow(() -> service.readResponse(xml));
	}

	@Test
	void testReadResponse_missingResultNode() throws Exception {
		String xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<soap:Body>"
				+ "<IMPSConfirmationServiceResponse xmlns=\"http://test\">" + "</IMPSConfirmationServiceResponse>"
				+ "</soap:Body></soap:Envelope>";

		assertDoesNotThrow(() -> service.readResponse(xml));
	}

	@Test
	void testReadResponse_missingOptionalTags() throws Exception {
		String xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<soap:Body>"
				+ "<IMPSConfirmationServiceResponse xmlns=\"http://test\">"
				+ "<IMPSConfirmationServiceResult></IMPSConfirmationServiceResult>"
				+ "</IMPSConfirmationServiceResponse>" + "</soap:Body></soap:Envelope>";

		assertDoesNotThrow(() -> service.readResponse(xml));
	}

	@Test
	void testReadResponse_invalidXml() {
		assertThrows(Exception.class, () -> service.readResponse("INVALID_XML"));
	}

}
