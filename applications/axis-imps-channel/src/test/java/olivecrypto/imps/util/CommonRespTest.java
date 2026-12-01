package olivecrypto.imps.util;

import olivecrypto.imps.common.Result;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CommonRespTest {

    @Test
    public void testGetDefaultTimeOut() {
        String requestId = "REQ123";
        String expected = "91|TIMEOUT|REQ123";
        assertEquals(expected, CommonResp.getDefaultTimeOut(requestId));
    }

    @Test
    public void testGetTechnicalError() {
        String expected = "96|SystemError|";
        assertEquals(expected, CommonResp.getTechnicalError());
    }

    @Test
    public void testGetSuccess() {
        String message = "Operation Successful";
        Result<Object> result = CommonResp.getSuccess(message);

        assertNotNull(result);
        assertEquals("00", result.getCode());
        assertEquals(message, result.getDescription());
    }

    @Test
    public void testSendResponse() {
        CommonResp resp = new CommonResp();
        String code = "00";
        String reason = "Success";
        String requestId = "REQ001";
        String rrn = "RRN123";
        String txnDate = "20250719";
        String beneName = "John";
        String checkSumKey = "KEY123";

        String response = resp.sendResponse(code, reason, requestId, rrn, txnDate, beneName, checkSumKey);

        assertTrue(response.startsWith("00|Success|REQ001|RRN123|20250719|John|"));
        assertEquals(7, response.split("\\|").length); // ensure 7 segments including checksum
    }

    @Test
    public void testCheckSum() {
        String input = "sampledata";
        long checksum = CommonResp.checkSum(input);
        assertTrue(checksum > 0);
    }

    @Test
    public void testSendError() {
        CommonResp resp = new CommonResp();
        String error = resp.sendError("96", "InvalidRequest");
        assertEquals("96|InvalidRequest|||||", error);
    }

    @Test
    public void testSendErrorMSP() {
        CommonResp resp = new CommonResp();
        String error = resp.sendErrorMSP("96", "InvalidRequest", "REQ999");
        assertEquals("96|InvalidRequest|REQ999||||", error);
    }
}
