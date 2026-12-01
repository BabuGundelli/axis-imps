package olivecrypto.imps.freshcredit.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.ParameterCheckService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.TestDataFactory;

@ExtendWith(MockitoExtension.class)
class FreshCreditHandlerServiceTest {

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@Mock
	private ParameterCheckService parameterCheckService;

	@Mock
	private P2AFreshCreditService p2aFreshCreditService;

	@Mock
	private P2PFreshCreditService p2pFreshCreditService;

	private FreshCreditHandlerService service;

	private ReqChkTxnData data;
	private UdirVo vo;

	@BeforeEach
	void setup() {

		service = new FreshCreditHandlerService(prepareAndSendRespChkTxnService, parameterCheckService,
				p2aFreshCreditService, p2pFreshCreditService);

		data = TestDataFactory.reqChkTxnData("PAY");
		vo = TestDataFactory.udirVo("SUCCESS");
	}

	@Test
	void processFreshCreditP2ATransaction() throws IMPSException {
		data.payee.acAddrType = AddressType.ACCOUNT.name();
		service.processfreshCredit(data, vo);
		verify(parameterCheckService).amountCheck(eq(data.getAmountInPaisa()), eq(data.impsReqTrace));
		verify(parameterCheckService).ifscCheck(eq(data.payee.acifsc));
		verify(p2aFreshCreditService).processP2A(data);
		verify(p2pFreshCreditService, never()).processP2P(any());
	}

	@Test
	void processFreshCreditP2PTransaction() throws IMPSException {
		data.payee.acAddrType = AddressType.MOBILE.name();
		service.processfreshCredit(data, vo);
		verify(parameterCheckService).amountCheck(eq(data.getAmountInPaisa()), eq(data.impsReqTrace));
		verify(parameterCheckService).mmidCheck(eq(data.payee.mmid));
		verify(p2pFreshCreditService).processP2P(data);
		verify(p2aFreshCreditService, never()).processP2A(any());
	}

	@Test
	void processFreshCreditInvalidAddressTypeDoesNotProcess() {
		data.payee.acAddrType = "INVALID";
		service.processfreshCredit(data, vo);
		verify(p2aFreshCreditService, never()).processP2A(any());
		verify(p2pFreshCreditService, never()).processP2P(any());
	}

	@Test
	void processFreshCreditAmountCheckFailure() throws Exception {
		data.payee.acAddrType = AddressType.ACCOUNT.name();
		doThrow(new IMPSException("12", "Invalid Amount")).when(parameterCheckService).amountCheck(any(), any());
		service.processfreshCredit(data, vo);
		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
		verify(p2aFreshCreditService, never()).processP2A(any());
		assertEquals("12", data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		assertEquals("Invalid Amount", data.impsReqTrace.failureMsg);
		assertEquals(vo, data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO));
	}

	@Test
	void processFreshCreditIfscCheckFailure() throws Exception {
		data.payee.acAddrType = AddressType.ACCOUNT.name();
		doThrow(new IMPSException("13", "Invalid IFSC")).when(parameterCheckService).ifscCheck(any());
		service.processfreshCredit(data, vo);
		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
		verify(p2aFreshCreditService, never()).processP2A(any());
		assertEquals("13", data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		assertEquals("Invalid IFSC", data.impsReqTrace.failureMsg);
	}

	@Test
	void processFreshCreditMmidCheckFailure() throws Exception {
		data.payee.acAddrType = AddressType.MOBILE.name();
		doThrow(new IMPSException("14", "Invalid MMID")).when(parameterCheckService).mmidCheck(any());
		service.processfreshCredit(data, vo);
		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
		verify(p2pFreshCreditService, never()).processP2P(any());
		assertEquals("14", data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		assertEquals("Invalid MMID", data.impsReqTrace.failureMsg);
	}

	@Test
	void processFreshCreditHandlesGenericException() throws IMPSException {
		data.payee.acAddrType = AddressType.ACCOUNT.name();
		doThrow(new RuntimeException("DB Error")).when(parameterCheckService).amountCheck(any(), any());
		service.processfreshCredit(data, vo);
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	@Test
	void processFreshCreditStoresUdirVoInContext() {
		data.payee.acAddrType = AddressType.ACCOUNT.name();
		service.processfreshCredit(data, vo);
		assertEquals(vo, data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO));
	}
}