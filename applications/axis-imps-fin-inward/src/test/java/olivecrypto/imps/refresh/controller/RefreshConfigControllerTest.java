
package olivecrypto.imps.refresh.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.cloud.context.scope.refresh.RefreshScope;

import olivecrypto.imps.data.service.ImpsHeadersService;
import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class RefreshConfigControllerTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private RefreshScope refreshScope;

    @Mock
    private ImpsHeadersService headersService;

    @InjectMocks
    private RefreshConfigController refreshConfigController;

    @Test
    void refreshAllpropertyconfig_Success() {

        String result = refreshConfigController.refreshAllpropertyconfig();

        assertEquals("MQ Beans Refreshed Successfully", result);

        verify(propertyService, times(1)).refreshAll();
        verify(refreshScope).refresh("sslChubTemplate");
        verify(refreshScope).refresh("sslGpsTemplate");
        verify(refreshScope).refresh("chubTemplate");
        verifyNoMoreInteractions(propertyService, refreshScope);
    }

    @Test
    void refreshAllpropertyconfig_PropertyServiceException() {

        doThrow(new RuntimeException("Property refresh failed"))
                .when(propertyService).refreshAll();

        String result = refreshConfigController.refreshAllpropertyconfig();

        assertEquals("REFRESHING MQ BEANS FAILED", result);

        verify(propertyService).refreshAll();
        verifyNoMoreInteractions(propertyService, refreshScope);
    }

    @Test
    void refreshAllpropertyconfig_RefreshScopeException() {

        doThrow(new RuntimeException("Refresh scope failed"))
                .when(refreshScope).refresh("sslChubTemplate");

        String result = refreshConfigController.refreshAllpropertyconfig();

        assertEquals("REFRESHING MQ BEANS FAILED", result);

        verify(propertyService).refreshAll();
        verify(refreshScope).refresh("sslChubTemplate");
        verifyNoMoreInteractions(propertyService, refreshScope);
    }

    @Test
    void refreshAllImpsHeaders_Success() {

        String result = refreshConfigController.refreshAllImpsHeaders();

        assertEquals("REFRESHING IMPSHEADERS SUCCESSS", result);

        verify(headersService).refreshAll();
        verifyNoMoreInteractions(headersService);
    }

    @Test
    void refreshAllImpsHeaders_Exception() {

        doThrow(new RuntimeException("Header refresh failed"))
                .when(headersService).refreshAll();

        String result = refreshConfigController.refreshAllImpsHeaders();

        assertEquals("REFRESHING IMPSHEADERS FAILED", result);

        verify(headersService).refreshAll();
        verifyNoMoreInteractions(headersService);
    }
}
