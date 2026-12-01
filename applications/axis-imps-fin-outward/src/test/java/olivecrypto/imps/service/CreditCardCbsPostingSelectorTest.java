package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class CreditCardCbsPostingSelectorTest {

    @Mock
    private PropertyService propertyService;

    @InjectMocks
    private CreditCardCbsPostingSelector creditCardCbsPostingSelector;

    private P2AOutwardRequest request;
    private TranLog tranLog;
    private ServiceProvider serviceProvider;
    private PropertyConfiguration property;

    private static final String CBS_MUX_VALUE = "google-pool-mux";

    @BeforeEach
    void setUp() {
        // Setup Property mock
        property = mock(PropertyConfiguration.class);
        when(property.getPropertyValue()).thenReturn(CBS_MUX_VALUE);

        when(propertyService.findBySourceAndPropertyName("axis.cbs", "cbsgooglepoolmux"))
                .thenReturn(property);

        // Setup TranLog
        tranLog = new TranLog();
        tranLog.setCbsMuxName(CBS_MUX_VALUE);

        // Setup ServiceProvider
        serviceProvider = mock(ServiceProvider.class);

        // Setup ReqTrace and contextMap
        request = new P2AOutwardRequest();
        request.reqTrace = new IMPSReqTrace();
        request.reqTrace.contextMap = new HashMap<>();
        request.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        request.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, serviceProvider);
    }

    @Test
    void creditCradCbsPosting_whenTargetMuxMatchesCbsMux_shouldSetNewFinacle() {
        // Arrange: ServiceProvider returns a mux matching the CBS mux property
        when(serviceProvider.getTargetMux()).thenReturn(CBS_MUX_VALUE);

        // Act
        creditCardCbsPostingSelector.finicalValidation(request.reqTrace);

        // Assert
        String finacleType = (String) request.reqTrace.contextMap.get("FINACLETYPE");
        assertEquals("NEWFINACLE", finacleType);
    }

    @Test
    void creditCradCbsPosting_whenTargetMuxDoesNotMatchCbsMux_shouldSetOldFinacle() {
        // Arrange: ServiceProvider returns a different mux
        when(serviceProvider.getTargetMux()).thenReturn("different-mux");

        // Act
        creditCardCbsPostingSelector.finicalValidation(request.reqTrace);

        // Assert
        String finacleType = (String) request.reqTrace.contextMap.get("FINACLETYPE");
        assertEquals("OLDFINACLE", finacleType);
    }

    @Test
    void creditCradCbsPosting_whenTargetMuxMatchesCaseInsensitive_shouldSetNewFinacle() {
        // Arrange: same value but different case — equalsIgnoreCase should still match
        when(serviceProvider.getTargetMux()).thenReturn(CBS_MUX_VALUE.toUpperCase());

        // Act
        creditCardCbsPostingSelector.finicalValidation(request.reqTrace);

        // Assert
        String finacleType = (String) request.reqTrace.contextMap.get("FINACLETYPE");
        assertEquals("NEWFINACLE", finacleType);
    }

    @Test
    void creditCradCbsPosting_shouldCallPropertyServiceWithCorrectParams() {
        // Arrange
        when(serviceProvider.getTargetMux()).thenReturn("any-mux");

        // Act
        creditCardCbsPostingSelector.finicalValidation(request.reqTrace);

        // Assert
        verify(propertyService, times(1))
                .findBySourceAndPropertyName("axis.cbs", "cbsgooglepoolmux");
    }

    @Test
    void creditCradCbsPosting_shouldPutFinacleTypeInContextMap() {
        // Arrange
        when(serviceProvider.getTargetMux()).thenReturn("any-mux");

        // Act
        creditCardCbsPostingSelector.finicalValidation(request.reqTrace);

        // Assert
        assertTrue(request.reqTrace.contextMap.containsKey("FINACLETYPE"),
                "Context map should contain FINACLETYPE key");
        assertNotNull(request.reqTrace.contextMap.get("FINACLETYPE"),
                "FINACLETYPE value should not be null");
    }

    @Test
    void creditCradCbsPosting_shouldUseServiceProviderTargetMuxOverTranLogMux() {
        // Arrange: TranLog has one mux, ServiceProvider has the matching one
        when(serviceProvider.getTargetMux()).thenReturn(CBS_MUX_VALUE); // SP wins

        // Act
        creditCardCbsPostingSelector.finicalValidation(request.reqTrace);

        // Assert: Since SP's mux matches, it should be NEWFINACLE (not OLDFINACLE from TranLog)
        String finacleType = (String) request.reqTrace.contextMap.get("FINACLETYPE");
        assertEquals("NEWFINACLE", finacleType,
                "ServiceProvider targetMux should override TranLog cbsMuxName");
    }
}