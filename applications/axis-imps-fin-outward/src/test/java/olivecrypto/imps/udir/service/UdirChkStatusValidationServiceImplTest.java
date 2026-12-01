package olivecrypto.imps.udir.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.udir.ReqChkTxnStatus;

@ExtendWith(MockitoExtension.class)
class UdirChkStatusValidationServiceImplTest {

	private UdirChkStatusValidationServiceImpl service;

	@BeforeEach
	void setup() {
		service = new UdirChkStatusValidationServiceImpl();
	}

	private ReqChkTxnStatus validReq() {

		ReqChkTxnStatus req = new ReqChkTxnStatus();

		req.mob_service_provider_id = "AXIS";
		req.request_id = "REQ123";
		req.request_type = "A";
		req.remittor_mobile_number = "919999999999";
		req.remittor_mmid = "1234567";
		req.remittor_accnt_num = "123456789";
		req.subtype = "TYPE";
		req.udir = "Y";
		req.remittor_name = "TEST USER";
		req.amount = "100.50";
		req.remarks = "TESTREMARK";
		req.tran_init_channel_name = "MOBIL";
		req.rrn = "123456789012";
		req.txndate = "2024-01-01 10:00:00";
		req.type = "TYPE";

		req.reqTrace = new IMPSReqTrace();

		return req;
	}

	// --------------------------------------------------
	// SUCCESS TEST
	// --------------------------------------------------

	@Test
	void test_validateReqlegRegxCheckStatus_success() throws Exception {
		service.validateReqlegRegxCheckStatus(validReq());
	}

	@Test
	void test_validateReqChk_success() throws Exception {
		service.validateReqChk(validReq(), "TXN1");
	}

	// --------------------------------------------------
	// validateReqlegRegxCheckStatus validations
	// --------------------------------------------------

	@Test
	void test_mobServiceProviderId_length() {

		ReqChkTxnStatus req = validReq();
		req.mob_service_provider_id = "123456789012345678901";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_requestId_length() {

		ReqChkTxnStatus req = validReq();
		req.request_id = "123456789012345678901";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_requestType_invalid() {

		ReqChkTxnStatus req = validReq();
		req.request_type = "12";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_mobile_invalid() {

		ReqChkTxnStatus req = validReq();
		req.remittor_mobile_number = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_mmid_invalid() {

		ReqChkTxnStatus req = validReq();
		req.remittor_mmid = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_account_invalid() {

		ReqChkTxnStatus req = validReq();
		req.remittor_accnt_num = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_subtype_invalid() {

		ReqChkTxnStatus req = validReq();
		req.subtype = "123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_udir_invalid() {

		ReqChkTxnStatus req = validReq();
		req.udir = "12";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_remittorName_invalid() {

		ReqChkTxnStatus req = validReq();
		req.remittor_name = "NAME@";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_amount_invalid() {

		ReqChkTxnStatus req = validReq();
		req.amount = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_remarks_invalid() {

		ReqChkTxnStatus req = validReq();
		req.remarks = "TEST@";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_channel_invalid() {

		ReqChkTxnStatus req = validReq();
		req.tran_init_channel_name = "123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_rrn_invalid() {

		ReqChkTxnStatus req = validReq();
		req.rrn = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_txndate_invalid() {

		ReqChkTxnStatus req = validReq();
		req.txndate = "@@@";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	@Test
	void test_type_invalid() {

		ReqChkTxnStatus req = validReq();
		req.type = "123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxCheckStatus(req));
	}

	// --------------------------------------------------
	// validateReqChk mandatory checks
	// --------------------------------------------------

	@Test
	void test_mobile_prefix_logic() throws Exception {

		ReqChkTxnStatus req = validReq();
		req.remittor_mobile_number = "9999999999";

		service.validateReqChk(req, "TXN");

		assertEquals("919999999999", req.remittor_mobile_number);
	}

	@Test
	void test_missing_mobServiceProvider() {

		ReqChkTxnStatus req = validReq();
		req.mob_service_provider_id = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_requestId() {

		ReqChkTxnStatus req = validReq();
		req.request_id = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_mobile() {

		ReqChkTxnStatus req = validReq();
		req.remittor_mobile_number = "";

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}
	
	@Test
	void test_missing_initchannel() {

		ReqChkTxnStatus req = validReq();
		req.tran_init_channel_name = "";

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_mmid() {

		ReqChkTxnStatus req = validReq();
		req.remittor_mmid = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_account() {

		ReqChkTxnStatus req = validReq();
		req.remittor_accnt_num = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_subtype() {

		ReqChkTxnStatus req = validReq();
		req.subtype = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_name() {

		ReqChkTxnStatus req = validReq();
		req.remittor_name = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_amount() {

		ReqChkTxnStatus req = validReq();
		req.amount = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_rrn() {

		ReqChkTxnStatus req = validReq();
		req.rrn = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_udir() {

		ReqChkTxnStatus req = validReq();
		req.udir = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_udirrequest_type() {

		ReqChkTxnStatus req = validReq();
		req.request_type = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_udirremittor_mobile_number() {

		ReqChkTxnStatus req = validReq();
		req.remittor_mobile_number = null;

		assertThrows(NullPointerException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_udirremarks() {

		ReqChkTxnStatus req = validReq();
		req.remarks = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_udirtxndate() {

		ReqChkTxnStatus req = validReq();
		req.txndate = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

	@Test
	void test_missing_udirtype() {

		ReqChkTxnStatus req = validReq();
		req.type = null;

		assertThrows(IMPSException.class, () -> service.validateReqChk(req, "TXN"));
	}

}