package olivecrypto.imps.namingenquiry.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.MetaConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.external.service.ServiceProviderService;
import reactor.core.publisher.Mono;

public class NamingEnquiryServiceTest {

    @InjectMocks
    private NamingEnquiryService namingEnquiryService;

    @Mock
    private MessageHandler mux;

    @Mock
    private ServiceProviderService serviceProviderService;

    @Mock
    private MetaConnector metaConnector;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testProcessP2PNameInquiry_success() {
        DeferredResult<String> dr = new DeferredResult<>();
        IMPSReqTrace trace = new IMPSReqTrace();
        trace.txnId = "TXN123";
        trace.apiName = "P2P_NAME_ENQ";

        ServiceProviderDto serviceProvider = new ServiceProviderDto();
        serviceProvider.setCheckSumKey("KEY123");
        serviceProvider.setResponseEnabled("1");

        when(serviceProviderService.getServiceProviderByMspId(anyString()))
                .thenReturn(Mono.just(serviceProvider));


        doAnswer(invocation -> {
            ResponseListener<String> listener = invocation.getArgument(2);
            return null;
        }).when(mux).subscribe(anyString(), anyLong(), any());

        namingEnquiryService.processP2PNameInquiry(
                "MSP01", "REQ123", "REQTYPE", "9999999999", "123456", "AC001",
                "RemitterName", "8888888888", "654321", "1000", "CHANNEL1", "remarks",
                "CHK", "CUST01", "EXT001", "DEBIT001", "PayerName", "CreditMsg", "DEV01",
                "UserData", "Session1", trace, dr
        );

        assertNotNull(dr.getResult());
    }
}
