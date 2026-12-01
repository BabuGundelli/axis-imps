package olivecrypto.imps.checkstatus.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.jpos.iso.*;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.mockito.MockedStatic;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CycleWiseTimeMappingService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CycleWiseTimeMapping;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.util.ReconCycleUtil;
import olivecrypto.imps.util.ReqTraceFields;

class P2AChkStatusHandlerServiceimplTest {

	 @InjectMocks
	    private P2AChkStatusHandlerServiceimpl service;

	    @Mock
	    private CycleWiseTimeMappingService cycleWiseTimeMappingService;
	    @Mock
	    private PrepareAndSendCheckStatusReq prepareAndSendCheckStatusReq;
	    @Mock
	    private TranLogService tranLogService;
	    @Mock
	    private PropertyService propertyService;
	    @Mock
	    private AxisHandler axisHandler;
	    @Mock
	    private MUX mux;

	    private P2ACheckStatus req;
	    private TranLog tranLog;

	    @BeforeEach
	    void init() {
	        MockitoAnnotations.openMocks(this);

	        req = new P2ACheckStatus();
	        req.reqTrace = new IMPSReqTrace();
	        req.reqTrace.contextMap = new HashMap<>();
	        req.reqTrace.txnId = "TXN1";
	        req.reqTrace.apiName = "CHKSTATUS";

	        tranLog = new TranLog();
	        tranLog.setTxndate(new Date());
	        tranLog.setTraninfo("P2A");

	        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
	    }

	    /* ---------------------------------------------------
	       ONUS FLOW
	    --------------------------------------------------- */

	    @Test
	    void testOnusReconAlreadyPresent() {
	        tranLog.setReconResponseCode("000");
	        tranLog.setReconResponseMessage("SUCCESS");

	        service.processP2ACheckStatusReq(req);
	    }

	    @Test
	    void testOnusDateInvalid() {

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.DATE, -5);
	        tranLog.setTxndate(cal.getTime());

