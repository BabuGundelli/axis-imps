
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class ValidateFirSchemeCodesServiceTest {

    @Mock
    private SchemeCodesService schemeCodesService;

    private ValidateFirSchemeCodesService service;

    @BeforeEach
    void setUp() {
        service = new ValidateFirSchemeCodesService(schemeCodesService);
    }

    private ReqPayData createReqPayData(String schemaCode,
            String paymentServiceType, String schema) {

        ReqPayData data = new ReqPayData();
        IMPSReqTrace reqTrace = new IMPSReqTrace();

        reqTrace.apiName = "ReqPay";
        reqTrace.txnId = "123456789012";
        reqTrace.contextMap = new HashMap<>();

        reqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, schemaCode);
        reqTrace.contextMap.put(
                ReqTraceFields.PAYMENTSERVICETYPE, paymentServiceType);
        reqTrace.contextMap.put(ReqTraceFields.SCHEMA, schema);

        data.impsReqTrace = reqTrace;

        return data;
    }

    // validateFIRBlockSchema tests

    @Test
    void validateFIRBlockSchema_NullScheme_ShouldNotThrow() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED"))
                .thenReturn(null);

        assertDoesNotThrow(() -> service.validateFIRBlockSchema(data));

        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED");
        verifyNoMoreInteractions(schemeCodesService);
    }

    @Test
    void validateFIRBlockSchema_ProcessFlagFalse_ShouldNotThrow() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        IMPSSchemeCodes schemeCodes = mock(IMPSSchemeCodes.class);

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED"))
                .thenReturn(schemeCodes);

        when(schemeCodes.isProcessflag()).thenReturn(false);

        assertDoesNotThrow(() -> service.validateFIRBlockSchema(data));

        verify(schemeCodes).isProcessflag();
        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED");
        verifyNoMoreInteractions(schemeCodesService, schemeCodes);
    }

    @Test
    void validateFIRBlockSchema_ProcessFlagTrue_ShouldThrowException() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        IMPSSchemeCodes schemeCodes = mock(IMPSSchemeCodes.class);

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED"))
                .thenReturn(schemeCodes);

        when(schemeCodes.isProcessflag()).thenReturn(true);

        assertThrows(IMPSException.class,
                () -> service.validateFIRBlockSchema(data));

        verify(schemeCodes).isProcessflag();
        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED");
        verifyNoMoreInteractions(schemeCodesService, schemeCodes);
    }

    @Test
    void validateFIRBlockSchema_ServiceException_ShouldThrowImpsException() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED"))
                .thenThrow(new RuntimeException("Database error"));

        assertThrows(IMPSException.class,
                () -> service.validateFIRBlockSchema(data));

        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRBLOCKED");
        verifyNoMoreInteractions(schemeCodesService);
    }

    // validateFIRAllowSchema tests

    @Test
    void validateFIRAllowSchema_ProcessFlagTrue_ShouldNotThrow() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        IMPSSchemeCodes schemeCodes = mock(IMPSSchemeCodes.class);

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRALLOWED"))
                .thenReturn(schemeCodes);

        when(schemeCodes.isProcessflag()).thenReturn(true);

        assertDoesNotThrow(() -> service.validateFIRAllowSchema(data));

        verify(schemeCodes).isProcessflag();
        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRALLOWED");
        verifyNoMoreInteractions(schemeCodesService, schemeCodes);
    }

    @Test
    void validateFIRAllowSchema_NullScheme_ShouldThrowException() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRALLOWED"))
                .thenReturn(null);

        assertThrows(IMPSException.class,
                () -> service.validateFIRAllowSchema(data));

        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRALLOWED");
        verifyNoMoreInteractions(schemeCodesService);
    }

    @Test
    void validateFIRAllowSchema_ProcessFlagFalse_ShouldThrowException() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        IMPSSchemeCodes schemeCodes = mock(IMPSSchemeCodes.class);

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRALLOWED"))
                .thenReturn(schemeCodes);

        when(schemeCodes.isProcessflag()).thenReturn(false);

        assertThrows(IMPSException.class,
                () -> service.validateFIRAllowSchema(data));

        verify(schemeCodes).isProcessflag();
        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRALLOWED");
        verifyNoMoreInteractions(schemeCodesService, schemeCodes);
    }

    @Test
    void validateFIRAllowSchema_InvalidCurrency_ShouldThrowException() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCUSD");

        assertThrows(IMPSException.class,
                () -> service.validateFIRAllowSchema(data));

        verifyNoMoreInteractions(schemeCodesService);
    }

    @Test
    void validateFIRAllowSchema_InvalidSchemaLength_ShouldThrowException() {

        ReqPayData data = createReqPayData("12345", "P2P", "AB");

        assertThrows(IMPSException.class,
                () -> service.validateFIRAllowSchema(data));

        verifyNoMoreInteractions(schemeCodesService);
    }

    @Test
    void validateFIRAllowSchema_ServiceException_ShouldThrowImpsException() {

        ReqPayData data = createReqPayData("12345", "P2P", "ABCINR");

        when(schemeCodesService.getBySchemeCode(
                "12345", "P2P", "FIRALLOWED"))
                .thenThrow(new RuntimeException("Database error"));

        assertThrows(IMPSException.class,
                () -> service.validateFIRAllowSchema(data));

        verify(schemeCodesService).getBySchemeCode(
                "12345", "P2P", "FIRALLOWED");
        verifyNoMoreInteractions(schemeCodesService);
    }
}
