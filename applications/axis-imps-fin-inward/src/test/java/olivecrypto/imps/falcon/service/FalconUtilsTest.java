
package olivecrypto.imps.falcon.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.falcon.vo.Decisions1_10;
import olivecrypto.imps.falcon.vo.FalconResponse;

class FalconUtilsTest {

    @Test
    void getVal_NullValue_ShouldReturnEmptyString() {
        assertEquals("", FalconUtils.getVal(null));
    }

    @Test
    void getVal_NonNullValue_ShouldReturnSameValue() {
        assertEquals("TEST123", FalconUtils.getVal("TEST123"));
    }

    @Test
    void getYYYMMDD_ShouldReturnValidDateFormat() {
        String date = FalconUtils.getYYYMMDD();

        assertNotNull(date);
        assertEquals(8, date.length());
        assertEquals(true, Pattern.matches("\\d{8}", date));
    }

    @Test
    void getHHMMSS_GMT_ShouldReturnValidTimeFormat() {
        String time = FalconUtils.getHHMMSS("GMT");

        assertNotNull(time);
        assertEquals(true, Pattern.matches("\\d{6}", time));
    }

    @Test
    void getHHMMSS_NonGmt_ShouldReturnValidTimeFormat() {
        String time = FalconUtils.getHHMMSS("IST");

        assertNotNull(time);
        assertEquals(true, Pattern.matches("\\d{6}", time));
    }

    @Test
    void getHHMMSS_NullFormat_ShouldReturnValidTimeFormat() {
        String time = FalconUtils.getHHMMSS(null);

        assertNotNull(time);
        assertEquals(true, Pattern.matches("\\d{6}", time));
    }

    @Test
    void getSSS_GMT_ShouldReturnValidMillisecondsFormat() {
        String milliseconds = FalconUtils.getSSS("GMT");

        assertNotNull(milliseconds);
        assertEquals(true, Pattern.matches("\\d{3}", milliseconds));
    }

    @Test
    void getSSS_NonGmt_ShouldReturnValidMillisecondsFormat() {
        String milliseconds = FalconUtils.getSSS("IST");

        assertNotNull(milliseconds);
        assertEquals(true, Pattern.matches("\\d{3}", milliseconds));
    }

    @Test
    void getSSS_NullFormat_ShouldReturnValidMillisecondsFormat() {
        String milliseconds = FalconUtils.getSSS(null);

        assertNotNull(milliseconds);
        assertEquals(true, Pattern.matches("\\d{3}", milliseconds));
    }

    @Test
    void getRc_NullResponse_ShouldReturn00() {
        assertEquals("00", FalconUtils.getRc(null, "TXN123"));
    }

