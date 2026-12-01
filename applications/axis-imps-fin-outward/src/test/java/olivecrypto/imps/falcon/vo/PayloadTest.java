package olivecrypto.imps.falcon.vo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PayloadTest {

    private Payload payload;

    @BeforeEach
    void setUp() {
        payload = new Payload();
    }

    @Test
    void testConstructorDefaults() {
        assertNotNull(payload.getWorkflow());
        assertEquals("E", payload.getOnUsFlag());
        assertEquals("P", payload.getProcessingChannel());
        assertEquals("C", payload.getProcessingType());
    }

    // formatValue indirectly tested via setters

    @Test
    void testSetUserData14_TruncateAndPad() {
        payload.setUserData14("ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMNOPQRSTUVWXYZ");
        assertEquals(40, payload.getUserData14().length());
    }

    @Test
    void testSetUserData14_Null() {
        payload.setUserData14(null);
        assertEquals(40, payload.getUserData14().length());
    }

    @Test
    void testSetDebitName() {
        payload.setDebitName("Test Name");
        assertEquals(60, payload.getDebitName().length());
    }

    @Test
    void testSetCreditMessage() {
        payload.setCreditMessage("Message");
        assertEquals(100, payload.getCreditMessage().length());
    }

    @Test
    void testSetUserData12_12Length_RemovesPrefix() {
        payload.setUserData12("911234567890");
        assertTrue(payload.getUserData12().trim().startsWith("1234567890"));
    }

    @Test
    void testSetUserData12_Not12Length() {
        payload.setUserData12("12345");
        assertTrue(payload.getUserData12().trim().startsWith("12345"));
    }

    @Test
    void testSetServiceRepresentativeId() {
        payload.setServiceRepresentativeId("ABC123");
        assertEquals(20, payload.getServiceRepresentativeId().length());
    }

    @Test
    void testSetCreditAcctNumber() {
        payload.setCreditAcctNumber("123456");
        assertEquals(40, payload.getCreditAcctNumber().length());
    }

    @Test
    void testSetUserData26() {
        payload.setUserData26("DATA");
        assertEquals(20, payload.getUserData26().length());
    }

    @Test
    void testSetCustomerAcctNumber() {
        payload.setCustomerAcctNumber("123456");
        assertEquals(40, payload.getCustomerAcctNumber().length());
    }

    @Test
    void testSetDebitAcctNumber() {
        payload.setDebitAcctNumber("123456");
        assertEquals(40, payload.getDebitAcctNumber().length());
    }

    @Test
    void testSetDebitMessage_RemovesPipe() {
        payload.setDebitMessage("ABC|DEF");
        assertFalse(payload.getDebitMessage().contains("|"));
    }

    @Test
    void testSetDebitMessage_Null() {
        payload.setDebitMessage(null);
        assertEquals(100, payload.getDebitMessage().length());
    }

    @Test
    void testSetCustomerIdFromHeader() {
        payload.setCustomerIdFromHeader("CUST123");
        assertEquals(20, payload.getCustomerIdFromHeader().length());
    }

    @Test
    void testSetCreditName() {
        payload.setCreditName("John Doe");
        assertEquals(60, payload.getCreditName().length());
    }

    @Test
    void testSetDeviceId() {
        payload.setDeviceId("DEVICE123");
        assertEquals(40, payload.getDeviceId().length());
    }

    @Test
    void testSetCreditAccountDetails_WithValidIfsc() {
        payload.setCreditAccountDetails("ABCD1234567");

        assertTrue(payload.getCreditAcctBankId().trim().equals("ABCD"));
        assertEquals(20, payload.getCreditAcctBranchId().length());
    }

    @Test
    void testSetCreditAccountDetails_NullIfsc() {
        payload.setCreditAccountDetails(null);

        assertEquals(20, payload.getCreditAcctBankId().length());
        assertEquals(20, payload.getCreditAcctBranchId().length());
    }

    @Test
    void testSetOnUsFlag_P2A() {
        payload.setOnUsFlag("P2A");
        assertEquals("O", payload.getOnUsFlag().trim());
    }

    @Test
    void testSetOnUsFlag_P2P() {
        payload.setOnUsFlag("P2P");
        assertEquals("O", payload.getOnUsFlag().trim());
    }

    @Test
    void testSetOnUsFlag_Other() {
        payload.setOnUsFlag("XYZ");
        assertEquals("E", payload.getOnUsFlag().trim());
    }

    @Test
    void testSetAccessChannel_AXISRINET() {
        payload.setAccessChannel("AXISRINET");
        assertEquals("C", payload.getAccessChannel());
    }

    @Test
    void testSetAccessChannel_AXISMOBILE() {
        payload.setAccessChannel("AXISMOBILE");
        assertEquals("N", payload.getAccessChannel());
    }

    @Test
    void testSetAccessChannel_SAKSHAM() {
        payload.setAccessChannel("SAKSHAM");
        assertEquals("T", payload.getAccessChannel());
    }

    @Test
    void testSetAccessChannel_Default() {
        payload.setAccessChannel("UNKNOWN");
        assertEquals("O", payload.getAccessChannel());
    }

    @Test
    void testSetAccessChannel_Null() {
        payload.setAccessChannel(null);
        assertEquals("O", payload.getAccessChannel());
    }
}