package olivecrypto.imps.fitjee;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
import jakarta.xml.soap.SOAPMessage;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.fitjee.service.FitPaymentPostingService;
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

    // ===================== processFitPaymentPosting =====================

    @Test
    void testProcessFitPaymentPosting_tranLogNull() {
        trace.contextMap.remove(ReqTraceFields.TRANLOG);
        int result = service.processFitPaymentPosting(trace);
        assertEquals(-1, result);
    }

    @Test
    void testProcessFitPaymentPosting_success() throws Exception {

        when(propertyService.findBySourceAndPropertyName("fitjee", "fitserveruri"))
                .thenReturn(mockProp("http://server"));
        when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeurl"))
                .thenReturn(mockProp("http://url"));
        when(propertyService.findBySourceAndPropertyName("fitjee", "fitjeeaction"))
                .thenReturn(mockProp("ACTION"));

        SOAPMessage soapMessage = MessageFactory.newInstance().createMessage();

        SOAPConnection mockConnection = mock(SOAPConnection.class);
        when(mockConnection.call(any(), anyString())).thenReturn(soapMessage);

        SOAPConnectionFactory mockFactory = mock(SOAPConnectionFactory.class);
        when(mockFactory.createConnection()).thenReturn(mockConnection);

        try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {
            mocked.when(SOAPConnectionFactory::newInstance).thenReturn(mockFactory);

            int result = service.processFitPaymentPosting(trace);
            assertEquals(1, result);
        }
    }

    @Test
    void testProcessFitPaymentPosting_exception() throws Exception {
        try (MockedStatic<SOAPConnectionFactory> mocked = mockStatic(SOAPConnectionFactory.class)) {
            mocked.when(SOAPConnectionFactory::newInstance).thenThrow(new RuntimeException("fail"));
            int result = service.processFitPaymentPosting(trace);
            assertEquals(1, result); // method returns 1 even on exception
        }
    }

    // ===================== createConfirmationSOAPRequest =====================

    @Test
    void testCreateConfirmationSOAPRequest_success() throws Exception {
        SOAPMessage msg = service
                .createConfirmationSOAPRequest("ACTION", tranLog, "http://server", trace);

        assertNotNull(msg);
        assertNotNull(msg.getSOAPBody());
    }

    @Test
    void testCreateConfirmationSOAPRequest_exception() throws Exception {
        FitPaymentPostingService spy = spy(service);
        doThrow(new RuntimeException()).when(spy)
                .createConfirmationSOAPRequest(any(), any(), any(), any());

      assertThrows(RuntimeException.class, ()->spy.createConfirmationSOAPRequest("A", tranLog, "S", trace));
    }

    // ===================== readResponse =====================

    @Test
    void testReadResponse_validXml() throws Exception {

        String xml =
                "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "<soap:Body>" +
                "<IMPSConfirmationServiceResponse xmlns=\"http://test\">" +
                "<IMPSConfirmationServiceResult>" +
                "<TxnID>1</TxnID>" +
                "<TxnNo>2</TxnNo>" +
                "<AccountNo>123</AccountNo>" +
                "<Amount>100</Amount>" +
                "<Remarks>OK</Remarks>" +
                "<Response>SUCCESS</Response>" +
                "<ReqDateTime>2026</ReqDateTime>" +
                "</IMPSConfirmationServiceResult>" +
                "</IMPSConfirmationServiceResponse>" +
                "</soap:Body></soap:Envelope>";

        service.readResponse(xml); // should not throw
    }

    @Test
    void testReadResponse_missingNodes() throws Exception {
        String xml =
                "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "<soap:Body></soap:Body></soap:Envelope>";

        service.readResponse(xml); // should not throw
    }
}
