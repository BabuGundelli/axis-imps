package olivecrypto.imps.eph.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

import org.javatuples.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.reactive.function.client.WebClient;

import http.com_tcs_bancs.mo_out_vrtl_acnt_dtl.MOOUTVRTLACNTDTL;
import http.com_tcs_bancs.mo_status.MOSTATUS;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.IMPSGPSHeadersService;
import olivecrypto.imps.data.service.ImpsHeadersService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.IMPSGPSHeaders;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.GPSUtil;
import olivecrypto.imps.util.JWEMainClient;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class RelianceEphVerificaitonServiceTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private JWEMainClient jweMainClient;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private WebClient webClient;

    @Mock
    private ImpsHeadersService headersService;

    @Mock
    private WebClient.RequestBodyUriSpec requestBodyUriSpec;

    @InjectMocks
    private RelianceEphVerificaitonService service;

    private IMPSReqTrace reqTrace;
    private TranLog tranLog;

    @BeforeEach
    void setUp() {

        reqTrace = new IMPSReqTrace();
        reqTrace.apiName = "EPH";
        reqTrace.txnId = "512712147015";

        tranLog = new TranLog();
        tranLog.setBeneaccountnumber("ICNA6N2979T001");
        tranLog.setBeneifsc("UTIB0CCH274");
        tranLog.setAmount(123321);
        tranLog.setRemittoraccountnumber("910010006791808");
        tranLog.setRemittorname("RAVINDERSINGHPURI");

        reqTrace.contextMap.put(
                ReqTraceFields.TRANLOG,
                tranLog
        );

        ReflectionTestUtils.setField(
                service,
                "relEnqUrl",
                "https://gpsuat.axisb.com"
        );
    }

    // ============================================================
    // Helper methods
    // ============================================================

    private PropertyConfiguration property(String value) {
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue(value);
        return p;
    }

    private void mockCommonProperties(boolean encryptionEnabled) {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenReturn(property(String.valueOf(encryptionEnabled)));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "reliance",
                "action.url"))
                .thenReturn(property("SOAP_ACTION"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "url"))
                .thenReturn(property("http://normal-url"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "url"))
                .thenReturn(property("http://encrypted-url"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.response.wait.time"))
                .thenReturn(property("5"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("false"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("false"));
    }

    private String successSoapResponse() {

        return """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <ns2:PTSBT0022CrdtAcntDervtnResponse
                            xmlns:ns2="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                            xmlns:ns3="urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL"
                            xmlns:ns4="urn:http://com.tcs.bancs/MO_STATUS">
                            <ns3:MO_OUT_VRTL_ACNT_DTL>
                                <ns3:BEN_ACNT_REF>123456789</ns3:BEN_ACNT_REF>
                                <ns3:BEN_ACNT_REF_TYP>1</ns3:BEN_ACNT_REF_TYP>
                            </ns3:MO_OUT_VRTL_ACNT_DTL>
                            <ns4:MO_STATUS>
                                <ns4:SUCCESS_FLAG>1</ns4:SUCCESS_FLAG>
                                <ns4:MSG_REF>ABC</ns4:MSG_REF>
                            </ns4:MO_STATUS>
                        </ns2:PTSBT0022CrdtAcntDervtnResponse>
                    </soap:Body>
                </soap:Envelope>
                """;
    }

    private String failureSoapResponse() {

        return """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <ns2:PTSBT0022CrdtAcntDervtnResponse
                            xmlns:ns2="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                            xmlns:ns4="urn:http://com.tcs.bancs/MO_STATUS">
                            <ns4:MO_STATUS>
                                <ns4:SUCCESS_FLAG>0</ns4:SUCCESS_FLAG>
                            </ns4:MO_STATUS>
                        </ns2:PTSBT0022CrdtAcntDervtnResponse>
                    </soap:Body>
                </soap:Envelope>
                """;
    }

    private String statusWithoutFlagResponse() {

        return """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <ns2:PTSBT0022CrdtAcntDervtnResponse
                            xmlns:ns2="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                            xmlns:ns4="urn:http://com.tcs.bancs/MO_STATUS">
                            <ns4:MO_STATUS>
                            </ns4:MO_STATUS>
                        </ns2:PTSBT0022CrdtAcntDervtnResponse>
                    </soap:Body>
                </soap:Envelope>
                """;
    }

    private String responseWithoutStatus() {

        return """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <ns2:PTSBT0022CrdtAcntDervtnResponse
                            xmlns:ns2="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface">
                        </ns2:PTSBT0022CrdtAcntDervtnResponse>
                    </soap:Body>
                </soap:Envelope>
                """;
    }

    private String responseWithEmptySuccessFlag() {

        return """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <ns2:PTSBT0022CrdtAcntDervtnResponse
                            xmlns:ns2="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                            xmlns:ns4="urn:http://com.tcs.bancs/MO_STATUS">
                            <ns4:MO_STATUS>
                                <ns4:SUCCESS_FLAG></ns4:SUCCESS_FLAG>
                            </ns4:MO_STATUS>
                        </ns2:PTSBT0022CrdtAcntDervtnResponse>
                    </soap:Body>
                </soap:Envelope>
                """;
    }

    // ============================================================
    // processRelianceEphVerification - NO ENCRYPTION
    // ============================================================

    @Test
    void process_noEncryption_success() throws Exception {

        mockCommonProperties(false);

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn(successSoapResponse())
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        String result =
                spy.processRelianceEphVerification(reqTrace);

        assertEquals(ResultCode.TXN_SUCESS, result);
    }

    @Test
    void process_noEncryption_failureCode() throws Exception {

        mockCommonProperties(false);

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn(failureSoapResponse())
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void process_noEncryption_nullSuccessFlag() throws Exception {

        mockCommonProperties(false);

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn(statusWithoutFlagResponse())
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void process_noEncryption_emptyResponse() throws Exception {

        mockCommonProperties(false);

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn("")
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        IMPSException exception = assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );

        assertNotNull(exception);
    }

    @Test
    void process_noEncryption_nullResponse() throws Exception {

        mockCommonProperties(false);

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn(null)
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    // ============================================================
    // processRelianceEphVerification - ENCRYPTION
    // ============================================================

    @Test
    void process_encryption_success() throws Exception {

        mockCommonProperties(true);

        when(jweMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        when(jweMainClient.decryptSoapResp(anyString()))
                .thenReturn(successSoapResponse());

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn("ENCRYPTED_RESPONSE")
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        String result =
                spy.processRelianceEphVerification(reqTrace);

        assertEquals(ResultCode.TXN_SUCESS, result);

        assertEquals(
                "123456789",
                reqTrace.contextMap.get("VIRTUAL_ACCNT_NO")
        );
    }

    @Test
    void process_encryption_failureCode() throws Exception {

        mockCommonProperties(true);

        when(jweMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        when(jweMainClient.decryptSoapResp(anyString()))
                .thenReturn(failureSoapResponse());

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn("ENCRYPTED_RESPONSE")
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void process_encryption_nullResponse() throws Exception {

        mockCommonProperties(true);

        when(jweMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn(null)
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void process_encryption_emptyResponse() throws Exception {

        mockCommonProperties(true);

        when(jweMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn("")
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void process_encryption_statusFlagNull() throws Exception {

        mockCommonProperties(true);

        when(jweMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        when(jweMainClient.decryptSoapResp(anyString()))
                .thenReturn(statusWithoutFlagResponse());

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn("ENCRYPTED_RESPONSE")
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void process_encryption_decryptException() throws Exception {

        mockCommonProperties(true);

        when(jweMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        when(jweMainClient.decryptSoapResp(anyString()))
                .thenThrow(new RuntimeException("decrypt error"));

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doReturn("ENCRYPTED_RESPONSE")
                .when(spy)
                .requestToHost(anyString(), anyString(), any());

        IMPSException exception = assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );

        assertNotNull(exception);
    }

    // ============================================================
    // createSOAPRequest
    // ============================================================

    @Test
    void createSOAPRequest_withRemittorAccount() throws Exception {

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        String xml =
                service.createSOAPRequest(reqTrace);

        assertNotNull(xml);
        assertTrue(xml.contains("PTSBT0022CrdtAcntDervtn"));
        assertTrue(xml.contains("VRTL_ACNT_NUM"));
        assertTrue(xml.contains("BANKREF"));
        assertTrue(xml.contains("INSTRUMENT_ID"));
        assertTrue(xml.contains("ACNT_REF"));
        assertTrue(xml.contains("AMT"));
        assertTrue(xml.contains("EXEC_DATE"));
        assertTrue(xml.contains("SNDR_ACNT"));
        assertTrue(xml.contains("RSRVD_STR1"));
        assertTrue(xml.contains("910010006791808"));
    }

    @Test
    void createSOAPRequest_withoutRemittorAccount() throws Exception {

        tranLog.setRemittoraccountnumber(null);

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        String xml =
                service.createSOAPRequest(reqTrace);

        assertNotNull(xml);
        assertTrue(xml.contains("SNDR_ACNT"));
    }

    // ============================================================
    // readResponse
    // ============================================================

    @Test
    void readResponse_success() throws Exception {

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> result =
                RelianceEphVerificaitonService.readResponse(
                        successSoapResponse()
                );

        assertNotNull(result);
        assertNotNull(result.getValue0());
        assertNotNull(result.getValue1());

        assertEquals(
                "123456789",
                result.getValue0().getBENACNTREF()
        );

        assertEquals(
                BigInteger.ONE,
                result.getValue0().getBENACNTREFTYP()
        );

        assertEquals(
                BigInteger.ONE,
                result.getValue1().getSUCCESSFLAG()
        );

        assertEquals(
                "ABC",
                result.getValue1().getMSGREF()
        );
    }

    @Test
    void readResponse_failure() throws Exception {

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> result =
                RelianceEphVerificaitonService.readResponse(
                        failureSoapResponse()
                );

        assertNotNull(result);
        assertEquals(
                BigInteger.ZERO,
                result.getValue1().getSUCCESSFLAG()
        );
    }

    @Test
    void readResponse_withoutStatusAndAccount() throws Exception {

        String xml = """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                    </soap:Body>
                </soap:Envelope>
                """;

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> result =
                RelianceEphVerificaitonService.readResponse(xml);

        assertNotNull(result);
        assertNotNull(result.getValue0());
        assertNotNull(result.getValue1());

        assertNull(result.getValue1().getSUCCESSFLAG());
        assertNull(result.getValue0().getBENACNTREF());
    }

    @Test
    void readResponse_emptyFlags() throws Exception {

        String xml = """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <MO_STATUS xmlns="urn:test">
                            <SUCCESS_FLAG></SUCCESS_FLAG>
                            <MSG_REF>REF</MSG_REF>
                        </MO_STATUS>
                        <MO_OUT_VRTL_ACNT_DTL xmlns="urn:test">
                            <BEN_ACNT_REF>ABC</BEN_ACNT_REF>
                            <BEN_ACNT_REF_TYP></BEN_ACNT_REF_TYP>
                        </MO_OUT_VRTL_ACNT_DTL>
                    </soap:Body>
                </soap:Envelope>
                """;

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> result =
                RelianceEphVerificaitonService.readResponse(xml);

        assertNotNull(result);
        assertNull(result.getValue1().getSUCCESSFLAG());
        assertEquals("REF", result.getValue1().getMSGREF());
        assertEquals("ABC", result.getValue0().getBENACNTREF());
        assertNull(result.getValue0().getBENACNTREFTYP());
    }

    @Test
    void readResponse_invalidXml() {

        assertThrows(
                Exception.class,
                () -> RelianceEphVerificaitonService.readResponse("<invalid>")
        );
    }

    // ============================================================
    // parseResponse
    // ============================================================

    @Test
    void parseResponse_success() throws Exception {

        PTSBT0022CrdtAcntDervtnResponseAssert:
        {
            var response =
                    RelianceEphVerificaitonService.parseResponse(
                            successSoapResponse()
                    );

            assertNotNull(response);
            assertNotNull(response.getMOSTATUS());
            assertNotNull(response.getMOOUTVRTLACNTDTL());

            assertEquals(
                    BigInteger.ONE,
                    response.getMOSTATUS().getSUCCESSFLAG()
            );

            assertEquals(
                    "123456789",
                    response.getMOOUTVRTLACNTDTL().getBENACNTREF()
            );

            assertEquals(
                    BigInteger.ONE,
                    response.getMOOUTVRTLACNTDTL().getBENACNTREFTYP()
            );
        }
    }

    @Test
    void parseResponse_failure() throws Exception {

        var response =
                RelianceEphVerificaitonService.parseResponse(
                        failureSoapResponse()
                );

        assertNotNull(response);
        assertNotNull(response.getMOSTATUS());

        assertEquals(
                BigInteger.ZERO,
                response.getMOSTATUS().getSUCCESSFLAG()
        );
    }

    @Test
    void parseResponse_withoutOptionalNodes() throws Exception {

        var response =
                RelianceEphVerificaitonService.parseResponse(
                        responseWithoutStatus()
                );

        assertNotNull(response);
        assertNull(response.getMOSTATUS());
        assertNull(response.getMOOUTVRTLACNTDTL());
    }

    @Test
    void parseResponse_emptySuccessFlagAndType() throws Exception {

        var response =
                RelianceEphVerificaitonService.parseResponse(
                        responseWithEmptySuccessFlag()
                );

        assertNotNull(response);
        assertNotNull(response.getMOSTATUS());
        assertNull(response.getMOSTATUS().getSUCCESSFLAG());
    }

    @Test
    void parseResponse_emptyAccountType() throws Exception {

        String xml = """
                <PTSBT0022CrdtAcntDervtnResponse
                    xmlns="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                    xmlns:ns3="urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL">
                    <ns3:MO_OUT_VRTL_ACNT_DTL>
                        <ns3:BEN_ACNT_REF>ABC</ns3:BEN_ACNT_REF>
                        <ns3:BEN_ACNT_REF_TYP></ns3:BEN_ACNT_REF_TYP>
                    </ns3:MO_OUT_VRTL_ACNT_DTL>
                </PTSBT0022CrdtAcntDervtnResponse>
                """;

        var response =
                RelianceEphVerificaitonService.parseResponse(xml);

        assertNotNull(response);
        assertNotNull(response.getMOOUTVRTLACNTDTL());
        assertEquals(
                "ABC",
                response.getMOOUTVRTLACNTDTL().getBENACNTREF()
        );
        assertNull(
                response.getMOOUTVRTLACNTDTL().getBENACNTREFTYP()
        );
    }

    @Test
    void parseResponse_invalidXml() {

        assertThrows(
                Exception.class,
                () -> RelianceEphVerificaitonService.parseResponse(
                        "<invalid>"
                )
        );
    }

    // ============================================================
    // getISOAmount
    // ============================================================

    @Test
    void getISOAmount_positive() {

        BigDecimal result =
                RelianceEphVerificaitonService.getISOAmount(
                        new BigDecimal("10000"),
                        reqTrace
                );

        assertEquals(
                new BigDecimal("100"),
                result
        );
    }

    @Test
    void getISOAmount_negative() {

        BigDecimal result =
                RelianceEphVerificaitonService.getISOAmount(
                        new BigDecimal("-10000"),
                        reqTrace
                );

        assertEquals(
                new BigDecimal("100"),
                result
        );
    }

    @Test
    void getISOAmount_roundingPositive() {

        BigDecimal result =
                RelianceEphVerificaitonService.getISOAmount(
                        new BigDecimal("12345"),
                        reqTrace
                );

        assertEquals(
                new BigDecimal("123"),
                result
        );
    }

    @Test
    void getISOAmount_roundingNegative() {

        BigDecimal result =
                RelianceEphVerificaitonService.getISOAmount(
                        new BigDecimal("-12345"),
                        reqTrace
                );

        assertEquals(
                new BigDecimal("123"),
                result
        );
    }

    @Test
    void getISOAmount_exception() {

        BigDecimal result =
                RelianceEphVerificaitonService.getISOAmount(
                        null,
                        reqTrace
                );

        assertNull(result);
    }

    // ============================================================
    // createSoapData
    // ============================================================

    @Test
    void createSoapData_withRemittorAccount() {

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        String result =
                service.createSoapData(reqTrace);

        assertNotNull(result);
        assertTrue(
                result.contains("PTSBT0022CrdtAcntDervtn")
        );
        assertTrue(
                result.contains("ICNA6N2979T001")
        );
        assertTrue(
                result.contains("UTIB0CCH274")
        );
        assertTrue(
                result.contains("INSTRUMENT_ID")
        );
        assertTrue(
                result.contains("1233.21")
        );
        assertTrue(
                result.contains("910010006791808")
        );
        assertTrue(
                result.contains("RAVINDERSINGHPURI")
        );
    }

    @Test
    void createSoapData_withoutRemittorAccount() {

        tranLog.setRemittoraccountnumber(null);

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        String result =
                service.createSoapData(reqTrace);

        assertNotNull(result);
        assertTrue(result.contains("SNDR_ACNT"));
    }

    @Test
    void createSoapData_exception() {

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenThrow(new RuntimeException("property error"));

        String result =
                service.createSoapData(reqTrace);

        assertNull(result);
    }

    // ============================================================
    // requestToHost - WebClient
    // ============================================================

    @Test
    void requestToHost_webClient_success() throws Exception {

        mockCommonProperties(false);

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("false"));

        when(webClient.post())
                .thenReturn(requestBodyUriSpec);

        WebClient.RequestBodySpec requestBodySpec =
                mock(WebClient.RequestBodySpec.class);

        when(requestBodyUriSpec.uri("http://normal-url"))
                .thenReturn(requestBodySpec);

        // IMPORTANT:
        // WebClient fluent API must return requestBodySpec,
        // not null.
        when(requestBodySpec.headers(any()))
                .thenReturn(requestBodySpec);

        when(requestBodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);

        when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        when(responseSpec.bodyToMono(String.class))
                .thenReturn(Mono.just("WEB_RESPONSE"));

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertEquals("WEB_RESPONSE", result);
    }


    // ============================================================
    // requestToHost - RestTemplate
    // ============================================================

    @Test
    void requestToHost_restTemplate_success() throws Exception {

        mockCommonProperties(false);

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        when(restTemplate.exchange(
                eq("http://normal-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("REST_RESPONSE")
                );

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertEquals("REST_RESPONSE", result);
    }

    // ============================================================
    // requestToHost - Encryption URL
    // ============================================================

    @Test
    void requestToHost_encryptedUrl() throws Exception {

        mockCommonProperties(true);

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("ENCRYPTED_RESPONSE")
                );

        String result =
                service.requestToHost(
                        "encrypted-request",
                        "ACTION",
                        reqTrace
                );

        assertEquals(
                "ENCRYPTED_RESPONSE",
                result
        );
    }

    // ============================================================
    // GPS Headers
    // ============================================================

    @Test
    void requestToHost_headersEnabled_primaryKey() throws Exception {

        mockCommonProperties(true);

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders headers = new IMPSGPSHeaders();
        headers.setClientId("ESB");
        headers.setClientKey(GPSUtil.PRIMARYKEY);
        headers.setClientSecret("PRIMARY_SECRET");
        headers.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));
        when(headersService.findByClientIdAndClientKey(
                "ESB",
                GPSUtil.PRIMARYKEY))
                .thenReturn(headers);

        when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(ResponseEntity.ok("HEADER_RESPONSE"));

        String result = service.requestToHost(
                "<xml/>",
                "ACTION",
                reqTrace
        );

        System.out.println(result);
        assertEquals("HEADER_RESPONSE", result);

        verify(restTemplate).exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                argThat(entity -> {
                    HttpHeaders httpHeaders = entity.getHeaders();

                    return "ESB".equals(httpHeaders.getFirst("Client-id"))
                            && "PRIMARY_SECRET".equals(
                                    httpHeaders.getFirst("Client-secret"))
                            && "ACTION".equals(
                                    httpHeaders.getFirst("SOAPAction"));
                }),
                eq(String.class)
        );
    }
    
    @Test
    void requestToHost_headersEnabled_secondaryKey() throws Exception {

        mockCommonProperties(true);

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));
        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));
        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders primaryHeaders = new IMPSGPSHeaders();
        primaryHeaders.setClientId("ESB");
        primaryHeaders.setClientKey(GPSUtil.PRIMARYKEY);
        primaryHeaders.setClientSecret("PRIMARY_SECRET");
        primaryHeaders.setKeyExpiry(
                new Date(System.currentTimeMillis() - 60_000)
        );

        IMPSGPSHeaders secondaryHeaders = new IMPSGPSHeaders();
        secondaryHeaders.setClientId("ESB");
        secondaryHeaders.setClientKey(GPSUtil.SECONDARYKEY);
        secondaryHeaders.setClientSecret("SECONDARY_SECRET");
        secondaryHeaders.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        when(headersService.findByClientIdAndClientKey(
                "ESB",
                GPSUtil.PRIMARYKEY))
                .thenReturn(primaryHeaders);

        when(headersService.findByClientIdAndClientKey(
                "ESB",
                GPSUtil.SECONDARYKEY))
                .thenReturn(secondaryHeaders);

        when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(ResponseEntity.ok("SECONDARY_RESPONSE"));

        String result = service.requestToHost(
                "<xml/>",
                "ACTION",
                reqTrace
        );

        assertEquals("SECONDARY_RESPONSE", result);

        verify(restTemplate).exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                argThat(entity -> {
                    HttpHeaders httpHeaders = entity.getHeaders();

                    return "ESB".equals(httpHeaders.getFirst("Client-id"))
                            && "SECONDARY_SECRET".equals(
                                    httpHeaders.getFirst("Client-secret"));
                }),
                eq(String.class)
        );
    }
    
    @Test
    void requestToHost_headersNotFound() {

        mockCommonProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));
        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));
        IMPSGPSHeaders headers = new IMPSGPSHeaders();
        headers.setClientId("ESB");
        headers.setClientKey(GPSUtil.PRIMARYKEY);
        headers.setKeyExpiry(
                new Date(System.currentTimeMillis() - 60_000)
        );
        when(headersService.findByClientIdAndClientKey("ESB",GPSUtil.PRIMARYKEY))
                .thenReturn(headers);
        IMPSGPSHeaders secondaryHeaders = new IMPSGPSHeaders();

        secondaryHeaders.setClientId("ESB");
        secondaryHeaders.setClientKey(GPSUtil.SECONDARYKEY);
        secondaryHeaders.setClientSecret("SECONDARY_SECRET");
        secondaryHeaders.setKeyExpiry(
                new Date(System.currentTimeMillis() - 60_000)
        );

        when(headersService.findByClientIdAndClientKey(
                "ESB",
                GPSUtil.SECONDARYKEY))
                .thenReturn(secondaryHeaders);
        String result = service.requestToHost(
                "<xml/>",
                "ACTION",
                reqTrace
        );

        assertNull(result);
    }

    // ============================================================
    // Header creation through requestToHost
    // ============================================================

    @Test
    void requestToHost_encryptionAndHeaders() throws Exception {

        mockCommonProperties(true);

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders headers =
                new IMPSGPSHeaders();

        headers.setClientId("ESB");
        headers.setClientKey("PRIMARY");
        headers.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        when(headersService.findByClientIdAndClientKey("ESB",GPSUtil.PRIMARYKEY))
                .thenReturn(headers);

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("OK")
                );

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertEquals("OK", result);
    }

    // ============================================================
    // process exception branches
    // ============================================================

    @Test
    void process_propertyException() {

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenThrow(
                        new RuntimeException("DB error")
                );

        assertThrows(
                IMPSException.class,
                () -> service.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void process_createSoapException() throws Exception {

        mockCommonProperties(false);

        RelianceEphVerificaitonService spy =
                Mockito.spy(service);

        doThrow(new RuntimeException("SOAP error"))
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

        assertThrows(
                IMPSException.class,
                () -> spy.processRelianceEphVerification(reqTrace)
        );
    }

    // ============================================================
    // XML special cases
    // ============================================================

    @Test
    void parseResponse_accountWithoutType() throws Exception {

        String xml = """
                <PTSBT0022CrdtAcntDervtnResponse
                    xmlns="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                    xmlns:ns3="urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL">
                    <ns3:MO_OUT_VRTL_ACNT_DTL>
                        <ns3:BEN_ACNT_REF>ACCOUNT1</ns3:BEN_ACNT_REF>
                    </ns3:MO_OUT_VRTL_ACNT_DTL>
                </PTSBT0022CrdtAcntDervtnResponse>
                """;

        var response =
                RelianceEphVerificaitonService.parseResponse(xml);

        assertNotNull(response);
        assertNotNull(response.getMOOUTVRTLACNTDTL());

        assertEquals(
                "ACCOUNT1",
                response.getMOOUTVRTLACNTDTL().getBENACNTREF()
        );

        assertNull(
                response.getMOOUTVRTLACNTDTL().getBENACNTREFTYP()
        );
    }

    @Test
    void parseResponse_statusWithoutSuccessFlag() throws Exception {

        String xml = """
                <PTSBT0022CrdtAcntDervtnResponse
                    xmlns="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                    xmlns:ns4="urn:http://com.tcs.bancs/MO_STATUS">
                    <ns4:MO_STATUS>
                    </ns4:MO_STATUS>
                </PTSBT0022CrdtAcntDervtnResponse>
                """;

        var response =
                RelianceEphVerificaitonService.parseResponse(xml);

        assertNotNull(response);
        assertNotNull(response.getMOSTATUS());
        assertNull(response.getMOSTATUS().getSUCCESSFLAG());
    }

    // ============================================================
    // Request body / response exception
    // ============================================================

    @Test
    void requestToHost_restTemplateException() {

        mockCommonProperties(false);

        when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenThrow(
                        new RuntimeException("HTTP error")
                );

        String result = service.requestToHost(
                "<xml/>",
                "ACTION",
                reqTrace
        );

        assertNull(result);
    }
    @Test
    void requestToHost_webClientException() {

        mockCommonProperties(false);

        when(webClient.post())
                .thenReturn(requestBodyUriSpec);

        WebClient.RequestBodySpec bodySpec =
                mock(WebClient.RequestBodySpec.class);

        when(requestBodyUriSpec.uri(anyString()))
                .thenReturn(bodySpec);

        when(bodySpec.headers(any()))
                .thenAnswer(invocation -> null);

        lenient().when(bodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);

        lenient().when(requestHeadersSpec.retrieve())
                .thenThrow(
                        new RuntimeException("WebClient error")
                );

        String result =service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace);
        assertEquals(null, result);
    }

    // ============================================================
    // Null / empty property branches
    // ============================================================

    @SuppressWarnings("rawtypes")
    @Mock
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    @Test
    void process_encryptionPropertyNull() {

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenReturn(property(null));

        assertThrows(
                IMPSException.class,
                () -> service.processRelianceEphVerification(reqTrace)
        );
    }

    @Test
    void requestToHost_headersEnabled_LoadHeadersException() throws Exception {

        mockCommonProperties(true);

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders headers =
                new IMPSGPSHeaders();

        headers.setClientId("ESB");
        headers.setClientKey("PRIMARY");
        headers.setClientSecret("SECONDARY");

        headers.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        lenient().when(headersService.findByClientIdAndClientKey("ESB",GPSUtil.PRIMARYKEY))
                .thenThrow(new RuntimeException("norecordsfound"));


        assertEquals(null,service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                ));

    }

}
