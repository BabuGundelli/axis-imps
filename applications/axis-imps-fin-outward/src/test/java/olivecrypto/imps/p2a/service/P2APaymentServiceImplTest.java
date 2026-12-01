package olivecrypto.imps.p2a.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import olivecrypto.imps.account.enquiry.RemitterAccountEnquiryService;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconOutwardpostingService;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AccountBasedSelector;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class P2APaymentServiceImplTest {

	@Mock FalconOutwardpostingService falconOutwardpostingService;
	@Mock RemitterAccountEnquiryService remitterAccEnquiryService;
	@Mock P2AOffUsTxnService p2aOffUsTxnService;
	@Mock AccountBasedSelector accountBasedSelector;
	@Mock AxisHandler axisHandler;
	@Mock TranLogService tranLogService;
	@Mock(answer = Answers.RETURNS_DEEP_STUBS) PropertyService propertyService;
	@Mock GetServiceCharge getServiceCharge;
	@Mock AxisOnusGroupService axisOnusGroupService;
	@Mock FalconVerificationService falconVerificationService;
	@Mock TranLog tranLog;
	@Mock ServiceProvider serviceProvider;

	P2APaymentServiceImpl service;
	P2AOutwardRequest req;
	IMPSReqTrace trace;

	@BeforeEach
	void setUp() {
		service = spy(new P2APaymentServiceImpl(falconOutwardpostingService, remitterAccEnquiryService,
				p2aOffUsTxnService, accountBasedSelector, axisHandler, tranLogService, propertyService,
				getServiceCharge, axisOnusGroupService, falconVerificationService));

		trace = mock(IMPSReqTrace.class);
		trace.contextMap = new HashMap<>();
		trace.apiName = "P2AREQPAY";
		trace.txnId = "TXN1";
		req = new P2AOutwardRequest();
		req.reqTrace = trace;

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, serviceProvider);
		trace.contextMap.put("ONUSOFFUS", "OFFUS");

		when(falconVerificationService.falconVerification(trace)).thenReturn(true);
		when(tranLog.getRemittoraccountnumber()).thenReturn("ACC123");
		when(tranLog.getMspId()).thenReturn("MSP1");
		when(tranLog.getRrn()).thenReturn("RRN1");
		when(serviceProvider.getOfficeAccount()).thenReturn("ACC123,ACC456");
		lenient().when(propertyService.findBySourceAndPropertyName("outward.offus", "block.nameenquiry.msp.ids")
				.getPropertyValue()).thenReturn("GPENNY,FREECHARGE");
		lenient().when(propertyService.findBySourceAndPropertyName("outward.onus", "block.nameenquiry.msp.ids")
				.getPropertyValue()).thenReturn("MILMA,GPENNY");
	}

	// ------------------------- processP2APayment -------------------------

	@Test
	void falconVerificationFails_stopsProcessing() {
		when(falconVerificationService.falconVerification(trace)).thenReturn(false);

		service.processP2APayment(req);

		verify(trace, never()).addNewEntry("FALCON_VER_COMPLETED");
		verify(getServiceCharge, never()).getServiceCharge(any());
		verify(p2aOffUsTxnService, never()).processP2AOffUsTxn(any(), any());
		verify(accountBasedSelector, never()).accountBasedSelector(any(), any());
	}

	@Test
	void offUs_accountInOfficeAccounts_skipsEnquiryAndProcessesOffUs() throws IOException, Exception {
		service.processP2APayment(req);

		verify(trace).addNewEntry("FALCON_VER_COMPLETED");
		verify(remitterAccEnquiryService, never()).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
		verify(getServiceCharge).getServiceCharge(trace);
		verify(p2aOffUsTxnService).processP2AOffUsTxn(any(), any(NameEnqSchema.class));
		verify(accountBasedSelector, never()).accountBasedSelector(any(), any());
	}

	@Test
	void onUs_accountInOfficeAccounts_processesThroughAccountBasedSelector() {
		trace.contextMap.put("ONUSOFFUS", "ONUS");

		service.processP2APayment(req);

		verify(getServiceCharge).getServiceCharge(trace);
		verify(accountBasedSelector).accountBasedSelector(any(), any(NameEnqSchema.class));
		verify(p2aOffUsTxnService, never()).processP2AOffUsTxn(any(), any());
	}

	@Test
	void accountNotInOfficeAccounts_doesNameEnquiryAndReturns() throws IOException, Exception {
		when(serviceProvider.getOfficeAccount()).thenReturn("OTHER1,OTHER2");

		service.processP2APayment(req);

		verify(remitterAccEnquiryService).getByCustNameSchemaByAccountNumber(
				any(), org.mockito.ArgumentMatchers.eq("ACC123"), org.mockito.ArgumentMatchers.eq("RRN1"),
				any(NameEnqSchema.class));
		verify(getServiceCharge, never()).getServiceCharge(any());
		verify(p2aOffUsTxnService, never()).processP2AOffUsTxn(any(), any());
		verify(accountBasedSelector, never()).accountBasedSelector(any(), any());
	}

	@Test
	void mspIdInBlockList_skipsNameEnquiryAndContinues() throws IOException, Exception {
		when(tranLog.getMspId()).thenReturn("GPENNY");
		when(serviceProvider.getOfficeAccount()).thenReturn("OTHER1");

		service.processP2APayment(req);

		verify(remitterAccEnquiryService, never()).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
		verify(getServiceCharge).getServiceCharge(trace);
		verify(p2aOffUsTxnService).processP2AOffUsTxn(any(), any());
	}

	@Test
	void mspIdNull_defaultsToAxisAndSkipsEnquiryWhenAxisBlocked() throws IOException, Exception {
		when(tranLog.getMspId()).thenReturn(null);
		when(propertyService.findBySourceAndPropertyName("outward.offus", "block.nameenquiry.msp.ids")
				.getPropertyValue()).thenReturn("GPENNY,AXIS");
		when(serviceProvider.getOfficeAccount()).thenReturn("OTHER1");

		service.processP2APayment(req);

		verify(remitterAccEnquiryService, never()).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
		verify(p2aOffUsTxnService).processP2AOffUsTxn(any(), any());
	}

	@Test
	void mspIdNull_axisNotBlocked_doesNameEnquiryWhenAccountNotOffice() throws IOException, Exception {
		when(tranLog.getMspId()).thenReturn(null);
		when(serviceProvider.getOfficeAccount()).thenReturn("OTHER1");

		service.processP2APayment(req);

		verify(remitterAccEnquiryService).getByCustNameSchemaByAccountNumber(any(), anyString(), anyString(), any());
		verify(p2aOffUsTxnService, never()).processP2AOffUsTxn(any(), any());
	}

	@Test
	void accountNull_skipsEnquiryAndContinuesToProcessing() throws IOException, Exception {
		when(tranLog.getRemittoraccountnumber()).thenReturn(null);

		service.processP2APayment(req);

		verify(remitterAccEnquiryService, never()).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
		verify(getServiceCharge).getServiceCharge(trace);
		verify(p2aOffUsTxnService).processP2AOffUsTxn(any(), any());
	}

	@Test
	void serviceProviderMissing_resultsInSystemMalfunction() {
		trace.contextMap.remove(ReqTraceFields.SERVICEPROVIDER); // NPE on sp.getOfficeAccount()
		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());

		service.processP2APayment(req);

		verify(service).publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		verify(p2aOffUsTxnService, never()).processP2AOffUsTxn(any(), any());
	}


	@Test
	void unexpectedException_publishesSystemMalfunction() {
		doThrow(new RuntimeException("boom")).when(p2aOffUsTxnService).processP2AOffUsTxn(any(), any());
		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());

		service.processP2APayment(req);

		verify(service).publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
	}

	@Test
	void falconThrows_publishesSystemMalfunction() {
		when(falconVerificationService.falconVerification(trace)).thenThrow(new RuntimeException("falcon down"));
		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());

		service.processP2APayment(req);

		verify(service).publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
	}

	// ------------------------- getNamingEnquiryMspids -------------------------

	@Test
	void getNamingEnquiryMspids_onus_readsOnusProperty() {
		assertEquals("MILMA,GPENNY", service.getNamingEnquiryMspids("ONUS"));
	}

	@Test
	void getNamingEnquiryMspids_offus_readsOffusProperty() {
		assertEquals("GPENNY,FREECHARGE", service.getNamingEnquiryMspids("OFFUS"));
	}

	@Test
	void getNamingEnquiryMspids_nullValue_fallsToOffus() {
		assertEquals("GPENNY,FREECHARGE", service.getNamingEnquiryMspids(null));
	}
}