    @Test
    void getRc_NullPayload_ShouldReturn00() {
        FalconResponse response = new FalconResponse();

        assertEquals("00", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_NullDecisionsList_ShouldReturn00() throws ReflectiveOperationException {
        FalconResponse response = createResponse(null);

        assertEquals("00", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_DeclineAuthAdvice_ShouldReturnFR() throws ReflectiveOperationException {
        Decisions1_10 decision = new Decisions1_10();
        decision.code = "decline";
        decision.type = "authAdvice";

        FalconResponse response = createResponse(
                Collections.singletonList(decision));

        assertEquals("FR", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_DeclineAuthAdviceWithSpaces_ShouldReturnFR()
            throws ReflectiveOperationException {
        Decisions1_10 decision = new Decisions1_10();
        decision.code = " decline ";
        decision.type = " authAdvice ";

        FalconResponse response = createResponse(
                Collections.singletonList(decision));

        assertEquals("FR", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_ApprovedDecision_ShouldReturn00() throws ReflectiveOperationException {
        Decisions1_10 decision = new Decisions1_10();
        decision.code = "approve";
        decision.type = "authAdvice";

        FalconResponse response = createResponse(
                Collections.singletonList(decision));

        assertEquals("00", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_DeclineWithDifferentType_ShouldReturn00()
            throws ReflectiveOperationException {
        Decisions1_10 decision = new Decisions1_10();
        decision.code = "decline";
        decision.type = "other";

        FalconResponse response = createResponse(
                Collections.singletonList(decision));

        assertEquals("00", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_NullDecisionCode_ShouldReturn00() throws ReflectiveOperationException {
        Decisions1_10 decision = new Decisions1_10();
        decision.code = null;
        decision.type = "authAdvice";

        FalconResponse response = createResponse(
                Collections.singletonList(decision));

        assertEquals("00", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_NullDecisionType_ShouldReturn00() throws ReflectiveOperationException {
        Decisions1_10 decision = new Decisions1_10();
        decision.code = "decline";
        decision.type = null;

        FalconResponse response = createResponse(
                Collections.singletonList(decision));

        assertEquals("00", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void getRc_MultipleDecisionsWithDecline_ShouldReturnFR()
            throws ReflectiveOperationException {
        Decisions1_10 approved = new Decisions1_10();
        approved.code = "approve";
        approved.type = "authAdvice";

        Decisions1_10 declined = new Decisions1_10();
        declined.code = "decline";
        declined.type = "authAdvice";

        FalconResponse response = createResponse(
                Arrays.asList(approved, declined));

        assertEquals("FR", FalconUtils.getRc(response, "TXN123"));
    }

    @Test
    void leftPad_NullString_ShouldReturnNull() {
        assertNull(FalconUtils.leftPad(null, 5, '0'));
    }

    @Test
    void leftPad_CharacterPadding_ShouldPadString() {
        assertEquals("00012", FalconUtils.leftPad("12", 5, '0'));
    }

    @Test
    void leftPad_CharacterPadding_NoPaddingRequired() {
        assertEquals("12345", FalconUtils.leftPad("12345", 3, '0'));
    }

    @Test
    void leftPad_CharacterPadding_EmptyString() {
        assertEquals("000", FalconUtils.leftPad("", 3, '0'));
    }

    @Test
    void leftPad_CharacterPadding_ExceedPadLimit() {
        String result = FalconUtils.leftPad("1", 8194, '0');

        assertNotNull(result);
        assertEquals(8194, result.length());
        assertEquals(' ', result.charAt(0));
        assertEquals(' ', result.charAt(8192));
        assertEquals('1', result.charAt(result.length() - 1));
    }

    @Test
    void leftPad_StringPadding_NullString_ShouldReturnNull() {
        assertNull(FalconUtils.leftPad(null, 5, "0"));
    }

    @Test
    void leftPad_StringPadding_SpacePadding() {
        assertEquals("   12", FalconUtils.leftPad("12", 5, " "));
    }

    @Test
    void leftPad_StringPadding_NoPaddingRequired() {
        assertEquals("12345", FalconUtils.leftPad("12345", 3, "0"));
    }

    @Test
    void leftPad_StringPadding_PaddingLengthEqualToPadStringLength() {
        assertEquals("  12", FalconUtils.leftPad("12", 4, "  "));
    }

    @Test
    void leftPad_StringPadding_PaddingLengthLessThanPadStringLength() {
        assertEquals(" 12", FalconUtils.leftPad("12", 3, "  "));
    }

    @Test
    void leftPad_StringPadding_MultiplePaddingCharacters() {
        assertEquals("   12", FalconUtils.leftPad("12", 5, "ab"));
    }

    private FalconResponse createResponse(List<Decisions1_10> decisions)
            throws ReflectiveOperationException {

        FalconResponse response = new FalconResponse();

        Field payloadField = FalconResponse.class.getField("payload");
        Object payload = payloadField.getType()
                .getDeclaredConstructor()
                .newInstance();

        Field decisionsField = payload.getClass()
                .getField("decisions1_10");

        decisionsField.set(payload, decisions);
        payloadField.set(response, payload);

        return response;
    }
}
