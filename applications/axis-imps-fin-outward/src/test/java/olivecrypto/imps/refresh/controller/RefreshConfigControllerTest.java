package olivecrypto.imps.refresh.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.cloud.context.scope.refresh.RefreshScope;

import olivecrypto.imps.data.service.ImpsHeadersService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;

@ExtendWith(MockitoExtension.class)
class RefreshConfigControllerTest {

    @Mock
    PropertyService propertyService;

    @Mock
    RefreshScope refreshScope;

    RefreshConfigController controller;
    
    @Mock
    SchemeCodesService schemeCodesService;
    
    @Mock
    ImpsHeadersService impsHeadersService;

    @BeforeEach
    void setup() {
        controller = new RefreshConfigController(propertyService, refreshScope, schemeCodesService, impsHeadersService);
    }

    // ---------------------------------------
    // SUCCESS FLOW
    // ---------------------------------------
    @Test
    void testRefreshAllpropertyconfig_Success() {

        String result = controller.refreshAllpropertyconfig();

        assertEquals("MQ Beans Refreshed Successfully", result);

        verify(propertyService).refreshAll();
        verify(refreshScope).refresh("sslChubTemplate");
        verify(refreshScope).refresh("sslGpsTemplate");
        verify(refreshScope).refresh("chubTemplate");
    }

    // ---------------------------------------
    // EXCEPTION FLOW
    // ---------------------------------------
    @Test
    void testRefreshAllpropertyconfig_Exception() {

        doThrow(new RuntimeException("Failure"))
                .when(propertyService).refreshAll();

        String result = controller.refreshAllpropertyconfig();

        assertEquals("REFRESHING MQ BEANS FAILED", result);

        verify(propertyService).refreshAll();
        verifyNoMoreInteractions(refreshScope);
    }
    
    @Test
    void testRefreshAllpropertyconfigscheme_Success() {

        String result = controller.refreshAllschemeCodes();

        verify(schemeCodesService).refreshAll();
    }

    // ---------------------------------------
    // EXCEPTION FLOW
    // ---------------------------------------
    @Test
    void testRefreshAllpropertyconfigscheme_Exception() {

        doThrow(new RuntimeException("Failure"))
                .when(schemeCodesService).refreshAll();

        String result = controller.refreshAllschemeCodes();

        verify(schemeCodesService).refreshAll();
    }
}