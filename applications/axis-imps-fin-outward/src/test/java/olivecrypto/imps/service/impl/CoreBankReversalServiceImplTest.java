
package olivecrypto.imps.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.dao.service.CBSTranlogService;
import olivecrypto.imps.dao.service.PropertyConfigurationService;
import olivecrypto.imps.domain.CBSTranlog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.service.CreditAndReversalService;
import olivecrypto.imps.util.ISOHelper;

@ExtendWith(MockitoExtension.class)
class CoreBankReversalServiceImplTest {

    @Mock
    private CreditAndReversalService creditAndReversalService;

    @Mock
    private PropertyConfigurationService propertyService;

    @Mock
    private CBSTranlogService cbsTranlogServiceImpl;

    @Mock
    private TranLog tranLog;

    @Mock
    private CBSTranlog cbsTranlog;

    @InjectMocks
    private CoreBankReversalServiceImpl coreBankReversalService;

    private ISOMsg debitReq;

    @BeforeEach
    void setUp() throws Exception {
        debitReq = createDebitRequest();
    }

    // -------------------------------------------------------
    // Helper methods
    // -------------------------------------------------------

    private ISOMsg createDebitRequest() throws Exception {

        ISOMsg request = new ISOMsg();

        request.setMTI("1200");
        request.set(3, "400000");
        request.set(4, "000000010000");
        request.set(11, "123456");
        request.set(12, "123456");
        request.set(14, "2912");
        request.set(17, "1113");
        request.set(24, "200");
        request.set(32, "12345678901");
        request.set(34, "123456789012345");
        request.set(41, "TERM1234");
        request.set(42, "MERCHANT1234567");
        request.set(43, "MERCHANT NAME");
        request.set(49, "INR");
        request.set(123, "123456789012345");

        return request;
    }

    private void stubTranLogForReversal() {

        when(tranLog.getTxnid()).thenReturn("TXN123");
        lenient().when(tranLog.getRrn()).thenReturn("123456789012");
        lenient().when(tranLog.getAmount()).thenReturn(10000);

        lenient().when(tranLog.getRemittoraccountnumber())
                .thenReturn("1234567890123456");

        lenient().when(tranLog.getCreditaccountnumber())
                .thenReturn("9876543210987654");
    }

    private String createPackedCbsData() throws Exception {
        return ISOHelper.toPackedString(debitReq);
    }

    private void mockCbsTranlog(String packedData) {

        when(cbsTranlogServiceImpl.findByTxnid("TXN123"))
                .thenReturn(cbsTranlog);

        when(cbsTranlog.getCbsdata()).thenReturn(packedData);
    }

    // -------------------------------------------------------
    // reverseTransaction()
    // -------------------------------------------------------

    @Test
    void reverseTransaction_validRequest_shouldPrepareReversalMessage()
            throws Exception {

        stubTranLogForReversal();

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        assertNotNull(reversalMsg);

        assertEquals("1420", reversalMsg.getMTI());
        assertEquals("10000", reversalMsg.getString(4));
        assertEquals("400000", reversalMsg.getString(3));
        assertEquals("123456", reversalMsg.getString(11));
        assertEquals("123456", reversalMsg.getString(12));
        assertEquals("2912", reversalMsg.getString(14));
        assertEquals("1113", reversalMsg.getString(17));
        assertEquals("400", reversalMsg.getString(24));
        assertEquals("12345678901", reversalMsg.getString(32));
        assertEquals("123456789012345", reversalMsg.getString(34));
        assertEquals("   ", reversalMsg.getString(39));
        assertEquals("TERM1234", reversalMsg.getString(41));
        assertEquals("MERCHANT1234567", reversalMsg.getString(42));
        assertEquals("MERCHANT NAME", reversalMsg.getString(43));
        assertEquals("INR", reversalMsg.getString(49));
        assertEquals("123456789012345", reversalMsg.getString(123));

        assertNotNull(reversalMsg.getString(30));
        assertNotNull(reversalMsg.getString(56));
        assertNotNull(reversalMsg.getString(102));
        assertNotNull(reversalMsg.getString(103));
        assertNotNull(reversalMsg.getString(125));
    }

    @Test
    void reverseTransaction_field11Null_shouldUseRrn()
            throws Exception {

        stubTranLogForReversal();

        debitReq.unset(11);

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        assertEquals("123456789012", reversalMsg.getString(11));
    }

    @Test
    void reverseTransaction_field46Present_shouldReplaceDWithC()
            throws Exception {

        stubTranLogForReversal();

        debitReq.set(46, "DEBIT ACCOUNT");

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        assertEquals("CEBIT ACCOUNT", reversalMsg.getString(46));
    }

    @Test
    void reverseTransaction_field46Absent_shouldNotSetField46()
            throws Exception {

        stubTranLogForReversal();

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        assertFalse(reversalMsg.hasField(46));
    }

    @Test
    void reverseTransaction_field126And127Present_shouldCopyFields()
            throws Exception {

        stubTranLogForReversal();

        debitReq.set(126, "ADDITIONAL DATA 126");
        debitReq.set(127, "ADDITIONAL DATA 127");

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        assertEquals("ADDITIONAL DATA 126", reversalMsg.getString(126));
        assertEquals("ADDITIONAL DATA 127", reversalMsg.getString(127));
    }

