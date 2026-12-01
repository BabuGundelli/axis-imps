
package olivecrypto.imps.udir.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.Date;
import java.util.TimeZone;

import javax.xml.datatype.XMLGregorianCalendar;

import org.jpos.iso.ISOException;
import org.junit.jupiter.api.Test;

class UdirUtilTest {

	@Test
	void testIsNotNullorEmpty_withValidString() {
		assertTrue(UdirUtil.isNotNullorEmpty("abc"));
	}

	@Test
	void testIsNotNullorEmpty_withEmptyString() {
		assertFalse(UdirUtil.isNotNullorEmpty(""));
	}

	@Test
	void testIsNotNullorEmpty_withNull() {
		assertFalse(UdirUtil.isNotNullorEmpty(null));
	}

	@Test
	void testGetNAmount_positive() throws ISOException {
		assertEquals("123", UdirUtil.getNAmount(new BigDecimal("123.45")));
	}

	@Test
	void testGetNAmount_negative() throws ISOException {
		assertEquals("-123", UdirUtil.getNAmount(new BigDecimal("-123.45")));
	}

	@Test
	void testGetNAmount_zero() throws ISOException {
		assertEquals("0", UdirUtil.getNAmount(BigDecimal.ZERO));
	}

	@Test
	void testGetNAmount_roundHalfEven() throws ISOException {
		assertEquals("124", UdirUtil.getNAmount(new BigDecimal("123.50")));
		assertEquals("124", UdirUtil.getNAmount(new BigDecimal("124.50")));
	}

	@Test
	void testConvertPaisasToRs() {
		assertEquals("0.10", UdirUtil.convertPaisasToRs("10"));
		assertEquals("10.00", UdirUtil.convertPaisasToRs("1000"));
		assertEquals("0.01", UdirUtil.convertPaisasToRs("1"));
		assertEquals("0.00", UdirUtil.convertPaisasToRs("0"));
	}

	@Test
	void testToPaisa() {
		assertEquals("1000", UdirUtil.toPaisa("10.00"));
		assertEquals("1050", UdirUtil.toPaisa("10.50"));
		assertEquals("100", UdirUtil.toPaisa("1"));
		assertEquals("0", UdirUtil.toPaisa("0.00"));
	}

	@Test
	void testGetDate() {
		XMLGregorianCalendar calendar = UdirUtil.getDate();

		assertNotNull(calendar);
		assertTrue(calendar.isValid());
	}

	@Test
	void testFirstN_whenNLessThanLength() {
		assertEquals("abc", UdirUtil.firstN(3, "abcdef"));
	}

	@Test
	void testFirstN_whenNEqualLength() {
		assertEquals("abc", UdirUtil.firstN(3, "abc"));
	}

	@Test
	void testFirstN_whenNGreaterThanLength() {
		assertEquals("abc", UdirUtil.firstN(10, "abc"));
	}

	@Test
	void testFirstN_whenZero() {
		assertEquals("", UdirUtil.firstN(0, "abcdef"));
	}

	@Test
	void testFirstN_whenEmptyString() {
		assertEquals("", UdirUtil.firstN(5, ""));
	}

	@Test
	void testFormatDate() {
		Date date = new Date(0);
		TimeZone timeZone = TimeZone.getTimeZone("UTC");

		String result = UdirUtil.formatDate(date, "yyyyMMdd", timeZone);

		assertEquals("19700101", result);
	}

	@Test
	void testGetDateTime() {
		Date date = new Date(0);
		TimeZone timeZone = TimeZone.getTimeZone("UTC");

		String result = UdirUtil.getDateTime(date, timeZone);

		assertNotNull(result);
		assertEquals("19700001", result);
	}

	@Test
	void testGetStanForTerminalId() {
		assertNull(UdirUtil.getStanForTerminalId("12345"));
		assertNull(UdirUtil.getStanForTerminalId(null));
	}

	@Test
	void testPadright_success() throws ISOException {
		assertEquals("ABC  ", UdirUtil.padright("ABC", 5, ' '));
	}

	@Test
	void testPadright_withExistingWhitespace() throws ISOException {
		assertEquals("ABC  ", UdirUtil.padright(" ABC ", 5, ' '));
	}

	@Test
	void testPadright_whenLengthAlreadyMatches() throws ISOException {
		assertEquals("ABCDE", UdirUtil.padright("ABCDE", 5, ' '));
	}

	@Test
	void testPadright_whenInputExceedsLength() {
		ISOException exception = assertThrows(ISOException.class, () -> UdirUtil.padright("ABCDEF", 5, ' '));

		assertTrue(exception.getMessage().contains("invalid len"));
	}

	@Test
	void testPadright_whenEmptyString() throws ISOException {
		assertEquals("     ", UdirUtil.padright("", 5, ' '));
	}

	@Test
	void testGetServiceChargeAmount_success() {
		String result = UdirUtil.getSetviceChargeAmount("100");

		assertNotNull(result);
		assertFalse(result.isEmpty());
	}

	@Test
	void testGetServiceChargeAmount_invalidAmount() {
		String amount = "12345678901234567";

		String result = UdirUtil.getSetviceChargeAmount(amount);

		assertEquals(amount, result);
	}
}
