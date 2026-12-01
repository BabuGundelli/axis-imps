
package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.jpos.iso.ISOException;
import org.junit.jupiter.api.Test;

class MoneyUtilTest {

	// getISOAmount() tests

	@Test
	void getISOAmount_PositiveAmount_ShouldReturnCreditAmount() throws ISOException {
		assertEquals("C000000000100", MoneyUtil.getISOAmount(new BigDecimal("100")));
	}

	@Test
	void getISOAmount_NegativeAmount_ShouldReturnDebitAmount() throws ISOException {
		assertEquals("D000000000100", MoneyUtil.getISOAmount(new BigDecimal("-100")));
	}

	@Test
	void getISOAmount_ZeroAmount_ShouldReturnCreditAmount() throws ISOException {
		assertEquals("C000000000000", MoneyUtil.getISOAmount(BigDecimal.ZERO));
	}

	@Test
	void getISOAmount_PositiveDecimalAmount_ShouldRemoveDecimalPlaces() throws ISOException {
		assertEquals("C000000000123", MoneyUtil.getISOAmount(new BigDecimal("123.45")));
	}

	@Test
	void getISOAmount_NegativeDecimalAmount_ShouldRemoveDecimalPlaces() throws ISOException {
		assertEquals("D000000000123", MoneyUtil.getISOAmount(new BigDecimal("-123.45")));
	}

	@Test
	void getISOAmount_AmountWithMoreThanTwoDecimalPlaces() throws ISOException {
		assertEquals("C000000000123", MoneyUtil.getISOAmount(new BigDecimal("123.456")));
	}

	@Test
	void getISOAmount_AmountWithTrailingDecimals() throws ISOException {
		assertEquals("C000000000100", MoneyUtil.getISOAmount(new BigDecimal("100.00")));
	}

	@Test
	void getISOAmount_LargeAmount_ShouldReturnPaddedAmount() throws ISOException {
		assertEquals("C009999999999", MoneyUtil.getISOAmount(new BigDecimal("9999999999")));
	}

	@Test
	void getISOAmount_AmountExceedingPaddingLength_ShouldReturnFullAmount() throws ISOException {
		assertEquals("C123456789012", MoneyUtil.getISOAmount(new BigDecimal("123456789012")));
	}

	@Test
	void getISOAmount_PositiveHalfEvenRounding_ShouldRoundDown() throws ISOException {
		assertEquals("C000000000002", MoneyUtil.getISOAmount(new BigDecimal("2.5")));
	}

	@Test
	void getISOAmount_PositiveHalfEvenRounding_ShouldRoundUp() throws ISOException {
		assertEquals("C000000000004", MoneyUtil.getISOAmount(new BigDecimal("3.5")));
	}

	@Test
	void getISOAmount_NegativeHalfEvenRounding_ShouldReturnDebitAmount() throws ISOException {
		assertEquals("D000000000004", MoneyUtil.getISOAmount(new BigDecimal("-3.5")));
	}

	@Test
	void getISOAmount_NullAmount_ShouldThrowNullPointerException() {
		assertThrows(NullPointerException.class, () -> MoneyUtil.getISOAmount(null));
	}

	// convertPaisasToRs() tests

	@Test
	void convertPaisasToRs_ValidPaisas_ShouldConvertToRupees() {
		assertEquals("5.00", MoneyUtil.convertPaisasToRs("500"));
	}

	@Test
	void convertPaisasToRs_ZeroPaisas_ShouldReturnZeroRupees() {
		assertEquals("0.00", MoneyUtil.convertPaisasToRs("0"));
	}

	@Test
	void convertPaisasToRs_DecimalPaisas_ShouldConvertToRupees() {
		assertEquals("1.23", MoneyUtil.convertPaisasToRs("123"));
	}

	@Test
	void convertPaisasToRs_LargePaisas_ShouldConvertCorrectly() {
		assertEquals("1000.00", MoneyUtil.convertPaisasToRs("100000"));
	}

	@Test
	void convertPaisasToRs_NegativePaisas_ShouldConvertToNegativeRupees() {
		assertEquals("-5.00", MoneyUtil.convertPaisasToRs("-500"));
	}

	@Test
	void convertPaisasToRs_DecimalInput_ShouldConvertCorrectly() {
		assertEquals("1.235", MoneyUtil.convertPaisasToRs("123.5"));
	}

	@Test
	void convertPaisasToRs_InvalidInput_ShouldThrowNumberFormatException() {
		assertThrows(NumberFormatException.class, () -> MoneyUtil.convertPaisasToRs("ABC"));
	}

	@Test
	void convertPaisasToRs_NullInput_ShouldThrowNullPointerException() {
		assertThrows(NullPointerException.class, () -> MoneyUtil.convertPaisasToRs(null));
	}

	// toPaisa() tests

	@Test
	void toPaisa_WholeAmount_ShouldConvertToPaisas() {
		assertEquals("10000", MoneyUtil.toPaisa("100"));
	}

	@Test
	void toPaisa_DecimalAmount_ShouldConvertToPaisas() {
		assertEquals("10002", MoneyUtil.toPaisa("100.02"));
	}

	@Test
	void toPaisa_OneDecimalPlace_ShouldConvertToPaisas() {
	    assertEquals("1000", MoneyUtil.toPaisa("10.0"));
	}
	@Test
	void toPaisa_ZeroAmount_ShouldReturnZero() {
		assertEquals("0", MoneyUtil.toPaisa("0"));
	}

	@Test
	void toPaisa_NegativeAmount_ShouldConvertToNegativePaisas() {
		assertEquals("-10000", MoneyUtil.toPaisa("-100"));
	}

	@Test
	void toPaisa_DecimalWithTrailingZero_ShouldConvertCorrectly() {
	    assertEquals("100", MoneyUtil.toPaisa("1.00"));
	}

	@Test
	void toPaisa_InvalidInput_ShouldThrowNumberFormatException() {
		assertThrows(NumberFormatException.class, () -> MoneyUtil.toPaisa("ABC"));
	}

	@Test
	void toPaisa_NullInput_ShouldThrowNullPointerException() {
		assertThrows(NullPointerException.class, () -> MoneyUtil.toPaisa(null));
	}

	// formatAmount() tests

	@Test
	void formatAmount_WholeAmount_ShouldReturnFormattedAmount() {
		assertEquals("100.00", MoneyUtil.formatAmount("100"));
	}

	@Test
	void formatAmount_DecimalAmount_ShouldReturnFormattedAmount() {
		assertEquals("100.02", MoneyUtil.formatAmount("100.02"));
	}

	@Test
	void formatAmount_OneDecimalPlace_ShouldReturnFormattedAmount() {
		assertEquals("10.90", MoneyUtil.formatAmount("10.90"));
	}

	@Test
	void formatAmount_ZeroAmount_ShouldReturnZero() {
		assertEquals("0.00", MoneyUtil.formatAmount("0"));
	}

	@Test
	void formatAmount_NegativeAmount_ShouldReturnNegativeAmount() {
		assertEquals("-100.00", MoneyUtil.formatAmount("-100"));
	}

	@Test
	void formatAmount_InvalidInput_ShouldThrowNumberFormatException() {
		assertThrows(NumberFormatException.class, () -> MoneyUtil.formatAmount("ABC"));
	}

	@Test
	void formatAmount_NullInput_ShouldThrowNullPointerException() {
		assertThrows(NullPointerException.class, () -> MoneyUtil.formatAmount(null));
	}
}
