package olivecrypto.imps.fitjee;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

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
import jakarta.xml.soap.SOAPMessage;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.MerchantPaymentStatusService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.fitjee.service.FitVerification;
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
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue(value);
        return p;
    }

    // ========================= processFitVerificationRequest =========================

    @Test
    void testProcessFitVerificationRequest_successResponseY() throws Exception {

        when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri"))
                .thenReturn(prop("http://server"));
        when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeurl"))
                .thenReturn(prop("http://url"));
        when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeaction"))
                .thenReturn(prop("ACTION"));

        SOAPMessage soapMessage = createSoapResponse("Y");

        SOAPConnection mockConn = mock(SOAPConnection.class);
        when(mockConn.call(any(), anyString())).thenReturn(soapMessage);

        SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);
        when(mockFactory.createConnection()).thenReturn(mockConn);

        try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {
            mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

            int result = service.processFitVerificationRequest(trace);
            assertEquals(1, result);
        }
    }

    @Test
    void testProcessFitVerificationRequest_responseNotY() throws Exception {

        when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri"))
                .thenReturn(prop("http://server"));
        when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeurl"))
                .thenReturn(prop("http://url"));
        when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeaction"))
                .thenReturn(prop("ACTION"));

        SOAPMessage soapMessage = createSoapResponse("N");

        SOAPConnection mockConn = mock(SOAPConnection.class);
        when(mockConn.call(any(), anyString())).thenReturn(soapMessage);

        SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);
        when(mockFactory.createConnection()).thenReturn(mockConn);

        try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {
            mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

            int result = service.processFitVerificationRequest(trace);
            assertEquals(0, result);
            assertEquals(ResultCode.INVALID_MAS, trace.contextMap.get(ReqTraceFields.RC));
        }
    }

    @Test
    void testProcessFitVerificationRequest_exception() throws Exception {
        try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {
            mocked.when(SOAPConnectionFactory::newInstance).thenThrow(new RuntimeException("ERR"));

            int result = service.processFitVerificationRequest(trace);
            assertEquals(0, result);
            assertEquals(ResultCode.ISSUER_INOPERATIVE, trace.contextMap.get(ReqTraceFields.RC));
        }
    }

    // ========================= createValidationSOAPRequest =========================

    @Test
    void testCreateValidationSOAPRequest_success() throws Exception {
        trace.contextMap.put("SERVERURI", "http://server");

        SOAPMessage msg = service.createValidationSOAPRequest("ACTION", tranLog, trace);
        assertNotNull(msg);
        assertNotNull(msg.getSOAPBody());
    }

    // ========================= readResponse =========================

    @Test
    void testReadResponse_missingResponseNode() throws Exception {
        SOAPMessage soapMessage = MessageFactory.newInstance().createMessage();
        int result = service.readResponse(soapMessage, trace, tranLog, null);
        assertEquals(0, result);
    }

    // ========================= helper method =========================

    private SOAPMessage createSoapResponse(String resp) throws Exception {
        String xml =
                "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "<soap:Body>" +
                "<IMPSValidationServiceResponse>" +
                "<IMPSValidationServiceResult>" +
                "<Response>" + resp + "</Response>" +
                "</IMPSValidationServiceResult>" +
                "</IMPSValidationServiceResponse>" +
                "</soap:Body></soap:Envelope>";

        MessageFactory mf = MessageFactory.newInstance();
        return mf.createMessage(new MimeHeaders(),
                new java.io.ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
    }
}
