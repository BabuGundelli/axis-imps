package olivecrypto.imps.axis.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.net.InetAddress;
import java.net.Socket;
import java.util.HashMap;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.channel.ASCIIChannel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.EntityStanService;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class AxisHandlerTest {

    @InjectMocks
    AxisHandler axisHandler;

    @Mock PropertyService propertyService;
    @Mock EntityStanService entityStanService;
    @Mock NBinService nBinService;

    IMPSReqTrace trace;
    TranLog tranLog;

    @BeforeEach
    void setup() {
        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        tranLog = new TranLog();
        tranLog.setRrn("123456");
        tranLog.setAmount(1000);
        tranLog.setRemittorMobileNumber("919876543210");
        tranLog.setRemittoraccountnumber("123456789012");
        tranLog.setDebitaccountnumber("123456789012");
        tranLog.setCreditaccountnumber("987654321012");
        tranLog.setBeneaccountnumber("987654321012");
        tranLog.setTid("ABC123");
        tranLog.setRemarks("REMARK123");
        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
    }

    // ================= P2A ONUS =================

    @Test
    void testGetP2AOnus_credit() throws Exception {
        when(propertyService.findBySourceAndPropertyName("ACCOUNTS","onus.creditpool.ac"))
                .thenReturn(prop("999999999999"));
        ISOMsg msg = axisHandler.getP2AOnusReq("IMPSP2A", trace,
                "123456789012","987654321012","credit","");
        assertNotNull(msg);
    }

    @Test
    void testGetP2AOnus_debit() throws Exception {
        when(propertyService.findBySourceAndPropertyName("ACCOUNTS","onus.debitpool.ac"))
                .thenReturn(prop("888888888888"));
        ISOMsg msg = axisHandler.getP2AOnusReq("IMPSP2A", trace,
                "123456789012","987654321012","debit","");
        assertNotNull(msg);
    }

    @Test
    void testGetP2AOnus_intraDebit() throws Exception {
        when(propertyService.findBySourceAndPropertyName("INTRAACCOUNT","intradebitpoolac"))
                .thenReturn(prop("777777777777"));
        ISOMsg msg = axisHandler.getP2AOnusReq("IMPSP2A", trace,
                "123456789012","987654321012","",
                "intradebitpool");
        assertNotNull(msg);
    }

    @Test
    void testGetP2AOnus_intraCredit() throws Exception {
        when(propertyService.findBySourceAndPropertyName("INTRAACCOUNT","intracreditpoolac"))
                .thenReturn(prop("666666666666"));
        when(propertyService.findBySourceAndPropertyName("INTRAACCOUNT","intradebitpoolac"))
                .thenReturn(prop("777777777777"));
        ISOMsg msg = axisHandler.getP2AOnusReq("IMPSP2A", trace,
                "123456789012","987654321012","",
                "intracreditpool");
        assertNotNull(msg);
    }

    // ================= P2P =================

    @Test
    void testGetP2POnus() throws Exception {
        ISOMsg msg = axisHandler.getP2POnusReq("IMPSP2P", trace, "123456789012");
        assertNotNull(msg);
    }

    @Test
    void testGetP2POffus() throws Exception {
        when(propertyService.findBySourceAndPropertyName("ACCOUNTS","npcicreditp2aaccount"))
                .thenReturn(prop("999999999999"));
        ISOMsg msg = axisHandler.getP2POffusReq(trace, "123456789012");
        assertNotNull(msg);
    }

    // ================= PREPARE OUTWARD =================

    @Test
    void testPrepareOutward_case45() throws Exception {
        tranLog.setTrantype("45");
        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");
        String result = axisHandler.prepareOutward(trace,msg);
        assertNotNull(result);
    }

    @Test
    void testPrepareOutward_case48_Zinka() throws Exception {
        tranLog.setTrantype("48");
        tranLog.setMspId("ZINKA");
        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");
        String result = axisHandler.prepareOutward(trace,msg);
        assertNotNull(result);
    }

    @Test
    void testPrepareOutward_invalidType() throws Exception {
        tranLog.setTrantype("INVALID");
        assertNull(axisHandler.prepareOutward(trace,new ISOMsg()));
    }

    // ================= REVERSE =================

    @Test
    void testReverse_withPurpose() throws Exception {
        ISOMsg original = new ISOMsg();
        original.setMTI("1200");
        original.set(11,"111111");
        original.set(12,"20250101120000");
        original.set(32,"211");
        original.set(4,"100");
        original.set(125,"A~B~C");

        trace.contextMap.put(ReqTraceFields.PURPOSECODE,"PC01");
        trace.contextMap.put(ReqTraceFields.ORIGINATORID,"ORG");
        trace.contextMap.put("DEBIT_ISOMSG", original);

        ISOMsg rev = axisHandler.reverseTransaction(trace);
        assertEquals("1420",rev.getMTI());
    }

    @Test
    void testReverse_withoutPurpose() throws Exception {
        ISOMsg original = new ISOMsg();
        original.setMTI("1200");
        original.set(11,"111111");
        original.set(12,"20250101120000");
        original.set(32,"211");
        original.set(4,"100");
        assertThrows(NullPointerException.class, ()->axisHandler.reverseTransaction(trace));
    }

    // ================= PADRIGHT =================
    @Test
    void testPrepareEnquiry_normal() throws Exception {
        ISOMsg msg = axisHandler.prepareEnquiryRequest(tranLog);
        assertNotNull(msg);
    }

    @Test
    void testPrepareEnquiry_google() throws Exception {
        tranLog.setMspId("GOOGLE");
        ISOMsg msg = axisHandler.prepareEnquiryRequest(tranLog);
        assertNotNull(msg);
    }

    // ================= CBS DETAILS =================

    @Test
    void testGetCbsDetails_success() throws Exception {
        ASCIIChannel channel = mock(ASCIIChannel.class);
        Socket socket = mock(Socket.class);
        when(channel.getSocket()).thenReturn(socket);
        when(socket.getInetAddress()).thenReturn(InetAddress.getByName("127.0.0.1"));
        when(socket.getPort()).thenReturn(5000);

        String result = axisHandler.getCbsDetailsDetails(channel);
        assertTrue(result.contains("127.0.0.1"));
    }

    @Test
    void testGetCbsDetails_exception() {
        String result = axisHandler.getCbsDetailsDetails(mock(ASCIIChannel.class));
        assertNull(result);
    }

    @Test
    void testGetP2AOffusReq() throws Exception {

        trace.contextMap.put("LOB", "LOB1");

        when(propertyService.findBySourceAndPropertyName("ACCOUNTS","npcicreditp2aaccount"))
                .thenReturn(prop("999999999999"));

        ISOMsg msg = axisHandler.getP2AOffusReq(trace,
                "123456789012",
                "987654321012");

        assertNotNull(msg);
        assertEquals("400000", msg.getString(3));
        assertEquals("IMPSP2AOUT", msg.getString(42));

        assertEquals("999999999999", tranLog.getCreditaccountnumber());
    }
    
    @Test
    void testP2AOutward_withLOB_andCheque() throws Exception {

        trace.contextMap.put(ReqTraceFields.CHEQUEDETAILS,"00012345 CHQ 20181003");

        ISOMsg msg = axisHandler.p2aOutWard(
                trace,
                "REM_ACC",
                "BENE_ACC",
                "LOB123");

        assertNotNull(msg);

        assertEquals("400000", msg.getString(3));
        assertEquals("IMPSP2AOUT", msg.getString(42));
    }

    @Test
    void testGetAccEnqReq() throws ISOException {

        trace.setCustRefId("REF123");

        ISOMsg msg = axisHandler.getAccEnqReq(
                "123456789012",
                "123456",
                trace);

        assertNotNull(msg);

        assertEquals("1200", msg.getMTI());
        assertEquals("970000", msg.getString(3));
        assertEquals("123456", msg.getString(11));
        assertEquals("REF123", msg.getString(37));
        assertEquals("211", msg.getString(32));
        assertEquals("INR", msg.getString(49));
        assertEquals("01", msg.getString(125));

        assertTrue(msg.getString(102).contains("123456789012"));
    }
    
    @Test
    void testGetAccEnqReq_exception() {

        IMPSReqTrace trace2 = new IMPSReqTrace();
        trace2.contextMap = new HashMap<>();

        assertThrows(NullPointerException.class, ()->axisHandler.getAccEnqReq(null,"123",trace2));

    }
    
    @Test
    void testPrepareOutward_case46() throws Exception {

        tranLog.setTrantype("46");
        tranLog.setBeneaccountnumber("987654321012");
        tranLog.setRemittorMobileNumber("919876543210");
        tranLog.setBenemmid("12345678");
        tranLog.setBeneMobileNumber("919999999999");

        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");

        String result = axisHandler.prepareOutward(trace,msg);

        assertNotNull(result);
    }
    @Test
    void testPrepareOutward_case47() throws Exception {

        tranLog.setTrantype("47");
        tranLog.setBeneMobileNumber("919999999999");
        tranLog.setBenemmid("12345678");

        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");

        String result = axisHandler.prepareOutward(trace,msg);

        assertNotNull(result);
    }
    @Test
    void testPrepareOutward_case48_purposeOriginator() throws Exception {

        tranLog.setTrantype("48");
        tranLog.setRemittoraccountnumber("123456789012");

        trace.contextMap.put(ReqTraceFields.PURPOSECODE,"PC01");
        trace.contextMap.put(ReqTraceFields.ORIGINATORID,"ORG1");
        trace.contextMap.put(ReqTraceFields.BENENAME,"BENEFICIARY");

        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");

        String result = axisHandler.prepareOutward(trace,msg);

        assertNotNull(result);
    }
    @Test
    void testPrepareOutward_case48_withNbin() throws Exception {

        tranLog.setTrantype("48");
        tranLog.setBeneaccountnumber("987654321012");
        tranLog.setRemittoraccountnumber("123456789012");
        tranLog.setTid("ABC123");

        trace.contextMap.put(ReqTraceFields.BENENAME,"TESTBENEFICIARY");

        olivecrypto.imps.domain.NBin nbin = new olivecrypto.imps.domain.NBin();
        nbin.setName("HDFC BANK");
        trace.contextMap.put(ReqTraceFields.NBIN,"9211");
        when(nBinService.findByNbin("9211")).thenReturn(nbin);
        trace.contextMap.put(ReqTraceFields.PURPOSECODE, "00");
        trace.contextMap.put(ReqTraceFields.ORIGINATORID, "12");

        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");

        String result = axisHandler.prepareOutward(trace,msg);

        assertNotNull(result);
    }
    
    @Test
    void testPrepareOutward_longNarration() throws Exception {

        tranLog.setTrantype("46");

        tranLog.setBeneaccountnumber("12345678901234567890");
        tranLog.setRemittorMobileNumber("919876543210");
        tranLog.setBenemmid("12345678");
        tranLog.setBeneMobileNumber("919999999999");

        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");

        String result = axisHandler.prepareOutward(trace,msg);

        assertNotNull(result);
    }
    @Test
    void testPrepareOutward_padRightBranch() throws Exception {

        tranLog.setTrantype("47");
        tranLog.setBeneMobileNumber("919999999999");
        tranLog.setBenemmid("12345678");

        ISOMsg msg = new ISOMsg();
        msg.set(11,"111111");

        String result = axisHandler.prepareOutward(trace,msg);

        assertNotNull(result);
    }
    
    @Test
    void testPrepareOutward_type47_branch() throws Exception {

        tranLog.setTrantype("47");
        tranLog.setBeneMobileNumber("919999999999");
        tranLog.setBenemmid("12345678");

        ISOMsg msg = new ISOMsg();
        msg.set(11, "111111");

        String result = axisHandler.prepareOutward(trace, msg);

        assertNotNull(result);
    }
    @Test
    void testPrepareOutward_type46_branch() throws Exception {

        tranLog.setTrantype("46");
        tranLog.setBeneaccountnumber("987654321012");
        tranLog.setRemittorMobileNumber("919876543210");
        tranLog.setBeneMobileNumber("919999999999");
        tranLog.setBenemmid("12345678");

        ISOMsg msg = new ISOMsg();
        msg.set(11, "222222");

        String result = axisHandler.prepareOutward(trace, msg);

        assertNotNull(result);
    }
    
    @Test
    void testPrepareOutward_debitNarrationGreaterThan49() throws Exception {

        tranLog.setTrantype("46");
        tranLog.setBeneaccountnumber("123456789012345678901234567890");
        tranLog.setRemittorMobileNumber("919876543210");
        tranLog.setBeneMobileNumber("919999999999");
        tranLog.setBenemmid("12345678");

        ISOMsg msg = new ISOMsg();
        msg.set(11, "333333");

        String result = axisHandler.prepareOutward(trace, msg);

        assertNotNull(result);
    }
    
    @Test
    void testPrepareOutward_debitNarrationPadRight() throws Exception {

        tranLog.setTrantype("47");
        tranLog.setBeneMobileNumber("919999999999");
        tranLog.setBenemmid("12345678");

        ISOMsg msg = new ISOMsg();
        msg.set(11, "444444");

        String result = axisHandler.prepareOutward(trace, msg);

        assertNotNull(result);
    }
    @Test
    void testPrepareOutward_creditNarrationGreaterThan49() throws Exception {

        tranLog.setTrantype("48");
        tranLog.setRemittoraccountnumber("123456789012345678901234567890");
        tranLog.setBeneaccountnumber("123456789012345678901234567890");
        tranLog.setMspId("AXISMOBILE");
        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        trace.contextMap.put(ReqTraceFields.BENENAME,"LONG_BENEFICIARY_NAME_FOR_TESTING");

        ISOMsg msg = new ISOMsg();
        msg.set(11, "555555");
        
        String result = axisHandler.prepareOutward(trace, msg);

        assertNotNull(result);
    }
    // helper
    private olivecrypto.imps.domain.PropertyConfiguration prop(String val){
        olivecrypto.imps.domain.PropertyConfiguration p =
                new olivecrypto.imps.domain.PropertyConfiguration();
        p.setPropertyValue(val);
        return p;
    }
}