	        service.processP2ACheckStatusReq(req);
	    }

	    @Test
	    void testOnusDoCbsEnquirySuccess() throws Exception {

	        ISOMsg request = mock(ISOMsg.class);
	        ISOMsg response = mock(ISOMsg.class);

	        when(axisHandler.prepareEnquiryRequest(any())).thenReturn(request);
	        when(axisHandler.getCbsDetailsDetails(any())).thenReturn("127:9000");

	        when(response.getString(39)).thenReturn("000");

	        mockProperty("CBS_MUX","target_mux","MUX1");
	        mockProperty("CBS_MUX","cbs_timeout","5000");

	        try(MockedStatic<QMUX> mocked = mockStatic(QMUX.class)){

	            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

	            ArgumentCaptor<ISOResponseListener> captor =
	                    ArgumentCaptor.forClass(ISOResponseListener.class);

	            service.processP2ACheckStatusReq(req);

	            verify(mux).request(eq(request), eq(5000L), captor.capture(), eq(request));

	            ISOResponseListener listener = captor.getValue();

	            listener.responseReceived(response,null);

	            verify(tranLogService).save(any());
	        }
	    }

	    @Test
	    void testOnusCbsExpired() throws Exception {

	        ISOMsg request = mock(ISOMsg.class);

	        when(axisHandler.prepareEnquiryRequest(any())).thenReturn(request);

	        mockProperty("CBS_MUX","target_mux","MUX1");
	        mockProperty("CBS_MUX","cbs_timeout","5000");

	        try(MockedStatic<QMUX> mocked = mockStatic(QMUX.class)){

	            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

	            ArgumentCaptor<ISOResponseListener> captor =
	                    ArgumentCaptor.forClass(ISOResponseListener.class);

	            service.processP2ACheckStatusReq(req);

	            verify(mux).request(eq(request), eq(5000L), captor.capture(), eq(request));

	            captor.getValue().expired(null);
	        }
	    }

	    @Test
	    void testOnusIsoException() throws Exception {

	        when(axisHandler.prepareEnquiryRequest(any())).thenThrow(new ISOException());
	        PropertyConfiguration p= new PropertyConfiguration();
	        p.setPropertyValue("13423");
			when(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout")).thenReturn(p);

	        mockProperty("CBS_MUX","target_mux","MUX1");

	        ReflectionTestUtils.invokeMethod(service,"doCbsEnquiry",req);
	    }

	    /* ---------------------------------------------------
	       OFFUS FLOW
	    --------------------------------------------------- */

	    @Test
	    void testOffusAuxrcNotApproved() {

	        tranLog.setTraninfo("P2AO");
	        tranLog.setAuxrc("999");

	        service.processP2ACheckStatusReq(req);
	    }

	    @Test
	    void testOffusLessThan3Minutes() {

	        tranLog.setTraninfo("P2AO");
	        tranLog.setAuxrc("000");
	        tranLog.setTxndate(new Date());

	        service.processP2ACheckStatusReq(req);
	    }

	    @Test
	    void testOffusSlabNotSelected() {

	        tranLog.setTraninfo("P2AO");
	        tranLog.setAuxrc("000");

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.MINUTE,-10);
	        tranLog.setTxndate(cal.getTime());

	        when(cycleWiseTimeMappingService.findAll()).thenReturn(Collections.emptyList());

	        service.processP2ACheckStatusReq(req);
	    }

	    @Test
	    void testOffusCycleExpired() {

	        tranLog.setTraninfo("P2AO");
	        tranLog.setAuxrc("000");

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.MINUTE,-10);
	        tranLog.setTxndate(cal.getTime());

	        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

	        when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));
	        when(cycle.getFrom()).thenReturn("00:00");
	        when(cycle.getTo()).thenReturn("00:01");

	        service.processP2ACheckStatusReq(req);
	    }

	    @Test
	    void testOffusAccountTypeValidationEnabled() {

	        tranLog.setTraninfo("P2AO");
	        tranLog.setAuxrc("000");

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.MINUTE,-10);
	        tranLog.setTxndate(cal.getTime());
	        tranLog.setRemitteracctype("SB");

	        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

	        when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));
	        when(cycle.getFrom()).thenReturn("00:00");
	        when(cycle.getTo()).thenReturn("23:59");

	        PropertyConfiguration prop = new PropertyConfiguration();
	        prop.setPropertyValue("true");

	        when(propertyService.find("account.type.validations.enable","outward")).thenReturn(prop);

	        service.processP2ACheckStatusReq(req);

	    }

	    @Test
	    void testOffusExceptionBlock() {

	        tranLog.setTraninfo("P2AO");
	        tranLog.setAuxrc("000");

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.MINUTE,-10);
	        tranLog.setTxndate(cal.getTime());

	        when(cycleWiseTimeMappingService.findAll()).thenThrow(new RuntimeException());

	        service.processP2ACheckStatusReq(req);
	    }

	    /* ---------------------------------------------------
	       CBS RESPONSE PROCESSING
	    --------------------------------------------------- */

	    @Test
	    void testProcessCbsResponse119() {

	        ISOMsg res = mock(ISOMsg.class);

	        when(res.getString(39)).thenReturn("119");

	        ReflectionTestUtils.invokeMethod(service,
	                "processCbsCheckstatusResponse",req,res);

	        verify(tranLogService).save(any());
	    }

	    @Test
	    void testProcessCbsResponseOtherRc() {

	        ISOMsg res = mock(ISOMsg.class);

	        when(res.getString(39)).thenReturn("999");

	        ReflectionTestUtils.invokeMethod(service,
	                "processCbsCheckstatusResponse",req,res);

	        verify(tranLogService).save(any());
	    }

	    @Test
	    void testProcessCbsResponseNull() {

	        ReflectionTestUtils.invokeMethod(service,
	                "processCbsCheckstatusResponse",req,null);
	    }

	    /* ---------------------------------------------------
	       PROPERTY HELPER
	    --------------------------------------------------- */

    /**
     * Utility to mock PropertyService
     */
    private void mockProperty(String source, String name, String value) {

        olivecrypto.imps.domain.PropertyConfiguration p =
                new olivecrypto.imps.domain.PropertyConfiguration();

        p.setPropertyValue(value);

        when(propertyService.findBySourceAndPropertyName(source, name))
                .thenReturn(p);
    }
    
    @Test
    void testOffusCycleSelectedAndSendRequest() {

        tranLog.setTraninfo("P2AO");
        tranLog.setAuxrc("000");
        tranLog.setRemitteracctype("SB");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, -10);
        Date txnDate = cal.getTime();
        tranLog.setTxndate(txnDate);

        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

        when(cycle.getFrom()).thenReturn("00:00");
        when(cycle.getTo()).thenReturn("23:59");
        when(cycle.getDatefrom()).thenReturn(0);
        when(cycle.getDateto()).thenReturn(0);
        when(cycle.getCycle()).thenReturn("CYCLE1");

        when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));

        Date fromDate = new Date(txnDate.getTime() - 60000);
        Date toDate = new Date(txnDate.getTime() + 60000);

        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue("true");

        when(propertyService.find("account.type.validations.enable","outward")).thenReturn(p);

        try (MockedStatic<ReconCycleUtil> mocked = mockStatic(ReconCycleUtil.class)) {

            mocked.when(() -> ReconCycleUtil.getFinalReconDate(any(), anyString(), anyInt()))
                    .thenReturn(fromDate)
                    .thenReturn(toDate);

            service.processP2ACheckStatusReq(req);

        }
    }
    
    @Test
    void testOffusCycleExpiredBranch() {

        tranLog.setTraninfo("P2AO");
        tranLog.setAuxrc("000");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, -10);
        Date txnDate = cal.getTime();
        tranLog.setTxndate(txnDate);

        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

        when(cycle.getFrom()).thenReturn("00:00");
        when(cycle.getTo()).thenReturn("23:59");
        when(cycle.getDatefrom()).thenReturn(0);
        when(cycle.getDateto()).thenReturn(0);
        when(cycle.getCycle()).thenReturn("CYCLE1");

        when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));

        Date fromDate = new Date(txnDate.getTime() - 60000);
        Date toDate = new Date(System.currentTimeMillis() - 60000); // expired

        try (MockedStatic<ReconCycleUtil> mocked = mockStatic(ReconCycleUtil.class)) {

            mocked.when(() -> ReconCycleUtil.getFinalReconDate(any(), anyString(), anyInt()))
                    .thenReturn(fromDate)
                    .thenReturn(toDate);

            service.processP2ACheckStatusReq(req);
        }
    }
    