    @Test
    void reverseTransaction_optionalFieldsAbsent_shouldNotSetFields()
            throws Exception {

        stubTranLogForReversal();

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        assertFalse(reversalMsg.hasField(126));
        assertFalse(reversalMsg.hasField(127));
    }

    @Test
    void reverseTransaction_shortNarration_shouldPadTo49Characters()
            throws Exception {

        stubTranLogForReversal();

        when(tranLog.getAuxremarks())
                .thenReturn("SHORT DEBIT~unused~SHORT REMARK");

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        String[] narration = reversalMsg.getString(125).split("~", -1);

        assertEquals(3, narration.length);
        assertEquals(49, narration[0].length());
        assertTrue(narration[0].startsWith("SHORT DEBIT"));
        assertEquals("SHORT REMARK", narration[2]);
    }

    @Test
    void reverseTransaction_longNarration_shouldTruncateTo49Characters()
            throws Exception {

        stubTranLogForReversal();

        String longNarration =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        when(tranLog.getAuxremarks())
                .thenReturn(longNarration + "~unused~REMARK");

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        String[] narration = reversalMsg.getString(125).split("~", -1);

        assertEquals(49, narration[0].length());
        assertEquals(longNarration.substring(0, 49), narration[0]);
        assertEquals("REMARK", narration[2]);
    }

    @Test
    void reverseTransaction_nullAuxRemarks_shouldHandleEmptyNarration()
            throws Exception {

        stubTranLogForReversal();

        when(tranLog.getAuxremarks()).thenReturn(null);

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, debitReq);

        String[] narration = reversalMsg.getString(125).split("~", -1);

        assertEquals(3, narration.length);
        assertEquals(49, narration[0].length());
        assertEquals("", narration[2]);
    }

    @Test
    void reverseTransaction_nullDebitRequest_shouldReturnPartialMessage() throws ISOException {

        when(tranLog.getRrn()).thenReturn("123456789012");

        ISOMsg reversalMsg =
                coreBankReversalService.reverseTransaction(tranLog, null);

        assertNotNull(reversalMsg);
        assertEquals("1420", reversalMsg.getMTI());
    }

    // -------------------------------------------------------
    // processReversal()
    // -------------------------------------------------------

    @Test
    void processReversal_validPackedData_shouldSendReversalToCbs()
            throws Exception {

        stubTranLogForReversal();

        when(tranLog.getCbsMuxName()).thenReturn("CBS_MUX");

        String packedData = createPackedCbsData();

        mockCbsTranlog(packedData);

        coreBankReversalService.processReversal(tranLog);

        ArgumentCaptor<ISOMsg> captor =
                ArgumentCaptor.forClass(ISOMsg.class);

        verify(creditAndReversalService).processDebitReversalReqToCBS(
                captor.capture(), eq("CBS_MUX"), eq(30000L));

        ISOMsg reversalMsg = captor.getValue();

        assertNotNull(reversalMsg);
        assertEquals("1420", reversalMsg.getMTI());
        assertEquals("10000", reversalMsg.getString(4));
    }

    @Test
    void processReversal_nullCbsTranlog_shouldSkipReversal() {

        when(tranLog.getTxnid()).thenReturn("TXN123");

        when(cbsTranlogServiceImpl.findByTxnid("TXN123"))
                .thenReturn(null);

        coreBankReversalService.processReversal(tranLog);

        verifyNoInteractions(creditAndReversalService);
    }

    @Test
    void processReversal_nullCbsData_shouldSkipReversal() {

        when(tranLog.getTxnid()).thenReturn("TXN123");

        when(cbsTranlogServiceImpl.findByTxnid("TXN123"))
                .thenReturn(cbsTranlog);

        when(cbsTranlog.getCbsdata()).thenReturn(null);

        coreBankReversalService.processReversal(tranLog);

        verifyNoInteractions(creditAndReversalService);
    }

    @Test
    void processReversal_emptyCbsData_shouldSkipReversal() {

        when(tranLog.getTxnid()).thenReturn("TXN123");

        when(cbsTranlogServiceImpl.findByTxnid("TXN123"))
                .thenReturn(cbsTranlog);

        when(cbsTranlog.getCbsdata()).thenReturn("");

        coreBankReversalService.processReversal(tranLog);

        verifyNoInteractions(creditAndReversalService);
    }

    @Test
    void processReversal_invalidBase64Data_shouldCatchException()
            throws Exception {

        stubTranLogForReversal();

        lenient().when(tranLog.getCbsMuxName()).thenReturn("CBS_MUX");

        mockCbsTranlog("INVALID_BASE64_DATA!!!");

        assertDoesNotThrow(() ->
                coreBankReversalService.processReversal(tranLog));

        verifyNoInteractions(creditAndReversalService);
    }

    @Test
    void processReversal_cbsServiceException_shouldCatchException()
            throws Exception {

        stubTranLogForReversal();

        when(tranLog.getCbsMuxName()).thenReturn("CBS_MUX");

        String packedData = createPackedCbsData();

        mockCbsTranlog(packedData);

        doThrow(new RuntimeException("CBS connection failed"))
                .when(creditAndReversalService)
                .processDebitReversalReqToCBS(
                        any(ISOMsg.class), eq("CBS_MUX"), eq(30000L));

        assertDoesNotThrow(() ->
                coreBankReversalService.processReversal(tranLog));

        verify(creditAndReversalService).processDebitReversalReqToCBS(
                any(ISOMsg.class), eq("CBS_MUX"), eq(30000L));
    }
}
