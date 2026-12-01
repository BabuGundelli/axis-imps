package olivecrypto.imps.checkstatus.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.jpos.iso.*;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.mockito.MockedStatic;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.*;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.*;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.util.*;

class P2PChkStatusHandlerServiceImplTest {

    @InjectMocks
    private P2PChkStatusHandlerServiceImpl service;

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

    private P2PCheckStatus req;
    private TranLog tranLog;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

        req = new P2PCheckStatus();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.txnId = "TXN1";
        req.reqTrace.apiName = "CHKSTATUS";

        tranLog = new TranLog();
        tranLog.setTxndate(new Date());
        tranLog.setTraninfo("P2P");

        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        PropertyConfiguration  p = new PropertyConfiguration();
        p.setPropertyValue("132");
        lenient().when(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout")).thenReturn(p);
        PropertyConfiguration  p2 = new PropertyConfiguration();
        p2.setPropertyValue("MUX1");
        lenient().when(propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux")).thenReturn(p2);

    }

    /* ================= ONUS FLOW ================= */

    @Test
    void testOnusReconAlreadyPresent() {

        tranLog.setReconResponseCode("000");
        tranLog.setReconResponseMessage("SUCCESS");

        service.processP2PCheckStatusReq(req);
    }

    @Test
    void testOnusInvalidDate() {

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE,-5);
        tranLog.setTxndate(cal.getTime());

        service.processP2PCheckStatusReq(req);
    }

    @Test
    void testOnusCBSResponseSuccess() throws Exception {

        ISOMsg request = mock(ISOMsg.class);
        ISOMsg response = mock(ISOMsg.class);

        when(axisHandler.prepareEnquiryRequest(any())).thenReturn(request);
        when(axisHandler.getCbsDetailsDetails(any())).thenReturn("127:9000");

        when(response.getString(39)).thenReturn("000");

        mockProperty("CBS_MUX","target_mux","MUX1");
        mockProperty("CBS_MUX","cbs_timeout","5000");

        try(MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processP2PCheckStatusReq(req);

            verify(mux).request(eq(request),eq(5000L),captor.capture(),eq(request));

            ISOResponseListener listener = captor.getValue();

            listener.responseReceived(response,null);

            verify(tranLogService).save(any());
        }
    }

    @Test
    void testOnusCBSExpired() throws Exception {

        ISOMsg request = mock(ISOMsg.class);

        when(axisHandler.prepareEnquiryRequest(any())).thenReturn(request);

        mockProperty("CBS_MUX","target_mux","MUX1");
        mockProperty("CBS_MUX","cbs_timeout","5000");

        try(MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processP2PCheckStatusReq(req);

            verify(mux).request(eq(request),eq(5000L),captor.capture(),eq(request));

            captor.getValue().expired(null);
        }
    }

    /* ================= OFFUS FLOW ================= */

    @Test
    void testOffusAuxrcNotApproved() {

        tranLog.setAuxrc("999");

        service.processP2PCheckStatusReq(req);
    }

    @Test
    void testOffusLessThan3Minutes() {

        tranLog.setAuxrc("000");
        tranLog.setTxndate(new Date());

        service.processP2PCheckStatusReq(req);
    }

    @Test
    void testOffusSlabSelectedSendRequest() throws Exception {

        tranLog.setAuxrc("000");
        tranLog.setRemitteracctype("SB");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE,-10);
        Date txnDate = cal.getTime();
        tranLog.setTxndate(txnDate);

        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

        when(cycle.getFrom()).thenReturn("10.30.45.000000000 AM");
        when(cycle.getTo()).thenReturn("11.30.45.000000000 PM");
        when(cycle.getDatefrom()).thenReturn(0);
        when(cycle.getDateto()).thenReturn(0);
        when(cycle.getCycle()).thenReturn("CYCLE1");

