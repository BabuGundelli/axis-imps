package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UtilOutwardTest {

    // =========================
    // SUCCESS FLOW
    // =========================
    @Test
    void test_getSetviceChargeAmount_success() {

        String amount = "100";

        String result = UtilOutward.getSetviceChargeAmount(amount);

        assertTrue(result.contains("INR"));
        assertTrue(result.contains("0000000000000100")); // padded amount
    }

    // =========================
    // EXCEPTION FLOW
    // =========================
    @Test
    void test_getSetviceChargeAmount_exception() {

        // invalid amount  causes ISOException internally
        String invalidAmount = "INVALID_AMOUNT_$$$$$$$$$$$$$$$$$$$$";

        String result = UtilOutward.getSetviceChargeAmount(invalidAmount);

        // catch block returns original amount
        assertEquals(invalidAmount, result);
    }
}