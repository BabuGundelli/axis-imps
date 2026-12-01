
package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.SchemeBlockedService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.domain.SchemeBlocked;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class ValidateSchemeCodesServiceTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private SchemeBlockedService schemeBlockedService;

    @Mock
    private AxisOnusGroupService axisOnusGroupService;

    @Mock
    private SchemeCodesService schemeCodeService;

    @Mock
    private IMPSSchemeCodes scheme;

    @Mock
    private SchemeBlocked blockedScheme;

    @Mock
    private IMPSReqTrace trace;

    @InjectMocks
    private ValidateSchemeCodesService validateSchemeCodesService;

    private NameEnqSchema nameEnqSchema;

    @BeforeEach
    void setUp() {
        nameEnqSchema = new NameEnqSchema();

        trace.contextMap = new HashMap<>();
        trace.txnId = "TXN123";
        trace.apiName = "P2A";
    }

    // ---------------------------------------------------------
    // validateP2AAllowSchema()
    // ---------------------------------------------------------

    @Test
    void validateP2AAllowSchema_validScheme_shouldPass() throws Exception {

        nameEnqSchema.beneschemeType = "ABCINR";

        when(schemeCodeService.getBySchemeCode(
                "ABC", "P2A", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(true);

        assertDoesNotThrow(() ->
                validateSchemeCodesService.validateP2AAllowSchema(
                        trace, nameEnqSchema));

        verify(schemeCodeService).getBySchemeCode(
                "ABC", "P2A", "ALLOWED");
    }

    @Test
    void validateP2AAllowSchema_nullSchema_shouldUseDefaultCurrencyAndFail() {

        nameEnqSchema.beneschemeType = null;

        IMPSException exception = assertThrows(
                IMPSException.class,
                () -> validateSchemeCodesService.validateP2AAllowSchema(
                        trace, nameEnqSchema));

        verify(schemeCodeService, never())
                .getBySchemeCode(anyString(), anyString(), anyString());
    }

    @Test
    void validateP2AAllowSchema_emptySchema_shouldFail() {

        nameEnqSchema.beneschemeType = "";

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.validateP2AAllowSchema(
                        trace, nameEnqSchema));

        verify(schemeCodeService, never())
                .getBySchemeCode(anyString(), anyString(), anyString());
    }

    @Test
    void validateP2AAllowSchema_invalidCurrency_shouldThrowIMPSException() {

        nameEnqSchema.beneschemeType = "ABCUSD";

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.validateP2AAllowSchema(
                        trace, nameEnqSchema));

        verify(schemeCodeService, never())
                .getBySchemeCode(anyString(), anyString(), anyString());
    }

    @Test
    void validateP2AAllowSchema_schemeNotFound_shouldThrowIMPSException() {

        nameEnqSchema.beneschemeType = "ABCINR";

        when(schemeCodeService.getBySchemeCode(
                "ABC", "P2A", "ALLOWED"))
                .thenReturn(null);

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.validateP2AAllowSchema(
                        trace, nameEnqSchema));
    }

    @Test
    void validateP2AAllowSchema_processFlagFalse_shouldThrowIMPSException() {

        nameEnqSchema.beneschemeType = "ABCINR";

        when(schemeCodeService.getBySchemeCode(
                "ABC", "P2A", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(false);

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.validateP2AAllowSchema(
                        trace, nameEnqSchema));
    }

    @Test
    void validateP2AAllowSchema_serviceException_shouldThrowSystemMalfunction() {

        nameEnqSchema.beneschemeType = "ABCINR";

        when(schemeCodeService.getBySchemeCode(
                "ABC", "P2A", "ALLOWED"))
                .thenThrow(new RuntimeException("Database error"));

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.validateP2AAllowSchema(
                        trace, nameEnqSchema));
    }

    // ---------------------------------------------------------
    // blockedSchemeCodeValidation()
    // ---------------------------------------------------------

    @Test
    void blockedSchemeCodeValidation_schemeNotBlocked_shouldPass() {

        nameEnqSchema.beneschemeCode = "ABC";

        when(schemeBlockedService.getBySchemeCode("ABC"))
                .thenReturn(null);

        assertDoesNotThrow(() ->
                validateSchemeCodesService.blockedSchemeCodeValidation(
                        trace, nameEnqSchema));
    }

    @Test
    void blockedSchemeCodeValidation_blockedScheme_shouldThrowIMPSException() {

        nameEnqSchema.beneschemeCode = "ABC";

        when(schemeBlockedService.getBySchemeCode("ABC"))
                .thenReturn(blockedScheme);

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.blockedSchemeCodeValidation(
                        trace, nameEnqSchema));

        assertEquals(ResultCode.NRE_ACCOUNT,
                trace.contextMap.get(ReqTraceFields.RC));
    }

    @Test
    void blockedSchemeCodeValidation_serviceException_shouldThrowIMPSException() {

        nameEnqSchema.beneschemeCode = "ABC";

        when(schemeBlockedService.getBySchemeCode("ABC"))
                .thenThrow(new RuntimeException("Database error"));

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.blockedSchemeCodeValidation(
                        trace, nameEnqSchema));
    }

    // ---------------------------------------------------------
    // checkOnusNre()
    // ---------------------------------------------------------

    @Test
    void checkOnusNre_bothSchemesValid_shouldThrowIMPSException() throws Exception {

        nameEnqSchema.remeschemeCode = "REM";
        nameEnqSchema.beneschemeCode = "BEN";

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aonus.nre", "ALLOWED"))
                .thenReturn(scheme);

        when(schemeCodeService.getBySchemeCode(
                "BEN", "p2aonus.nre", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(true);

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.checkOnusNre(
                        trace, nameEnqSchema, "P2AONUS"));
    }

    @Test
    void checkOnusNre_remitterInvalidBeneficiaryValid_shouldThrowIMPSException()
            throws Exception {

        nameEnqSchema.remeschemeCode = "REM";
        nameEnqSchema.beneschemeCode = "BEN";

        IMPSSchemeCodes remitterScheme = mock(IMPSSchemeCodes.class);
        IMPSSchemeCodes beneficiaryScheme = mock(IMPSSchemeCodes.class);

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aonus.nre", "ALLOWED"))
                .thenReturn(remitterScheme);

        when(schemeCodeService.getBySchemeCode(
                "BEN", "p2aonus.nre", "ALLOWED"))
                .thenReturn(beneficiaryScheme);

        when(remitterScheme.isProcessflag()).thenReturn(false);
        when(beneficiaryScheme.isProcessflag()).thenReturn(true);

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.checkOnusNre(
                        trace, nameEnqSchema, "P2AONUS"));
    }

    @Test
    void checkOnusNre_remitterValidBeneficiaryInvalid_shouldPass()
            throws Exception {

        nameEnqSchema.remeschemeCode = "REM";
        nameEnqSchema.beneschemeCode = "BEN";

        IMPSSchemeCodes remitterScheme = mock(IMPSSchemeCodes.class);
        IMPSSchemeCodes beneficiaryScheme = mock(IMPSSchemeCodes.class);

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aonus.nre", "ALLOWED"))
                .thenReturn(remitterScheme);

        when(schemeCodeService.getBySchemeCode(
                "BEN", "p2aonus.nre", "ALLOWED"))
                .thenReturn(beneficiaryScheme);

        when(remitterScheme.isProcessflag()).thenReturn(true);
        when(beneficiaryScheme.isProcessflag()).thenReturn(false);

        assertDoesNotThrow(() ->
                validateSchemeCodesService.checkOnusNre(
                        trace, nameEnqSchema, "P2AONUS"));
    }

    @Test
    void checkOnusNre_bothSchemesInvalid_shouldPass() throws Exception {

        nameEnqSchema.remeschemeCode = "REM";
        nameEnqSchema.beneschemeCode = "BEN";

        IMPSSchemeCodes remitterScheme = mock(IMPSSchemeCodes.class);
        IMPSSchemeCodes beneficiaryScheme = mock(IMPSSchemeCodes.class);

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aonus.nre", "ALLOWED"))
                .thenReturn(remitterScheme);

        when(schemeCodeService.getBySchemeCode(
                "BEN", "p2aonus.nre", "ALLOWED"))
                .thenReturn(beneficiaryScheme);

        when(remitterScheme.isProcessflag()).thenReturn(false);
        when(beneficiaryScheme.isProcessflag()).thenReturn(false);

        assertDoesNotThrow(() ->
                validateSchemeCodesService.checkOnusNre(
                        trace, nameEnqSchema, "P2AONUS"));
    }

    @Test
    void checkOnusNre_nullSchemeCodes_shouldPass() {

        nameEnqSchema.remeschemeCode = null;
        nameEnqSchema.beneschemeCode = null;

        assertDoesNotThrow(() ->
                validateSchemeCodesService.checkOnusNre(
                        trace, nameEnqSchema, "P2AONUS"));

        verify(schemeCodeService, never())
                .getBySchemeCode(anyString(), anyString(), anyString());
    }

    @Test
    void checkOnusNre_p2pOnus_shouldUseP2PSchemeSource() {

        nameEnqSchema.remeschemeCode = "REM";
        nameEnqSchema.beneschemeCode = null;

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2ponus.nre", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(false);

        assertDoesNotThrow(() ->
                validateSchemeCodesService.checkOnusNre(
                        trace, nameEnqSchema, "P2PONUS"));

        verify(schemeCodeService).getBySchemeCode(
                "REM", "p2ponus.nre", "ALLOWED");
    }

    @Test
    void checkOnusNre_serviceException_shouldThrowIMPSException() {

        nameEnqSchema.remeschemeCode = "REM";

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aonus.nre", "ALLOWED"))
                .thenThrow(new RuntimeException("Database error"));

        assertThrows(IMPSException.class,
                () -> validateSchemeCodesService.checkOnusNre(
                        trace, nameEnqSchema, "P2AONUS"));
    }

    // ---------------------------------------------------------
    // checkOffUsNreSchema()
    // ---------------------------------------------------------

    @Test
    void checkOffUsNreSchema_nreScheme_shouldSetPcodeAndSchemeFlag() {

        nameEnqSchema.remeschemeCode = "REM";

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aoffus.nre", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(true);

        validateSchemeCodesService.checkOffUsNreSchema(
                trace, nameEnqSchema, "P2AOFFUS");

        assertEquals("904000", trace.contextMap.get("PCODE"));
        assertEquals(true,
                trace.contextMap.get(ReqTraceFields.SCHEMEISNRE));
    }

    @Test
    void checkOffUsNreSchema_nonNreScheme_shouldSetFalseFlag() {

        nameEnqSchema.remeschemeCode = "REM";

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aoffus.nre", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(false);

        validateSchemeCodesService.checkOffUsNreSchema(
                trace, nameEnqSchema, "P2AOFFUS");

        assertEquals(false,
                trace.contextMap.get(ReqTraceFields.SCHEMEISNRE));

        assertNull(trace.contextMap.get("PCODE"));
    }

    @Test
    void checkOffUsNreSchema_nullScheme_shouldSetFalseFlag() {

        nameEnqSchema.remeschemeCode = "REM";

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aoffus.nre", "ALLOWED"))
                .thenReturn(null);

        validateSchemeCodesService.checkOffUsNreSchema(
                trace, nameEnqSchema, "P2AOFFUS");

        assertEquals(false,
                trace.contextMap.get(ReqTraceFields.SCHEMEISNRE));
    }

    @Test
    void checkOffUsNreSchema_nullSchema_shouldUseMspid() {

        nameEnqSchema.remeschemeCode = null;

        when(schemeCodeService.getBySchemeCode(
                "MSPID", "p2aoffus.nre", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(false);

        validateSchemeCodesService.checkOffUsNreSchema(
                trace, nameEnqSchema, "P2AOFFUS");

        verify(schemeCodeService).getBySchemeCode(
                "MSPID", "p2aoffus.nre", "ALLOWED");
    }

    @Test
    void checkOffUsNreSchema_p2pOffus_shouldUseP2PSchemeSource() {

        nameEnqSchema.remeschemeCode = "REM";

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2poffus.nre", "ALLOWED"))
                .thenReturn(scheme);

        when(scheme.isProcessflag()).thenReturn(true);

        validateSchemeCodesService.checkOffUsNreSchema(
                trace, nameEnqSchema, "P2POFFUS");

        verify(schemeCodeService).getBySchemeCode(
                "REM", "p2poffus.nre", "ALLOWED");
    }

    @Test
    void checkOffUsNreSchema_serviceException_shouldBeSwallowed() {

        nameEnqSchema.remeschemeCode = "REM";

        when(schemeCodeService.getBySchemeCode(
                "REM", "p2aoffus.nre", "ALLOWED"))
                .thenThrow(new RuntimeException("Database error"));

        assertDoesNotThrow(() ->
                validateSchemeCodesService.checkOffUsNreSchema(
                        trace, nameEnqSchema, "P2AOFFUS"));

        verify(schemeCodeService).getBySchemeCode(
                "REM", "p2aoffus.nre", "ALLOWED");
    }
}