        when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));

        PropertyConfiguration prop = new PropertyConfiguration();
        prop.setPropertyValue("true");

        when(propertyService.find("account.type.validations.enable","outward"))
                .thenReturn(prop);

        try(MockedStatic<ReconCycleUtil> mocked = mockStatic(ReconCycleUtil.class)) {

            Date fromDate = new Date(txnDate.getTime()-60000);
            Date toDate = new Date(txnDate.getTime()+60000);

            mocked.when(() -> ReconCycleUtil.getFinalReconDate(any(),anyString(),anyInt()))
                    .thenReturn(fromDate)
                    .thenReturn(toDate);

            service.processP2PCheckStatusReq(req);

        }
    }

    @Test
    void testOffusCycleExpired() throws Exception {

        tranLog.setAuxrc("000");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE,-10);
        Date txnDate = cal.getTime();
        tranLog.setTxndate(txnDate);

        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

        when(cycle.getFrom()).thenReturn("10.30.45.000000000 AM");
        when(cycle.getTo()).thenReturn("11.30.45.000000000 PM");
        when(cycle.getDatefrom()).thenReturn(0);
        when(cycle.getDateto()).thenReturn(0);

        when(cycleWiseTimeMappingService.findAll()).thenReturn(List.of(cycle));

        try(MockedStatic<ReconCycleUtil> mocked = mockStatic(ReconCycleUtil.class)) {

            Date fromDate = new Date(txnDate.getTime()-60000);
            Date toDate = new Date(System.currentTimeMillis()-60000);

            mocked.when(() -> ReconCycleUtil.getFinalReconDate(any(),anyString(),anyInt()))
                    .thenReturn(fromDate)
                    .thenReturn(toDate);

            service.processP2PCheckStatusReq(req);
        }
    }

    @Test
    void testOffusFlowFullCoverage() throws Exception {

        P2PCheckStatus req = new P2PCheckStatus();
        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.txnId = "123";
        trace.apiName = "CHK_STATUS";
        req.reqTrace = trace;

        TranLog tranLog = new TranLog();
        tranLog.setTraninfo("OTHER"); // NOT P2P -> OFFUS
        tranLog.setAuxrc("000");      // approved
        tranLog.setReconResponseCode(null);
        tranLog.setReconResponseMessage(null);
        tranLog.setRemitteracctype("SB");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, -10);   // >3 minutes condition
        tranLog.setTxndate(cal.getTime());

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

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

        service.processP2PCheckStatusReq(req);

    }
    
    @Test
    void testOffusFlowLessThan3Minutes() {

        tranLog.setTraninfo("OTHER");
        tranLog.setAuxrc("000");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, -1); // <3 minutes
        tranLog.setTxndate(cal.getTime());

        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        service.processP2PCheckStatusReq(req);

    }
    @Test
    void testOffusSlabNotSelected() throws Exception {

        tranLog.setTraninfo("OTHER");
        tranLog.setAuxrc("000");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, -10);
        tranLog.setTxndate(cal.getTime());

        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        when(cycleWiseTimeMappingService.findAll())
                .thenReturn(Collections.emptyList());

        service.processP2PCheckStatusReq(req);

    }
    
    @Test
    void testOffusCycleExpire2d() throws Exception {

        tranLog.setTraninfo("OTHER");
        tranLog.setAuxrc("000");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.HOUR, -5);
        tranLog.setTxndate(cal.getTime());

        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        CycleWiseTimeMapping cycle = mock(CycleWiseTimeMapping.class);

        when(cycle.getFrom()).thenReturn("01.00.00.000000000 AM");
        when(cycle.getTo()).thenReturn("02.00.00.000000000 AM");
        when(cycle.getDatefrom()).thenReturn(0);
        when(cycle.getDateto()).thenReturn(0);

        when(cycleWiseTimeMappingService.findAll())
                .thenReturn(List.of(cycle));

        service.processP2PCheckStatusReq(req);

    }
    @Test
    void testOffusExceptionBranch() {

        tranLog.setAuxrc("000");

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE,-10);
        tranLog.setTxndate(cal.getTime());

        when(cycleWiseTimeMappingService.findAll())
                .thenThrow(new RuntimeException());

        service.processP2PCheckStatusReq(req);
    }

    /* ================= CBS RESPONSE ================= */

    @Test
    void testCbsResponse119() {

        ISOMsg response = mock(ISOMsg.class);

        when(response.getString(39)).thenReturn("119");

        ReflectionTestUtils.invokeMethod(service,
                "processCbsCheckstatusResponse",req,response);

        verify(tranLogService).save(any());
    }

    @Test
    void testCbsResponseOtherRC() {

        ISOMsg response = mock(ISOMsg.class);

        when(response.getString(39)).thenReturn("999");

        ReflectionTestUtils.invokeMethod(service,
                "processCbsCheckstatusResponse",req,response);

        verify(tranLogService).save(any());
    }

    @Test
    void testCbsResponseNull() {

        ReflectionTestUtils.invokeMethod(service,
                "processCbsCheckstatusResponse",req,null);
    }

    /* ================= PROPERTY HELPER ================= */

    private void mockProperty(String source,String name,String value) {

        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue(value);

        when(propertyService.findBySourceAndPropertyName(source,name))
                .thenReturn(p);
    }

	@Test
	void testOffusCycleSelectedAndSendRequest() {

		tranLog.setTraninfo("P2PO");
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

			service.processP2PCheckStatusReq(req);

			// Verify request preparation is invoked
			verify(prepareAndSendCheckStatusReq, times(1)).prepareAndSendCheckStatusReq(req.reqTrace);
		}
	}

}