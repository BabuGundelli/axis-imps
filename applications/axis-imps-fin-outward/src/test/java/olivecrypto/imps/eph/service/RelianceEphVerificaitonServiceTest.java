package olivecrypto.imps.eph.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

import org.javatuples.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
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
    private JWEMainClient jWEMainClient;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private WebClient webClient;

    @Mock
    private ImpsHeadersService impsHeadersService;

    @Mock
    private WebClient.RequestBodyUriSpec requestBodyUriSpec;

    @Mock
    private WebClient.RequestBodySpec requestBodySpec;

    @SuppressWarnings("rawtypes")
    @Mock
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    @InjectMocks
    private RelianceEphVerificaitonService service;

    private IMPSReqTrace reqTrace;
    private TranLog tranLog;

    @BeforeEach
    void setup() {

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
    // Helper
    // ============================================================

    private PropertyConfiguration property(String value) {

        PropertyConfiguration property =
                new PropertyConfiguration();

        property.setPropertyValue(value);

        return property;
    }

    private void mockBasicProperties(boolean encryption) {

        when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenReturn(property(String.valueOf(encryption)));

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

    private String successResponse() {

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
                                <ns4:MSG_REF>ABC123</ns4:MSG_REF>
                            </ns4:MO_STATUS>
                        </ns2:PTSBT0022CrdtAcntDervtnResponse>
                    </soap:Body>
                </soap:Envelope>
                """;
    }

    private String failureResponse() {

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

    private String responseWithoutSuccessFlag() {

        return """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <ns2:PTSBT0022CrdtAcntDervtnResponse
                            xmlns:ns2="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                            xmlns:ns4="urn:http://com.tcs.bancs/MO_STATUS">
                            <ns4:MO_STATUS>
                                <ns4:MSG_REF>ABC</ns4:MSG_REF>
                            </ns4:MO_STATUS>
                        </ns2:PTSBT0022CrdtAcntDervtnResponse>
                    </soap:Body>
                </soap:Envelope>
                """;
    }

    private String responseWithoutOptionalNodes() {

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

    // ============================================================
    // processRelianceEphVerification
    // ============================================================

    @Test
    void process_noEncryption_success() throws Exception {

        mockBasicProperties(false);

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn(successResponse())
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

        String result =
                spy.processRelianceEphVerification(reqTrace);

        assertEquals(
                ResultCode.TXN_SUCESS,
                result
        );
    }

    @Test
    void process_noEncryption_failure() throws Exception {

        mockBasicProperties(false);

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn(failureResponse())
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

         spy.processRelianceEphVerification(reqTrace);
    }

    @Test
    void process_noEncryption_nullSuccessFlag_returnsNull()
            throws Exception {

        mockBasicProperties(false);

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn(responseWithoutSuccessFlag())
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

        String result =
                spy.processRelianceEphVerification(reqTrace);

    }


    @Test
    void process_noEncryption_emptyResponse() throws Exception {

        mockBasicProperties(false);

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn("")
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

        spy.processRelianceEphVerification(reqTrace);

    }


    @Test
    void process_encryption_success() throws Exception {

        mockBasicProperties(true);

        lenient().when(jWEMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        lenient().when(jWEMainClient.decryptSoapResp(anyString()))
                .thenReturn(successResponse());

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn("ENCRYPTED_RESPONSE")
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

        String result =
                spy.processRelianceEphVerification(reqTrace);

        assertEquals(
                ResultCode.TXN_SUCESS,
                result
        );

        assertEquals(
                "123456789",
                reqTrace.contextMap.get("VIRTUAL_ACCNT_NO")
        );

    }



    @Test
    void process_encryption_emptyResponse() throws Exception {

        mockBasicProperties(true);

        lenient().when(jWEMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn("")
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

        spy.processRelianceEphVerification(reqTrace);
    }

    @Test
    void process_encryption_nullSuccessFlag() throws Exception {

        mockBasicProperties(true);

        lenient().when(jWEMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        lenient().when(jWEMainClient.decryptSoapResp(anyString()))
                .thenReturn(responseWithoutSuccessFlag());

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn("ENCRYPTED_RESPONSE")
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

       spy.processRelianceEphVerification(reqTrace
        );
    }

    @Test
    void process_encryption_decryptException() throws Exception {

        mockBasicProperties(true);

        lenient().when(jWEMainClient.encryptSoapRequest(anyString()))
                .thenReturn("ENCRYPTED_REQUEST");

        lenient().when(jWEMainClient.decryptSoapResp(anyString()))
                .thenThrow(
                        new RuntimeException("Decrypt error")
                );

        RelianceEphVerificaitonService spy =
                spy(service);

        doReturn("ENCRYPTED_RESPONSE")
                .when(spy)
                .requestToHost(
                        anyString(),
                        anyString(),
                        any()
                );

        spy.processRelianceEphVerification(reqTrace);
    }

    @Test
    void process_propertyException() {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenThrow(
                        new RuntimeException("DB error")
                );

         service.processRelianceEphVerification(reqTrace);
    }

    @Test
    void process_encryptionPropertyNull() {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenReturn(property(null));


             service.processRelianceEphVerification(reqTrace);
    }

    // ============================================================
    // createSOAPRequest
    // ============================================================

    @Test
    void createSOAPRequest_withRemittor() throws Exception {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        String result =
                service.createSOAPRequest(reqTrace);

        assertNotNull(result);

        assertTrue(
                result.contains("PTSBT0022CrdtAcntDervtn")
        );

        assertTrue(
                result.contains("VRTL_ACNT_NUM")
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
                result.contains("ACNT_REF")
        );

        assertTrue(
                result.contains("AMT")
        );

        assertTrue(
                result.contains("SNDR_ACNT")
        );

        assertTrue(
                result.contains("RAVINDERSINGHPURI")
        );
    }

    @Test
    void createSOAPRequest_withoutRemittor() throws Exception {

        tranLog.setRemittoraccountnumber(null);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        String result =
                service.createSOAPRequest(reqTrace);

        assertNotNull(result);

        assertTrue(
                result.contains("SNDR_ACNT")
        );
    }

    @Test
    void createSOAPRequest_propertyException() {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenThrow(
                        new RuntimeException("Property error")
                );

        assertThrows(
                Exception.class,
                () -> service.createSOAPRequest(reqTrace)
        );
    }

    // ============================================================
    // readResponse
    // ============================================================

    @Test
    void readResponse_success() throws Exception {

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> pair =
                RelianceEphVerificaitonService.readResponse(
                        successResponse()
                );

        assertNotNull(pair);

        assertNotNull(pair.getValue0());
        assertNotNull(pair.getValue1());

        assertEquals(
                "123456789",
                pair.getValue0().getBENACNTREF()
        );

        assertEquals(
                BigInteger.ONE,
                pair.getValue0().getBENACNTREFTYP()
        );

        assertEquals(
                BigInteger.ONE,
                pair.getValue1().getSUCCESSFLAG()
        );

        assertEquals(
                "ABC123",
                pair.getValue1().getMSGREF()
        );
    }

    @Test
    void readResponse_failure() throws Exception {

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> pair =
                RelianceEphVerificaitonService.readResponse(
                        failureResponse()
                );

        assertNotNull(pair);

        assertEquals(
                BigInteger.ZERO,
                pair.getValue1().getSUCCESSFLAG()
        );
    }

    @Test
    void readResponse_withoutStatusAndAccount() throws Exception {

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> pair =
                RelianceEphVerificaitonService.readResponse(
                        responseWithoutOptionalNodes()
                );

        assertNotNull(pair);

        assertNotNull(pair.getValue0());
        assertNotNull(pair.getValue1());

        assertNull(
                pair.getValue0().getBENACNTREF()
        );

        assertNull(
                pair.getValue0().getBENACNTREFTYP()
        );

        assertNull(
                pair.getValue1().getSUCCESSFLAG()
        );

        assertNull(
                pair.getValue1().getMSGREF()
        );
    }

    @Test
    void readResponse_statusWithoutSuccessFlag() throws Exception {

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> pair =
                RelianceEphVerificaitonService.readResponse(
                        responseWithoutSuccessFlag()
                );

        assertNotNull(pair);

        assertNull(
                pair.getValue1().getSUCCESSFLAG()
        );

        assertEquals(
                "ABC",
                pair.getValue1().getMSGREF()
        );
    }

    @Test
    void readResponse_emptyAccountType() throws Exception {

        String xml = """
                <soap:Envelope
                    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <MO_OUT_VRTL_ACNT_DTL
                            xmlns="urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL">
                            <BEN_ACNT_REF>ACCOUNT1</BEN_ACNT_REF>
                            <BEN_ACNT_REF_TYP></BEN_ACNT_REF_TYP>
                        </MO_OUT_VRTL_ACNT_DTL>
                    </soap:Body>
                </soap:Envelope>
                """;

        Pair<MOOUTVRTLACNTDTL, MOSTATUS> pair =
                RelianceEphVerificaitonService.readResponse(xml);

        assertNotNull(pair);

        assertEquals(
                "ACCOUNT1",
                pair.getValue0().getBENACNTREF()
        );

        assertNull(
                pair.getValue0().getBENACNTREFTYP()
        );
    }

    @Test
    void readResponse_invalidXml() {

        assertThrows(
                Exception.class,
                () -> RelianceEphVerificaitonService.readResponse(
                        "<invalid>"
                )
        );
    }

    // ============================================================
    // parseResponse
    // ============================================================

    @Test
    void parseResponse_success() throws Exception {

        var response =
                RelianceEphVerificaitonService.parseResponse(
                        successResponse()
                );

        assertNotNull(response);

        assertNotNull(
                response.getMOSTATUS()
        );

        assertNotNull(
                response.getMOOUTVRTLACNTDTL()
        );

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

    @Test
    void parseResponse_failure() throws Exception {

        var response =
                RelianceEphVerificaitonService.parseResponse(
                        failureResponse()
                );

        assertNotNull(response);

        assertNotNull(
                response.getMOSTATUS()
        );

        assertEquals(
                BigInteger.ZERO,
                response.getMOSTATUS().getSUCCESSFLAG()
        );
    }

    @Test
    void parseResponse_withoutStatusAndAccount() throws Exception {

        var response =
                RelianceEphVerificaitonService.parseResponse(
                        responseWithoutOptionalNodes()
                );

        assertNotNull(response);

        assertNull(
                response.getMOSTATUS()
        );

        assertNull(
                response.getMOOUTVRTLACNTDTL()
        );
    }

    @Test
    void parseResponse_emptySuccessFlag() throws Exception {

        String xml = """
                <PTSBT0022CrdtAcntDervtnResponse
                    xmlns="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                    xmlns:ns4="urn:http://com.tcs.bancs/MO_STATUS">
                    <ns4:MO_STATUS>
                        <ns4:SUCCESS_FLAG></ns4:SUCCESS_FLAG>
                    </ns4:MO_STATUS>
                </PTSBT0022CrdtAcntDervtnResponse>
                """;

        var response =
                RelianceEphVerificaitonService.parseResponse(xml);

        assertNotNull(response);
        assertNotNull(response.getMOSTATUS());

        assertNull(
                response.getMOSTATUS().getSUCCESSFLAG()
        );
    }

    @Test
    void parseResponse_emptyAccountType() throws Exception {

        String xml = """
                <PTSBT0022CrdtAcntDervtnResponse
                    xmlns="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                    xmlns:ns3="urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL">
                    <ns3:MO_OUT_VRTL_ACNT_DTL>
                        <ns3:BEN_ACNT_REF>ACCOUNT1</ns3:BEN_ACNT_REF>
                        <ns3:BEN_ACNT_REF_TYP></ns3:BEN_ACNT_REF_TYP>
                    </ns3:MO_OUT_VRTL_ACNT_DTL>
                </PTSBT0022CrdtAcntDervtnResponse>
                """;

        var response =
                RelianceEphVerificaitonService.parseResponse(xml);

        assertNotNull(response);

        assertNotNull(
                response.getMOOUTVRTLACNTDTL()
        );

        assertEquals(
                "ACCOUNT1",
                response.getMOOUTVRTLACNTDTL().getBENACNTREF()
        );

        assertNull(
                response.getMOOUTVRTLACNTDTL().getBENACNTREFTYP()
        );
    }

    @Test
    void parseResponse_accountWithoutBenRef() throws Exception {

        String xml = """
                <PTSBT0022CrdtAcntDervtnResponse
                    xmlns="http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface"
                    xmlns:ns3="urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL">
                    <ns3:MO_OUT_VRTL_ACNT_DTL>
                        <ns3:BEN_ACNT_REF_TYP>1</ns3:BEN_ACNT_REF_TYP>
                    </ns3:MO_OUT_VRTL_ACNT_DTL>
                </PTSBT0022CrdtAcntDervtnResponse>
                """;

        var response =
                RelianceEphVerificaitonService.parseResponse(xml);

        assertNotNull(response);

        assertNotNull(
                response.getMOOUTVRTLACNTDTL()
        );

        assertNull(
                response.getMOOUTVRTLACNTDTL().getBENACNTREF()
        );

        assertEquals(
                BigInteger.ONE,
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
    void getISOAmount_null() {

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
    void createSoapData_withRemittor() {

        lenient().when(propertyService.findBySourceAndPropertyName(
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
    void createSoapData_withoutRemittor() {

        tranLog.setRemittoraccountnumber(null);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenReturn(property("6"));

        String result =
                service.createSoapData(reqTrace);

        assertNotNull(result);

        assertTrue(
                result.contains("SNDR_ACNT")
        );
    }

    @Test
    void createSoapData_exception() {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "instrumentId"))
                .thenThrow(
                        new RuntimeException("Property error")
                );

        String result =
                service.createSoapData(reqTrace);

        assertNull(result);
    }

    // ============================================================
    // requestToHost - WebClient
    // ============================================================

    @Test
    void requestToHost_webClient_success() throws Exception {

        mockBasicProperties(false);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("false"));

        lenient().when(webClient.post())
                .thenReturn(requestBodyUriSpec);

        lenient().when(requestBodyUriSpec.uri("http://normal-url"))
                .thenReturn(requestBodySpec);

        // IMPORTANT:
        // headers() is fluent and MUST return requestBodySpec.
        lenient().when(requestBodySpec.headers(any()))
                .thenReturn(requestBodySpec);

        lenient().when(requestBodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);

        lenient().when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        lenient().when(responseSpec.bodyToMono(String.class))
                .thenReturn(
                        Mono.just("WEB_RESPONSE")
                );

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertEquals(
                "WEB_RESPONSE",
                result
        );
    }

    @Test
    void requestToHost_webClient_emptyResponse() throws Exception {

        mockBasicProperties(false);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("false"));

        lenient().when(webClient.post())
                .thenReturn(requestBodyUriSpec);

        lenient().when(requestBodyUriSpec.uri(anyString()))
                .thenReturn(requestBodySpec);

        lenient().when(requestBodySpec.headers(any()))
                .thenReturn(requestBodySpec);

        lenient().when(requestBodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);

        lenient().when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        lenient().when(responseSpec.bodyToMono(String.class))
                .thenReturn(Mono.empty());

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertNull(result);
    }

    // ============================================================
    // requestToHost - RestTemplate
    // ============================================================

    @Test
    void requestToHost_restTemplate_success() throws Exception {

        mockBasicProperties(false);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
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

        assertEquals(
                "REST_RESPONSE",
                result
        );
    }

    @Test
    void requestToHost_restTemplate_nullBody() throws Exception {

        mockBasicProperties(false);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                eq("http://normal-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok(null)
                );

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertNull(result);
    }

    // ============================================================
    // Encryption URL
    // ============================================================

    @Test
    void requestToHost_encryptionEnabled_restTemplate()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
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
    // GPS Headers - Primary Key
    // ============================================================

    @Test
    void requestToHost_headers_primaryKey()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders headers =
                new IMPSGPSHeaders();

        headers.setClientId("ESB");
        headers.setClientKey("PRIMARY");
        headers.setClientSecret("PRIMARY");

        headers.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );
        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.PRIMARYKEY))
                .thenReturn(headers);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("HEADER_RESPONSE")
                );

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertEquals(
                "HEADER_RESPONSE",
                result
        );

    }

    // ============================================================
    // GPS Headers - Secondary Key
    // ============================================================

    @Test
    void requestToHost_headers_secondaryKey()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders headers =
                new IMPSGPSHeaders();

        headers.setClientId("ESB");
        headers.setClientKey("SECONDARY");
        headers.setClientSecret("SECONDARY");
        headers.setKeyExpiry(
                new Date(System.currentTimeMillis() - 60_000)
        );
        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB",GPSUtil.PRIMARYKEY))
        .thenReturn(headers);
        
        headers.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB",GPSUtil.SECONDARYKEY))
                .thenReturn(headers);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("SECONDARY_RESPONSE")
                );

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertEquals(
                "SECONDARY_RESPONSE",
                result
        );

    }

    // ============================================================
    // GPS Headers - Null Expiry
    // ============================================================

    @Test
    void requestToHost_headers_nullPrimaryExpiry()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders gpsHeaders =
                new IMPSGPSHeaders();

        gpsHeaders.setClientId("ESB");
        gpsHeaders.setClientKey("PRIMARY");
        gpsHeaders.setClientSecret("SECONDARY");
        gpsHeaders.setKeyExpiry(null);

        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.PRIMARYKEY))
                .thenReturn(gpsHeaders);
        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.SECONDARYKEY))
        .thenReturn(gpsHeaders);

      

        assertEquals(null,service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                ));

    }

    // ============================================================
    // GPS Headers - Not Found
    // ============================================================

    @Test
    void requestToHost_headers_notFound() {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.PRIMARYKEY))
                .thenReturn(null);
        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.SECONDARYKEY))
        .thenReturn(null);

        assertEquals(null, service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                )
        );
    }

    // ============================================================
    // GPS Header Client ID null
    // ============================================================

    @Test
    void requestToHost_headers_nullClientId()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property(null));

        IMPSGPSHeaders gpsHeaders =
                new IMPSGPSHeaders();

        gpsHeaders.setClientKey("PRIMARY");
        gpsHeaders.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        lenient().when(impsHeadersService.findByClientIdAndClientKey("", GPSUtil.PRIMARYKEY))
                .thenReturn(gpsHeaders);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("RESPONSE")
                );

        assertEquals(null,
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                ));

    }

    // ============================================================
    // Encryption + GPS Headers
    // ============================================================

    @Test
    void requestToHost_encryptionAndHeaders()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders gpsHeaders =
                new IMPSGPSHeaders();

        gpsHeaders.setClientId("ESB");
        gpsHeaders.setClientKey("PRIMARY");
        gpsHeaders.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.PRIMARYKEY))
                .thenReturn(gpsHeaders);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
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

        assertEquals(
                "OK",
                result
        );
    }

    // ============================================================
    // Verify buildHeaders
    // ============================================================

    @Test
    void requestToHost_verifyBasicHeaders()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("OK")
                );

        service.requestToHost(
                "<xml/>",
                "MY_SOAP_ACTION",
                reqTrace
        );

        ArgumentCaptor<HttpEntity> captor =
                ArgumentCaptor.forClass(HttpEntity.class);

        verify(restTemplate).exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                captor.capture(),
                eq(String.class)
        );

        HttpHeaders headers =
                captor.getValue().getHeaders();

        assertEquals(
                "text/xml; charset=utf-8",
                headers.getFirst("Content-Type")
        );

        assertEquals(
                "MY_SOAP_ACTION",
                headers.getFirst("SOAPAction")
        );
    }

    @Test
    void requestToHost_verifyEncryptionHeaders()
            throws Exception {

        mockBasicProperties(true);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("true"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders gpsHeaders =
                new IMPSGPSHeaders();

        gpsHeaders.setClientId("ESB");
        gpsHeaders.setClientKey("PRIMARY");
        gpsHeaders.setClientSecret("HEYBRO");
        gpsHeaders.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.PRIMARYKEY))
                .thenReturn(gpsHeaders);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(String.class)))
                .thenReturn(
                        ResponseEntity.ok("OK")
                );

        service.requestToHost(
                "<xml/>",
                "ACTION",
                reqTrace
        );

        ArgumentCaptor<HttpEntity> captor =
                ArgumentCaptor.forClass(HttpEntity.class);

        verify(restTemplate).exchange(
                eq("http://encrypted-url"),
                eq(HttpMethod.POST),
                captor.capture(),
                eq(String.class)
        );

        HttpHeaders headers =
                captor.getValue().getHeaders();

        assertEquals(
                "ESB",
                headers.getFirst("Client-id")
        );

        assertEquals(
                "HEYBRO",
                headers.getFirst("Client-secret")
        );
    }

    // ============================================================
    // Property helper branches
    // ============================================================

    @Test
    void requestToHost_encryptionPropertyUpperCase()
            throws Exception {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenReturn(property("TRUE"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("false"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.response.wait.time"))
                .thenReturn(property("5"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "url"))
                .thenReturn(property("normal"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "url"))
                .thenReturn(property("encrypted"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                eq("encrypted"),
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

        assertEquals(
                "OK",
                result
        );
    }

    @Test
    void requestToHost_headerEnabledUpperCaseFalse()
            throws Exception {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenReturn(property("false"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("TRUE"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.client.id"))
                .thenReturn(property("ESB"));

        IMPSGPSHeaders gpsHeaders =
                new IMPSGPSHeaders();

        gpsHeaders.setClientId("ESB");
        gpsHeaders.setClientKey("PRIMARY");
        gpsHeaders.setKeyExpiry(
                new Date(System.currentTimeMillis() + 60_000)
        );

        lenient().when(impsHeadersService.findByClientIdAndClientKey("ESB", GPSUtil.PRIMARYKEY))
                .thenReturn(gpsHeaders);

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.response.wait.time"))
                .thenReturn(property("5"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "url"))
                .thenReturn(property("normal"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("true"));

        lenient().when(restTemplate.exchange(
                eq("normal"),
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

        assertEquals(
                "OK",
                result
        );
    }

    // ============================================================
    // Timeout branch
    // ============================================================

    @Test
    void requestToHost_webClient_timeoutValue()
            throws Exception {

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "encryption.enable"))
                .thenReturn(property("false"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "gps.api.encryption",
                "headers.enabled"))
                .thenReturn(property("false"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.response.wait.time"))
                .thenReturn(property("10"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "url"))
                .thenReturn(property("http://normal"));

        lenient().when(propertyService.findBySourceAndPropertyName(
                "eph",
                "eph.resttemplate.enabled"))
                .thenReturn(property("false"));

        lenient().when(webClient.post())
                .thenReturn(requestBodyUriSpec);

        lenient().when(requestBodyUriSpec.uri("http://normal"))
                .thenReturn(requestBodySpec);

        lenient().when(requestBodySpec.headers(any()))
                .thenReturn(requestBodySpec);

        lenient().when(requestBodySpec.bodyValue(anyString()))
                .thenReturn(requestHeadersSpec);

        lenient().when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        lenient().when(responseSpec.bodyToMono(String.class))
                .thenReturn(
                        Mono.just("TIMEOUT_TEST_RESPONSE")
                );

        String result =
                service.requestToHost(
                        "<xml/>",
                        "ACTION",
                        reqTrace
                );

        assertEquals(
                "TIMEOUT_TEST_RESPONSE",
                result
        );
    }
}