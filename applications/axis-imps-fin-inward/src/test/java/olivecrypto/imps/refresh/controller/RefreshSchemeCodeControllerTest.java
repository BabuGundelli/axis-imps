
package olivecrypto.imps.refresh.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.data.service.SchemeCodesService;

@ExtendWith(MockitoExtension.class)
class RefreshSchemeCodeControllerTest {

    @Mock
    private SchemeCodesService schemeCodesService;

    @InjectMocks
    private RefreshSchemeCodeController refreshSchemeCodeController;

    @Test
    void refreshAllpropertyconfig_Success() {

        String result = refreshSchemeCodeController.refreshAllpropertyconfig();

        assertEquals("SCHEMECODES REFRESHED SUCCESSFULLY :)", result);

        verify(schemeCodesService).refreshAll();
        verifyNoMoreInteractions(schemeCodesService);
    }

    @Test
    void refreshAllpropertyconfig_Exception() {

        doThrow(new RuntimeException("Scheme code refresh failed"))
                .when(schemeCodesService).refreshAll();

        String result = refreshSchemeCodeController.refreshAllpropertyconfig();

        assertEquals("SCHEMECODES REFRESH FAILED", result);

        verify(schemeCodesService).refreshAll();
        verifyNoMoreInteractions(schemeCodesService);
    }
}
