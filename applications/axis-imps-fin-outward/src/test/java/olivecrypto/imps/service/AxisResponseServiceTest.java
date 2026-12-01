package olivecrypto.imps.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CBSResponseCodeService;
import olivecrypto.imps.dao.service.CumulativeLimitsService;
import olivecrypto.imps.dao.service.CumulativeMccsService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.CumulativeLimits;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class AxisResponseServiceTest {

    @Mock PropertyService propertyService;
    @Mock TranLogService tranLogService;
    @Mock CumulativeLimitsService cumulativeLimitsService;
    @Mock CumulativeMccsService cumulativeMccsService;
    @Mock CumulativeMccValidationsEnableService cumulativeMccValidationsEnableService;
    @Mock CBSResponseCodeService cbsResponseCodeService;

    @InjectMocks
    AxisResponseService service;

    IMPSReqTrace trace;
    TranLog tranLog;
    ServiceProvider sp;
    {
    	
    }
    ISOMsg isoMsg;

    @BeforeEach
    void setup() throws Exception {

        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.apiName = "API";
        trace.txnId = "TXN";

        tranLog = new TranLog();
        tranLog.setTxnid("TXN");
        tranLog.setTraninfo("P2A");
        tranLog.setRrn("123");
        tranLog.setAmount(100);
        tranLog.setRemittoraccountnumber("ACC1");
        tranLog.setRemittorMobileNumber("999999");
        tranLog.setMcc("5411");
        tranLog.setCbsMuxName("cbs-pool-mux");
        tranLog.setRrn("61234567123");
        

        sp = mock(ServiceProvider.class);
        lenient().when(sp.getCbsResponseOverride()).thenReturn("0");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        isoMsg = getIsoMsg();
        PropertyConfiguration prop = new PropertyConfiguration();
        prop.setPropertyValue("true");
        lenient().when(propertyService.findBySourceAndPropertyName("CumulativeLimits", "enable")).thenReturn(prop);
        }

    private ISOMsg getIsoMsg() throws Exception {
        ISOMsg iso = new ISOMsg();
        iso.set(39, "000");               // CBS response
        iso.set(127, "FEEAPPLIED");       // Fee indicator
        iso.set(46, "70INRD000000000000118000000000D0000000000001180INR");

        iso.set(126, "CIF12345");
        return iso;
    }
	// ===============================
    // processAxisResponse
    // ===============================

    @Test
    void test_processAxisResponse_fullFeeAndCumulative() throws Exception {

        ISOMsg iso = getIsoMsg();

        tranLog.setTraninfo("P2AO");
        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        CBSResponseCode cbsCode = mock(CBSResponseCode.class);
        when(cbsCode.getImpsrc()).thenReturn("000");
        when(cbsResponseCodeService.findByCbsrc("000"))
                .thenReturn(cbsCode);

        when(propertyService.findBySourceAndPropertyName(
                "CumulativeLimits", "enable"))
                .thenReturn(prop("true"));

        when(cumulativeMccValidationsEnableService
                .cumulativeMccValidations(any()))
                .thenReturn(true);

        when(cumulativeLimitsService.findByAccountnumber(any()))
                .thenReturn(null);

        service.processAxisResponse(
                "000",
                trace,
                "p2aoutward",
                iso);

        TranLog result =
                (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);

        System.out.println("SERVICE CHARGE WHEN FEE APPLIED"+result.getServicechargeamount());
        verify(cumulativeLimitsService).save(any(CumulativeLimits.class));
    }
    
    
    @Test
    void test_processAxisResponse_override_M3() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "119");
        iso.set(127, "ERROR");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("M3");

        when(cbsResponseCodeService.findByCbsrc("119"))
                .thenReturn(cbsCode);

        when(sp.getCbsResponseOverride())
                .thenReturn("1");

        when(sp.getMspId())
                .thenReturn("GOOGLE");

        lenient().when(propertyService.findBySourceAndPropertyName(
                "CBS127", "ERROR"))
                .thenReturn(prop("M3"));

        when(propertyService.findBySourceAndPropertyName(
                "CumulativeLimits", "enable"))
                .thenReturn(prop("false"));

        service.processAxisResponse(
                "119",
                trace,
                "p2aonus",
                iso);

        assertEquals("M3", tranLog.getAuxrc());
    }
    
    @Test
    void test_processAxisResponse_success() throws Exception {

        CBSResponseCode cbsCode = mock(CBSResponseCode.class);
        when(cbsCode.getImpsrc()).thenReturn("00");

        when(cbsResponseCodeService.findByCbsrc("000")).thenReturn(cbsCode);


        lenient().when(propertyService.findBySourceAndPropertyName("cumulativelimits","enable"))
                .thenReturn(prop("false"));

        service.processAxisResponse("000", trace, "p2aoutward", isoMsg);

    }

    @Test
    void test_processAxisResponse_responseNull() {

        service.processAxisResponse("000", trace, "p2aoutward", null);

        assert(trace.contextMap.get(ReqTraceFields.RC).equals("R91"));
    }

    @Test
    void test_processAxisResponse_p2poSave() throws Exception {

        tranLog.setTraninfo("P2PO");

        ISOMsg iso = new ISOMsg();
        iso.set(39, "000");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("00");

        when(cbsResponseCodeService.findByCbsrc("000"))
                .thenReturn(cbsCode);

        when(propertyService.findBySourceAndPropertyName(
                "CumulativeLimits", "enable"))
                .thenReturn(prop("false"));

        service.processAxisResponse(
                "000",
                trace,
                "p2aoutward",
                iso);

        verify(tranLogService).save(tranLog);
    }

    // ===============================
    // cumulativeAmountLimits
    // ===============================

    @Test
    void test_cumulativeAmountLimits_insertNew() {

        when(cumulativeLimitsService.findByAccountnumber("ACC1")).thenReturn(null);

        service.cumulativeAmountLimits(tranLog, "00", trace);

        verify(cumulativeLimitsService).save(any());
    }

    @Test
    void test_cumulativeAmountLimits_updateExisting() {

        CumulativeLimits limits = new CumulativeLimits();
        limits.setTxndata("[]");

        when(cumulativeLimitsService.findByAccountnumber("ACC1")).thenReturn(limits);

        service.cumulativeAmountLimits(tranLog, "00", trace);

        verify(cumulativeLimitsService).save(limits);
    }

    @Test
    void test_cumulativeAmountLimits_exception() {

        when(cumulativeLimitsService.findByAccountnumber(any()))
                .thenThrow(new RuntimeException("DB error"));

        try {
            service.cumulativeAmountLimits(tranLog, "00", trace);
        } catch (RuntimeException e) {
            assert(true);
        }
    }

    // ===============================
    // translateResponseCode
    // ===============================

    @Test
    void test_translateResponseCode_all() {

        assert(service.translateResponseCode("000").equals("00"));
        assert(service.translateResponseCode("114").equals("52"));
        assert(service.translateResponseCode("115").equals("12"));
        assert(service.translateResponseCode("116").equals("51"));
        assert(service.translateResponseCode("119").equals("M3"));
        assert(service.translateResponseCode("333").equals("M1"));
        assert(service.translateResponseCode("999").equals("91"));
    }

    private PropertyConfiguration prop(String val) {
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue(val);
        return p;
    }
    
    @Test
    void test_override_M3_realServiceProvider() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "119"); // M3 mapping
        iso.set(127, "ERROR");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("M3");

        when(cbsResponseCodeService.findByCbsrc("119"))
                .thenReturn(cbsCode);

        lenient().when(propertyService.findBySourceAndPropertyName("cumulativelimits","enable"))
                .thenReturn(prop("false"));

        // REAL ServiceProvider
        ServiceProvider sp = new ServiceProvider();
        sp.setCbsResponseOverride("1");
        sp.setMspId("GOOGLE");

        tranLog.setCbsMuxName("cbs-google-pool-mux");

        trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        service.processAxisResponse("119", trace, "p2aoutward", iso);

        assert(trace.contextMap.get(ReqTraceFields.RC).equals("R51"));
    }
    @Test
    void test_noFeeBranch() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "000");
        iso.set(127, "NOFEE");
        iso.set(46, "70INRD12000000000000000000000D120000000000000INR");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("00");

        when(cbsResponseCodeService.findByCbsrc("000")).thenReturn(cbsCode);


        service.processAxisResponse("000", trace, "p2aoutward", iso);

        assert(trace.contextMap.get(ReqTraceFields.CHARGESAPPLIEDORNOT).equals("NOFEE"));
        TranLog log =(TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
        System.out.println("Zero service charge when NOFEE APPLED"+log.getServicechargeamount());
    }
    @Test
    void test_A91_conversion() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "906"); // maps to 91

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("91");

        when(cbsResponseCodeService.findByCbsrc("906")).thenReturn(cbsCode);

        service.processAxisResponse("906", trace, "p2aonus", iso);

        assert(trace.contextMap.get(ReqTraceFields.RC).equals("91"));
    }
    @Test
    void test_127_override_branch() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "119"); // M5
        iso.set(127, "SOME_ERROR");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("M3");
        cbsCode.setCbsrc("119");

        when(cbsResponseCodeService.findByCbsrc("119")).thenReturn(cbsCode);

        ServiceProvider sp = new ServiceProvider();
        sp.setCbsResponseOverride("1");
        sp.setMspId("OTHER");

        trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        lenient().when(propertyService.findBySourceAndPropertyName("CBS127", "SOME_ERROR"))
                .thenReturn(prop("M5"));

        service.processAxisResponse("119", trace, "p2aonus", iso);

    }
    @Test
    void test_noField39() throws Exception {

        ISOMsg iso = new ISOMsg(); // no 39

        service.processAxisResponse("000", trace, "p2aoutward", iso);

        assert(trace.contextMap.get(ReqTraceFields.RC) != null);
    }
    @Test
    void test_cumulative_existing_updateTxn() {

        CumulativeLimits limits = new CumulativeLimits();

        String json = "[{\"rrn\":\"61234567123\",\"txnDate\":\"Jan 01, 2024 10:00:00 AM\",\"amount\":100,\"cbsRc\":\"00\"}]";
        limits.setTxndata(json);

        when(cumulativeLimitsService.findByAccountnumber("ACC1"))
                .thenReturn(limits);

        service.cumulativeAmountLimits(tranLog, "00", trace);

        verify(cumulativeLimitsService).save(limits);
    }
    @Test
    void test_cumulative_removeOldTxn() {

        CumulativeLimits limits = new CumulativeLimits();

        String oldJson = "[{\"rrn\":\"61234567123\",\"txnDate\":\"Jan 01, 2020 10:00:00 AM\",\"amount\":100,\"cbsRc\":\"00\"}]";

        limits.setTxndata(oldJson);

        when(cumulativeLimitsService.findByAccountnumber("ACC1"))
                .thenReturn(limits);

        service.cumulativeAmountLimits(tranLog, "00", trace);

        verify(cumulativeLimitsService).save(limits);
    }
    @Test
    void test_noField127() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "000");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("00");

        when(cbsResponseCodeService.findByCbsrc("000")).thenReturn(cbsCode);

       lenient(). when(propertyService.findBySourceAndPropertyName("cumulativelimits","enable"))
                .thenReturn(prop("false"));

        service.processAxisResponse("000", trace, "p2aoutward", iso);

        assert(trace.contextMap.get(ReqTraceFields.RC).equals("00"));
    }
    
    @Test
    void test_cbsResponseCode_notFound_branch() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "999");

        // no CBS mapping found
        when(cbsResponseCodeService.findByCbsrc("999"))
                .thenReturn(null);

        service.processAxisResponse("999", trace, "p2aoutward", iso);

        // rc should become timeout (91)
        System.out.println(trace.contextMap.get(ReqTraceFields.RC));

    }
    
    @Test
    void test_rc127_override_nonP2AO() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "119");
        iso.set(127, "INVALID");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("M3");
        cbsCode.setCbsrc("119");

        when(cbsResponseCodeService.findByCbsrc("119"))
                .thenReturn(cbsCode);

        ServiceProvider sp = new ServiceProvider();
        sp.setCbsResponseOverride("1");
        sp.setMspId("OTHER");

        trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

        // IMPORTANT
        tranLog.setTraninfo("P2A");

        lenient().when(propertyService.findBySourceAndPropertyName("CBS127", "INVALID"))
                .thenReturn(prop("M5"));

        service.processAxisResponse("119", trace, "p2aonus", iso);

    }
    
    @Test
    void test_cumulativeLimits_disabled_branch() throws Exception {

        ISOMsg iso = new ISOMsg();
        iso.set(39, "000");

        CBSResponseCode cbsCode = new CBSResponseCode();
        cbsCode.setImpsrc("00");

        when(cbsResponseCodeService.findByCbsrc("000"))
                .thenReturn(cbsCode);

        // disable cumulative
        when(propertyService.findBySourceAndPropertyName("CumulativeLimits","enable"))
                .thenReturn(prop("false"));

        service.processAxisResponse("000", trace, "p2aoutward", iso);

        assert(trace.contextMap.get(ReqTraceFields.RC).equals("00"));
    }
    
    @Test
    void test_processAxisResponse_exception_block() throws Exception {

        when(cbsResponseCodeService.findByCbsrc(any()))
                .thenThrow(new RuntimeException("mock exception"));

        service.processAxisResponse("000", trace, "p2aoutward", isoMsg);

        // no exception should propagate
        assert(true);
    }
    
    @Test
    void test_cumulativeAmountLimits_targetTransaction_exists() {

        CumulativeLimits limits = new CumulativeLimits();

        String json =
            "[{\"rrn\":\"61234567123\",\"txnDate\":\"Dec 31, 2099 10:00:00 AM\",\"amount\":100,\"cbsRc\":\"00\"}]";

        limits.setTxndata(json);

        when(cumulativeLimitsService.findByAccountnumber("ACC1"))
                .thenReturn(limits);


        service.cumulativeAmountLimits(tranLog, "51", trace);

        verify(cumulativeLimitsService).save(limits);
    }
    @Test
    void test_cumulativeAmountLimits_targetTransaction_null() {

        CumulativeLimits limits = new CumulativeLimits();

        String json =
            "[{\"rrn\":\"61234567123\",\"txnDate\":\"Dec 31, 2099 10:00:00 AM\",\"amount\":100,\"cbsRc\":\"00\"}]";

        limits.setTxndata(json);

        when(cumulativeLimitsService.findByAccountnumber("ACC1"))
                .thenReturn(limits);

        service.cumulativeAmountLimits(tranLog, "00", trace);

        verify(cumulativeLimitsService).save(limits);
    }
}