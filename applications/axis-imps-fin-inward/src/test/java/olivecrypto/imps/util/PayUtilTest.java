
package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Base64;

import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.Test;

import olivecrypto.bank.packager.AxisPackager;

class PayUtilTest {

    @Test
    void testConstructor() {
        PayUtil payUtil = new PayUtil();

        assertNotNull(payUtil);
    }

    @Test
    void getProcessingCode_InitMode12_ShouldReturnFixedCode() {
        String result = PayUtil.getProcessingCode(
                "INVALID", "INVALID", "12");

        assertEquals("904300", result);
    }

    @Test
    void getProcessingCode_NullAccountTypes_ShouldUseSavingsDefaults() {
        String result = PayUtil.getProcessingCode(null, null, "01");

        String expected = "90"
                + AccType.SAVINGS.getCode()
                + AccType.SAVINGS.getCode();

        assertEquals(expected, result);
    }

    @Test
    void getProcessingCode_ValidAccountTypes_ShouldReturnProcessingCode() {
        String result = PayUtil.getProcessingCode(
                "SAVINGS", "SAVINGS", "01");

        String expected = "90"
                + AccType.SAVINGS.getCode()
                + AccType.SAVINGS.getCode();

        assertEquals(expected, result);
    }

    @Test
    void getProcessingCode_InvalidPayerAccountType_ShouldHandleException() {
        String result = PayUtil.getProcessingCode(
                "INVALID", "SAVINGS", "01");

        String expected = "9000" + AccType.SAVINGS.getCode();

        assertEquals(expected, result);
    }

    @Test
    void getProcessingCode_InvalidPayeeAccountType_ShouldHandleException() {
        String result = PayUtil.getProcessingCode(
                "SAVINGS", "INVALID", "01");

        assertEquals("900000", result);
    }

    @Test
    void getProcessingCode_NullInitMode_ShouldProcessNormally() {
        String result = PayUtil.getProcessingCode(
                "SAVINGS", "SAVINGS", null);

        String expected = "90"
                + AccType.SAVINGS.getCode()
                + AccType.SAVINGS.getCode();

        assertEquals(expected, result);
    }


@Test
void fromPackedString_ValidPackedData_ShouldReturnISOMsg()
        throws Exception {

    ISOMsg originalMsg = new ISOMsg();
    originalMsg.setPackager(new AxisPackager());
    originalMsg.setMTI("0200");
    originalMsg.set(3, "000000");
    originalMsg.set(4, "000000001000");
    originalMsg.set(11, "123456");

    byte[] packedData = originalMsg.pack();

    String encodedData = Base64.getEncoder()
            .encodeToString(packedData);

    ISOMsg result = PayUtil.fromPackedString(encodedData);

    assertNotNull(result);
    assertEquals("0200", result.getMTI());
    assertEquals("000000", result.getString(3));
    assertEquals("0000000000001000", result.getString(4));
}


    @Test
    void fromPackedString_InvalidBase64_ShouldThrowException() {
        assertThrows(Exception.class,
                () -> PayUtil.fromPackedString("INVALID%%%BASE64"));
    }

    @Test
    void fromPackedString_InvalidPackedData_ShouldThrowException() {
        String invalidData = Base64.getEncoder()
                .encodeToString(new byte[] { 1, 2, 3 });

        assertThrows(Exception.class,
                () -> PayUtil.fromPackedString(invalidData));
    }
}
