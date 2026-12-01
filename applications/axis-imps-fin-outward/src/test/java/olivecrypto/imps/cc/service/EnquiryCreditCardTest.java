package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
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
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class EnquiryCreditCardTest {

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

    private Gson gson = new Gson();

    @InjectMocks
    private EnquiryCreditCard enquiryService;

    private IMPSReqTrace trace;
    private TranLog tranLog;

    @BeforeEach
    void setup() {
//        enquiryService = new EnquiryCreditCard(tranLogService, propertyService,
//                fastTagJsonPostUtil, creditCardTranlogService, creditCardApi);

        ReflectionTestUtils.setField(enquiryService, "ccCardSatuss", "ACTIVE,OPEN");
        ReflectionTestUtils.setField(enquiryService, "publicKey", "dummyKey");
        ReflectionTestUtils.setField(enquiryService, "ccurl", "http://dummy");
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
        tranLog.setBeneaccountnumber("9112345678901234"); // 16-digit virtual card

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "9112345678901234");

        PropertyConfiguration token = new PropertyConfiguration();
        token.setPropertyValue("AAFF");
        PropertyConfiguration cc = new PropertyConfiguration();
        cc.setPropertyValue("false");
        lenient().when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN")).thenReturn(token);
        lenient().when(propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled")).thenReturn(cc);
    }

    // -------------------------
    // 16-digit virtual card SUCCESS
    // -------------------------
    @Test
    void processEnquiry_virtualCard_success_shouldReturn00() throws Exception {

        CreditCardResponseMain responseMain =
                TestCcData.creditCardSuccessResponse("ENCRYPTED");

        try (MockedStatic<GsonUtil> gsonStatic = mockStatic(GsonUtil.class);
             MockedStatic<CreditCardUtil> util = mockStatic(CreditCardUtil.class)) {

            Gson gsonMock = mock(Gson.class);
            gsonStatic.when(GsonUtil::getGson).thenReturn(gsonMock);

            when(gsonMock.toJson(any())).thenReturn("{\"req\":\"json\"}");
            when(gsonMock.fromJson(any(JsonReader.class), eq(CreditCardResponseMain.class)))
                    .thenReturn(responseMain);

            util.when(() -> CreditCardUtil.encryptAES128(anyString(), anyString()))
                    .thenReturn("ENCRYPTED");

            util.when(() -> CreditCardUtil.decryptAES128(anyString(), anyString()))
                    .thenReturn(TestCcData.decryptedSuccessJson()); // MUST BE VALID JSON

            when(fastTagJsonPostUtil.jsonPost(anyString(), anyString()))
                    .thenReturn("{\"dummy\":\"response\"}");

            String result = enquiryService.processEnquiry(trace);

            assertEquals("M1", result);
        }
    }
    // -------------------------
    // Virtual card NULL response
    // -------------------------
    @Test
    void processEnquiry_virtualCard_nullResponse_shouldReturnInvalidMAS() throws Exception {
        when(fastTagJsonPostUtil.jsonPost(anyString(), anyString())).thenReturn(null);

        String result = enquiryService.processEnquiry(trace);

        assertEquals(ResultCode.INVALID_MAS, result);
    }

    // -------------------------
    // Non-virtual card SUCCESS
    // -------------------------
    @Test
    void testIsContains() {
        enquiryService.ccCardSatuss = "A,B,C";
        assertTrue(enquiryService.isContains("A"));
        assertFalse(enquiryService.isContains("X"));
    }
    
    @Test
    void processEnquiry_virtualCard_success_shouldReturnM1() throws Exception {
        // mock fastTagJsonPostUtil.jsonPost to return dummy JSON
        when(fastTagJsonPostUtil.jsonPost(anyString(), anyString())).thenReturn("{\"dummy\":\"response\"}");

        CreditCardResponseMain responseMain = TestCcData.creditCardSuccessResponse("ENCRYPTED");

        try (MockedStatic<CreditCardUtil> util = mockStatic(CreditCardUtil.class);
        	     MockedStatic<GsonUtil> gsonStatic = mockStatic(GsonUtil.class)) {

        	    Gson gsonMock = mock(Gson.class);
        	    gsonStatic.when(GsonUtil::getGson).thenReturn(gsonMock);

        	    util.when(() -> CreditCardUtil.encryptAES128(anyString(), anyString()))
        	            .thenReturn("ENCRYPTED");

        	    util.when(() -> CreditCardUtil.decryptAES128(anyString(), anyString()))
        	            .thenReturn(TestCcData.decryptfailJson());

        	    when(gsonMock.fromJson(any(JsonReader.class), eq(CreditCardResponseMain.class)))
        	            .thenReturn(responseMain);

        	    when(gsonMock.toJson(any())).thenReturn("{}");

        	    String result = enquiryService.processEnquiry(trace);

        	    assertEquals("M1", result);
        	}
    }
    @Test
    void testProcessEnquiryvccdisabled() {
    	PropertyConfiguration cc = new PropertyConfiguration();
        cc.setPropertyValue("true");
        lenient().when(propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled")).thenReturn(cc);

//    	when(fastTagJsonPostUtil.jsonPost(anyString(), anyString())).thenReturn(null);

        String result = enquiryService.processEnquiry(trace);

        assertEquals(ResultCode.INVALID_MAS, result);
    }
}
