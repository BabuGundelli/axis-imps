
package olivecrypto.imps.eph.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.ProcessRequestToCbs;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.TestDataUtil;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class EphServiceTest {

	@Mock
	private ProcessRequestToCbs processRequestToCbs;

	@Mock
	private PrepareAndSendRespPayService prepareAndSendRespPayService;

	@Mock
	private SendResponseService sendResponseService;

	@Mock
	private RelianceEphVerificaitonService relianceEphVerificaitonService;

	@Mock
	private PropertyService propertyService;

	@Mock
	private ValidateMerchantDetailsService validateMerchantDetailsService;

	@InjectMocks
	private EphService ephService;

	private ReqPayData data;

	@BeforeEach
	void setup() {

		data = TestDataUtil.buildReqPayData("ds", "ifsc");

		data.impsReqTrace = new IMPSReqTrace();
		data.impsReqTrace.contextMap = new HashMap<>();
		data.impsReqTrace.txnId = "TXN123";
		data.impsReqTrace.apiName = "API_TEST";

		data.getTxn().setCustRef("RRN123");
		data.getPayee().setAcnum("ACC001");
	}

	// ---------------------------------------------------------
	// EPH response is null
	// ---------------------------------------------------------

	@Test
	void testEphResponseNull() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(data.impsReqTrace)).thenReturn(null);

		ephService.processEph(data);

		assertTrue(data.impsReqTrace.contextMap.containsKey(ReqTraceFields.PAYMENTSERVICETYPE));

		assertEquals(ReqTraceFields.EPH, data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(sendResponseService).sendResponseToNpci(data, ResultCode.INVALID_MAS, "EPH Verification Failed");

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(ReqPayData.class), any());
	}

	// ---------------------------------------------------------
	// EPH response failure
	// ---------------------------------------------------------

	@Test
	void testEphResponseFailure() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(data.impsReqTrace))
				.thenReturn(ResultCode.INVALID_MAS);

		ephService.processEph(data);

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(sendResponseService).sendResponseToNpci(data, ResultCode.INVALID_MAS, "EPH Verification Failed");

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(ReqPayData.class), any());
	}

	// ---------------------------------------------------------
	// EPH response success
	// ---------------------------------------------------------

	@Test
	void testEphResponseSuccess() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(data.impsReqTrace))
				.thenReturn(ResultCode.TXN_SUCESS);

		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, "POOL123");

		ephService.processEph(data);

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(relianceEphVerificaitonService).processRelianceEphVerification(data.impsReqTrace);

		verify(processRequestToCbs).processCreditRequestToCbs(data, "POOL123");

		verify(sendResponseService, never()).sendResponseToNpci(any(ReqPayData.class), any(), any());

		assertEquals(ReqTraceFields.EPH, data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));
	}

	// ---------------------------------------------------------
	// IMPSException catch block
	// ---------------------------------------------------------

	@Test
	void testIMPSException() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(data.impsReqTrace))
				.thenReturn(ResultCode.INVALID_MAS);

		ephService.processEph(data);

		verify(sendResponseService).sendResponseToNpci(data, ResultCode.INVALID_MAS, "EPH Verification Failed");

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(ReqPayData.class), any());
	}

	// ---------------------------------------------------------
	// Generic Exception catch block
	// ---------------------------------------------------------

	@Test
	void testGenericException() throws Exception {

		doThrow(new RuntimeException("GENERIC_ERROR")).when(validateMerchantDetailsService)
				.validateP2AMerchantDetails(data.impsReqTrace);

		ephService.processEph(data);

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(sendResponseService).sendResponseToNpci(data, ResultCode.INVALID_MAS, "GENERIC_ERROR");

		verify(relianceEphVerificaitonService, never()).processRelianceEphVerification(data.impsReqTrace);

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(ReqPayData.class), any());
	}

	// ---------------------------------------------------------
	// Generic Exception during CBS processing
	// ---------------------------------------------------------

	@Test
	void testGenericExceptionDuringCbsProcessing() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(data.impsReqTrace))
				.thenReturn(ResultCode.TXN_SUCESS);

		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, "POOL123");

		doThrow(new RuntimeException("CBS_PROCESSING_ERROR")).when(processRequestToCbs).processCreditRequestToCbs(data,
				"POOL123");

		ephService.processEph(data);

		verify(processRequestToCbs).processCreditRequestToCbs(data, "POOL123");

		verify(sendResponseService).sendResponseToNpci(data, ResultCode.INVALID_MAS, "CBS_PROCESSING_ERROR");
	}
}
