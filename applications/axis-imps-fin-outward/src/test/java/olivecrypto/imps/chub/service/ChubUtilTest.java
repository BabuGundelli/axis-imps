package olivecrypto.imps.chub.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Date;
import java.util.TimeZone;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.chubservice.ChubUtil;

class ChubUtilTest {

    // ---------------- getOrderID ----------------

    @Test
    void getOrderID_success() {
        String orderId = ChubUtil.getOrderID();

        assertNotNull(orderId);
        assertEquals(12, orderId.length());

        // Julian date (4) + time (2) + stan (6) + extra padding
    }

    // ---------------- getStan ----------------

    @Test
    void getStan_success() {
        String stan = ChubUtil.getStan();

        assertNotNull(stan);
        assertTrue(stan.matches("\\d+"));
        assertTrue(stan.length() <= 6);
    }

    // ---------------- getJulianDate ----------------

    @Test
    void getJulianDate_success() {
        Date date = new Date();
        String julian = ChubUtil.getJulianDate(date);

        assertNotNull(julian);
        assertEquals(4, julian.length());
        assertTrue(julian.matches("\\d{4}"));
    }

    // ---------------- getDateTime ----------------

    @Test
    void getDateTime_success() {
        Date date = new Date();
        TimeZone tz = TimeZone.getTimeZone("IST");

        String dateTime = ChubUtil.getDateTime(date, tz);

        assertNotNull(dateTime);
        assertEquals(10, dateTime.length());
        assertTrue(dateTime.matches("\\d{10}"));
    }

    // ---------------- formatDate ----------------

    @Test
    void formatDate_success() {
        Date date = new Date();
        TimeZone tz = TimeZone.getTimeZone("UTC");

        String formatted = ChubUtil.formatDate(date, "yyyyMMdd", tz);

        assertNotNull(formatted);
        assertEquals(8, formatted.length());
        assertTrue(formatted.matches("\\d{8}"));
    }

    // ---------------- zeroPad ----------------

    @Test
    void zeroPad_shorterString_padsLeft() {
        String result = ChubUtil.zeroPad("123", 6);
        assertEquals("000123", result);
    }

    @Test
    void zeroPad_exactLength_returnsSame() {
        String result = ChubUtil.zeroPad("123456", 6);
        assertEquals("123456", result);
    }

    @Test
    void zeroPad_longerString_returnsSame() {
        String result = ChubUtil.zeroPad("1234567", 6);
        assertEquals("1234567", result);
    }
}
