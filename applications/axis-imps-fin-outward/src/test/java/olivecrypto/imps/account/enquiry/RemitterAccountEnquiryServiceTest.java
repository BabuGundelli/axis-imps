package olivecrypto.imps.account.enquiry;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2a.service.P2AOffUsTxnService;
import olivecrypto.imps.service.*;
import olivecrypto.imps.testdata.TestData;

class RemitterAccountEnquiryServiceTest {

    @InjectMocks
    private RemitterAccountEnquiryService service;

    @Mock private P2AOffUsTxnService p2AOffUsTxnService;
    @Mock private AccountBasedSelector accountBasedSelector;
    @Mock private AxisHandler axisHandler;
    @Mock private PropertyService propertyService;
    @Mock private GetServiceCharge getServiceCharge;
    @Mock private AccTypeValidationService accTypeValidationService;
    @Mock private AxisOnusGroupService axisOnusGroupService;
    @Mock
    private MUX mux;
    @Mock
    private ISOMsg isoReq;
    @Mock
    private ISOMsg isoResp;
    P2AOutwardRequest req;

    @BeforeEach
    void setup() {
    	req = TestData.getP2Areq();
        MockitoAnnotations.openMocks(this);
    }

    // ✅ ONUS Flow
    @Test
    void testProcessRemittorAccEnquiryResponse_ONUS() {

        P2AOutwardRequest req = prepareRequest("ONUS");
        NameEnqSchema schema = new NameEnqSchema();

        when(propertyService.findBySourceAndPropertyName(
                "account.type.validations.enable", "outward"))
                .thenReturn(mockProperty("false"));

        String[] nameSchema = {"SB001", "TEST USER NAME LONGER THAN 20", "SAVINGS"};

        service.processRemittorAccEnquiryResponse(req, nameSchema, schema);

    }

    // ✅ OFFUS Flow
    @Test
    void testProcessRemittorAccEnquiryResponse_OFFUS() {

        P2AOutwardRequest req = prepareRequest("OFFUS");
        NameEnqSchema schema = new NameEnqSchema();

        when(propertyService.findBySourceAndPropertyName(
                "account.type.validations.enable", "outward"))
                .thenReturn(mockProperty("false"));

        String[] nameSchema = {"SB001", "TEST USER", "SAVINGS"};

        service.processRemittorAccEnquiryResponse(req, nameSchema, schema);

    }

    @Test
    void testgetCustomerScheme() throws IOException, Exception {
//    	P2AOutwardRequest req, String accountNo, String rrn,
//		NameEnqSchema nameEnqSchema
    	when(axisHandler.getAccEnqReq(any(), any(), any())).thenReturn(isoReq);
//    	getAccEnqReq(accountNo, rrn, req.reqTrace)
        when(isoResp.getString(39)).thenReturn("000");
        when(isoResp.getString(125))
                .thenReturn("12345678901234567890.qwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnm");

        PropertyConfiguration accTypeProp = new PropertyConfiguration();
        accTypeProp.setPropertyValue("true");
        when(propertyService.findBySourceAndPropertyName("account.type.validations.enable", "inward"))
                .thenReturn(accTypeProp);
        when(propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux")).thenReturn(mockProperty("true"));
        when(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout")).thenReturn(mockProperty("10000"));
        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {
            mocked.when(() -> QMUX.getMUX(any())).thenReturn(mux);

            doAnswer(inv -> {
                ISOResponseListener rl = inv.getArgument(2);
                rl.responseReceived(isoResp, null);
                return null;
            }).when(mux).request(any(), anyLong(), any(), any());
            NameEnqSchema ne = new NameEnqSchema();
            service.getByCustNameSchemaByAccountNumber(req,req.remitterAccntNum,"3212rrn",ne);

        }
    }
    
    @Test
    void testgetCustomerScheme1() throws IOException, Exception {
//    	P2AOutwardRequest req, String accountNo, String rrn,
//		NameEnqSchema nameEnqSchema
    	when(axisHandler.getAccEnqReq(any(), any(), any())).thenReturn(isoReq);
//    	getAccEnqReq(accountNo, rrn, req.reqTrace)
        when(isoResp.getString(39)).thenReturn("908");
        when(isoResp.getString(125))
                .thenReturn("12345678901234567890.qwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnm");

        PropertyConfiguration accTypeProp = new PropertyConfiguration();
        accTypeProp.setPropertyValue("true");
        when(propertyService.findBySourceAndPropertyName("account.type.validations.enable", "inward"))
                .thenReturn(accTypeProp);
        when(propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux")).thenReturn(mockProperty("true"));
        when(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout")).thenReturn(mockProperty("10000"));
        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {
            mocked.when(() -> QMUX.getMUX(any())).thenReturn(mux);

            doAnswer(inv -> {
                ISOResponseListener rl = inv.getArgument(2);
                rl.responseReceived(isoResp, null);
                return null;
            }).when(mux).request(any(), anyLong(), any(), any());
            NameEnqSchema ne = new NameEnqSchema();
            service.getByCustNameSchemaByAccountNumber(req,req.remitterAccntNum,"3212rrn",ne);

        }
    }

    
    @Test
    void testgetCustomerSchemeexpired() throws IOException, Exception {
//    	P2AOutwardRequest req, String accountNo, String rrn,
//		NameEnqSchema nameEnqSchema
    	when(axisHandler.getAccEnqReq(any(), any(), any())).thenReturn(isoReq);
//    	getAccEnqReq(accountNo, rrn, req.reqTrace)
        when(isoResp.getString(39)).thenReturn("000");
        when(isoResp.getString(125))
                .thenReturn("12345678901234567890.qwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnmqwertyuiopasdfghjklzxcvbnm");

        PropertyConfiguration accTypeProp = new PropertyConfiguration();
        accTypeProp.setPropertyValue("true");
        when(propertyService.findBySourceAndPropertyName("account.type.validations.enable", "inward"))
                .thenReturn(accTypeProp);
        when(propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux")).thenReturn(mockProperty("true"));
        when(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout")).thenReturn(mockProperty("10000"));
        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {
            mocked.when(() -> QMUX.getMUX(anyString())).thenReturn(mux);

            doAnswer(invocation -> {
                ISOResponseListener rl = invocation.getArgument(2);
                rl.expired(null);
                return null;
            }).when(mux).request(any(), anyLong(), any(), any());
            NameEnqSchema ne = new NameEnqSchema();
            service.getByCustNameSchemaByAccountNumber(req,req.remitterAccntNum,"3212rrn",ne);

        }
    }
    // ------------------ Helper Methods ------------------

    private P2AOutwardRequest prepareRequest(String onusOffus) {

        P2AOutwardRequest req = new P2AOutwardRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("ONUSOFFUS", onusOffus);
        req.reqTrace.contextMap.put("TRANLOG", new TranLog());
        req.reqTrace.txnId = "TXN123";
        req.reqTrace.apiName = "API";

        return req;
    }

    private olivecrypto.imps.domain.PropertyConfiguration mockProperty(String value) {
        olivecrypto.imps.domain.PropertyConfiguration p =
                new olivecrypto.imps.domain.PropertyConfiguration();
        p.setPropertyValue(value);
        return p;
    }
}