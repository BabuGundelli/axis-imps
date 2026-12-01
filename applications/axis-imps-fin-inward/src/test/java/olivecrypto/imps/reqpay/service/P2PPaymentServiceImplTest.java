
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.net.MalformedURLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.service.FalconinwardpostingService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class P2PPaymentServiceImplTest {

    private P2PPaymentServiceImpl service;

    @Mock
    private ProcessRequestToCbs processRequestToCbs;

    @Mock
    private PrepareAndSendRespPayService prepareAndSendRespPayService;

    @Mock
    private InwardUtil inwardUtil;

    @Mock
    private PropertyService propertyService;

    @Mock
    private AumService aumService;

    @Mock
    private FalconinwardpostingService falconInwardPosting;

    @Mock
    private PropertyConfiguration falconDisableProperty;

    @Mock
    private PropertyConfiguration channelIdProp;

    @Mock
    private PropertyConfiguration actionProp;

    @Mock
    private PropertyConfiguration urlProp;

    @BeforeEach
    void setUp() {
        service = new P2PPaymentServiceImpl(
                processRequestToCbs,
                prepareAndSendRespPayService,
                inwardUtil,
                propertyService,
                aumService,
                falconInwardPosting);
    }

    private ReqPayData buildRequest() {
        return TestDataUtil.buildReqPayData("p2p", "2wed");
    }

    private void mockFalconDisabled(String value) {
        when(propertyService.findBySourceAndPropertyName(
                "imps.inward.falcon", "falcon.disable"))
                .thenReturn(falconDisableProperty);

        when(falconDisableProperty.getPropertyValue()).thenReturn(value);
    }

    private void mockAumProperties() {
        when(propertyService.findBySourceAndPropertyName("this.channelid", "AUM"))
                .thenReturn(channelIdProp);

        when(propertyService.findBySourceAndPropertyName("this.action", "AUM"))
                .thenReturn(actionProp);

        when(propertyService.findBySourceAndPropertyName("this.url", "AUM"))
                .thenReturn(urlProp);

        when(channelIdProp.getPropertyValue()).thenReturn("CH01");
        when(actionProp.getPropertyValue()).thenReturn("ACTION");
        when(urlProp.getPropertyValue()).thenReturn("http://aum");
    }

    private void mockFalconSuccess() {
        mockFalconDisabled("false");
        when(falconInwardPosting.processInwardFalconposting(any()))
                .thenReturn("00");
    }

    // Falcon verification failure

    @Test
    void processP2PPayment_falconFailure() {
        ReqPayData data = buildRequest();

        mockFalconDisabled("false");
        when(falconInwardPosting.processInwardFalconposting(any()))
                .thenReturn("05");

        service.processP2PPayment(data);

        verify(prepareAndSendRespPayService).prepareRespPay(data);
        verifyNoInteractions(aumService, processRequestToCbs);
    }

    // Falcon verification disabled

    @Test
    void falconVerification_whenDisabled_shouldReturnTrue() {
        ReqPayData data = buildRequest();

        mockFalconDisabled("true");

        assertTrue(service.falconVerification(data));

        verifyNoInteractions(falconInwardPosting);
        verifyNoInteractions(prepareAndSendRespPayService);
    }

    // Falcon verification success

    @Test
    void falconVerification_whenSuccessful_shouldReturnTrue() {
        ReqPayData data = buildRequest();

        mockFalconSuccess();

        assertTrue(service.falconVerification(data));

        verify(falconInwardPosting).processInwardFalconposting(data.impsReqTrace);
        verifyNoInteractions(prepareAndSendRespPayService);
    }

    // Falcon verification failure

    @Test
    void falconVerification_whenFailed_shouldReturnFalse() {
        ReqPayData data = buildRequest();

        mockFalconDisabled("false");
        when(falconInwardPosting.processInwardFalconposting(any()))
                .thenReturn("05");

        assertFalse(service.falconVerification(data));

        verify(prepareAndSendRespPayService).prepareRespPay(data);
    }

    // Complete successful P2P payment flow

    @Test
    void processP2PPayment_success() {
        ReqPayData data = buildRequest();
        TranLog tranLog = mock(TranLog.class);

        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        mockFalconSuccess();
        mockAumProperties();

        try {
			when(aumService.getByMobileNoNbinMas(
			        anyString(), anyString(), anyString(),
			        anyString(), anyString(), any(IMPSReqTrace.class)))
			        .thenReturn("1234567890");
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        service.processP2PPayment(data);

        verify(tranLog).setBeneaccountnumber("1234567890");
        verify(processRequestToCbs).processAccEnqRequestToCbs(data, "1234567890");
    }

    // AUM returns null

    @Test
    void processP2PPayment_aumReturnsNull() {
        ReqPayData data = buildRequest();

        mockFalconSuccess();
        mockAumProperties();

        try {
			when(aumService.getByMobileNoNbinMas(
			        anyString(), anyString(), anyString(),
			        anyString(), anyString(), any(IMPSReqTrace.class)))
			        .thenReturn(null);
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        service.processP2PPayment(data);

        verify(prepareAndSendRespPayService).prepareRespPay(data);
        verifyNoInteractions(processRequestToCbs);
    }

    // AUM returns blank account number

    @Test
    void processP2PPayment_aumReturnsBlankAccountNumber() {
        ReqPayData data = buildRequest();

        mockFalconSuccess();
        mockAumProperties();

        try {
			when(aumService.getByMobileNoNbinMas(
			        anyString(), anyString(), anyString(),
			        anyString(), anyString(), any(IMPSReqTrace.class)))
			        .thenReturn(" ");
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        service.processP2PPayment(data);

        verify(prepareAndSendRespPayService).prepareRespPay(data);
        verifyNoInteractions(processRequestToCbs);
    }

    // AUM malformed URL exception

    @Test
    void processP2PPayment_malformedUrl() throws MalformedURLException {
        ReqPayData data = buildRequest();

        mockFalconSuccess();
        mockAumProperties();

        when(aumService.getByMobileNoNbinMas(
                anyString(), anyString(), anyString(),
                anyString(), anyString(), any(IMPSReqTrace.class)))
                .thenThrow(new MalformedURLException("Invalid AUM URL"));

        service.processP2PPayment(data);

        verify(prepareAndSendRespPayService).prepareRespPay(data);
        verifyNoInteractions(processRequestToCbs);
    }

    // Direct AUM success test

    @Test
    void getAcNumberfromAUM_success() throws MalformedURLException {
        ReqPayData data = buildRequest();

        mockAumProperties();

        when(aumService.getByMobileNoNbinMas(
                anyString(), anyString(), anyString(),
                anyString(), anyString(), any(IMPSReqTrace.class)))
                .thenReturn("1234567890");

        String accountNumber = service.getAcNumberfromAUM(
                data.impsReqTrace, "9876543210", "123456");

        assertTrue("1234567890".equals(accountNumber));
    }

    // Direct AUM malformed URL test

    @Test
    void getAcNumberfromAUM_malformedUrl_shouldReturnNull()
            throws MalformedURLException {
        ReqPayData data = buildRequest();

        mockAumProperties();

        when(aumService.getByMobileNoNbinMas(
                anyString(), anyString(), anyString(),
                anyString(), anyString(), any(IMPSReqTrace.class)))
                .thenThrow(new MalformedURLException("Invalid URL"));

        String accountNumber = service.getAcNumberfromAUM(
                data.impsReqTrace, "9876543210", "123456");

        assertNull(accountNumber);
    }

    // General exception handling

    @Test
    void processP2PPayment_whenExceptionOccurs_shouldNotPropagate()
    {
        ReqPayData data = buildRequest();

        mockFalconDisabled("false");

        when(falconInwardPosting.processInwardFalconposting(any()))
                .thenThrow(new RuntimeException("Falcon service unavailable"));

        service.processP2PPayment(data);

        verifyNoInteractions(aumService, processRequestToCbs);
        verifyNoInteractions(prepareAndSendRespPayService);
    }
}