@Test
void testOffusCycleSelectedAndSendRequest2() {

	tranLog.setTraninfo("P2AO");
	tranLog.setAuxrc("000");
	tranLog.setRemitteracctype("SB");

	Calendar cal = Calendar.getInstance();
	cal.add(Calendar.MINUTE, -10);
	Date txnDate = cal.getTime();

	tranLog.setTxndate(txnDate);

	CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

	when(cycle.getFrom()).thenReturn("00:00");
	when(cycle.getTo()).thenReturn("23:59");
	when(cycle.getDatefrom()).thenReturn(0);
	when(cycle.getDateto()).thenReturn(0);
	when(cycle.getCycle()).thenReturn("CYCLE1");

	when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));

	// fromDate must be before transaction date
	Date fromDate = new Date(txnDate.getTime() - 60000);

	// toDate must be after current date
	Calendar futureCal = Calendar.getInstance();
	futureCal.add(Calendar.HOUR, 1);
	Date toDate = futureCal.getTime();

	PropertyConfiguration p = new PropertyConfiguration();
	p.setPropertyValue("true");

	when(propertyService.find("account.type.validations.enable", "outward.fin")).thenReturn(p);

	try (MockedStatic<ReconCycleUtil> mocked = mockStatic(ReconCycleUtil.class)) {

		mocked.when(() -> ReconCycleUtil.getFinalReconDate(any(), anyString(), anyInt())).thenReturn(fromDate)
				.thenReturn(toDate);

		service.processP2ACheckStatusReq(req);

		// Verify request preparation is invoked
		verify(prepareAndSendCheckStatusReq, times(1)).prepareAndSendCheckStatusReq(req.reqTrace);
	}
}

    @Test
    void testAccountTypeValidationDisabled() {

        tranLog.setTraninfo("P2AO");
        tranLog.setAuxrc("000");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, -10);
        Date txnDate = cal.getTime();
        tranLog.setTxndate(txnDate);

        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

        when(cycle.getFrom()).thenReturn("10.30.45.000000000 AM");
        when(cycle.getTo()).thenReturn("11.30.45.000000000 PM");
        when(cycle.getDatefrom()).thenReturn(0);
        when(cycle.getDateto()).thenReturn(0);
        when(cycle.getCycle()).thenReturn("CYCLE1");

        when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));

        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue("false");

        when(propertyService.find("account.type.validations.enable","outward")).thenReturn(p);

        Date fromDate = new Date(txnDate.getTime() - 60000);
        Date toDate = new Date(txnDate.getTime() + 60000);

        try (MockedStatic<ReconCycleUtil> mocked = mockStatic(ReconCycleUtil.class)) {

            mocked.when(() -> ReconCycleUtil.getFinalReconDate(any(), anyString(), anyInt()))
                    .thenReturn(fromDate)
                    .thenReturn(toDate);

            service.processP2ACheckStatusReq(req);
        }
    }
    
    @Test
    void testOffusReconCycleCoverage() throws Exception {

        tranLog.setTraninfo("P2AO");
        tranLog.setAuxrc("000");
        tranLog.setRemitteracctype("SB");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, -10);
        tranLog.setTxndate(cal.getTime());

        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

        when(cycle.getFrom()).thenReturn("10.30.45.000000000 AM");
        when(cycle.getTo()).thenReturn("11.30.45.000000000 PM");
        when(cycle.getDatefrom()).thenReturn(0);
        when(cycle.getDateto()).thenReturn(0);
        when(cycle.getCycle()).thenReturn("CYCLE1");

        when(cycleWiseTimeMappingService.findAll())
                .thenReturn(List.of(cycle));

        PropertyConfiguration prop = new PropertyConfiguration();
        prop.setPropertyValue("true");

        when(propertyService.find("account.type.validations.enable","outward"))
                .thenReturn(prop);

        service.processP2ACheckStatusReq(req);

    }
    @Test
    void testOffusReconAlreadyPresent() {

        tranLog.setTraninfo("P2AO");
        tranLog.setAuxrc("000");
        tranLog.setReconResponseCode("000");

        service.processP2ACheckStatusReq(req);
    }
}