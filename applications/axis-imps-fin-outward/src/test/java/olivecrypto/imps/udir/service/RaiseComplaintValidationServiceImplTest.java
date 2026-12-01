package olivecrypto.imps.udir.service;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.udir.RaiseComplaint;

@ExtendWith(MockitoExtension.class)
class RaiseComplaintValidationServiceImplTest {

	private RaiseComplaintValidationServiceImpl service;

	@BeforeEach
	void setup() {
		service = new RaiseComplaintValidationServiceImpl();
	}

	private RaiseComplaint validRequest() {

		RaiseComplaint req = new RaiseComplaint();
		req.mob_service_provider_id = "AXIS";
		req.request_id = "REQ123";
		req.request_type = "A";
		req.remittor_mobile_number = "919999999999";
		req.remittor_mmid = "1234567";
		req.remittor_accnt_num = "1234567890";
		req.remittor_name = "TEST USER";
		req.amount = "100.00";
		req.remarks = "TESTREMARK";
		req.tran_init_channel_name = "MOBILE";
		req.rrn = "123456789012";
		req.txndate = "2025-01-01 10:00:00";
		req.checksum = "12345";
		req.type = "TYPE";
		req.subType = "SUB";
		req.initiationMode = "01";
		req.reqadjflag = "FLAG";
		req.reqadjcode = "123";

		req.reqTrace = new IMPSReqTrace();

		return req;
	}

	// ------------------------------------------------
	// SUCCESS FLOW
	// ------------------------------------------------

	@Test
	void test_validateReqlegRegxRaiseCompliant_success() throws Exception {
		service.validateReqlegRegxRaiseCompliant(validRequest());
	}

	@Test
	void test_validateRequest_success() throws Exception {
		service.validateRequest(validRequest());
	}

	// ------------------------------------------------
	// validateReqlegRegxRaiseCompliant failures
	// ------------------------------------------------

	@Test
	void test_mobServiceProviderLength() {
		RaiseComplaint req = validRequest();
		req.mob_service_provider_id = "123456789012345678901";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_requestIdLength() {
		RaiseComplaint req = validRequest();
		req.request_id = "123456789012345678901";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_requestTypeInvalid() {
		RaiseComplaint req = validRequest();
		req.request_type = "12";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_mobileNumberInvalid() {
		RaiseComplaint req = validRequest();
		req.remittor_mobile_number = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_mmidInvalid() {
		RaiseComplaint req = validRequest();
		req.remittor_mmid = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_accountNumberInvalid() {
		RaiseComplaint req = validRequest();
		req.remittor_accnt_num = "ABC123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_remittorNameInvalid() {
		RaiseComplaint req = validRequest();
		req.remittor_name = "NAME@123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_amountInvalid() {
		RaiseComplaint req = validRequest();
		req.amount = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_remarksInvalid() {
		RaiseComplaint req = validRequest();
		req.remarks = "TEST@123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_channelInvalid() {
		RaiseComplaint req = validRequest();
		req.tran_init_channel_name = "123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_rrnInvalid() {
		RaiseComplaint req = validRequest();
		req.rrn = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_txnDateInvalid() {
		RaiseComplaint req = validRequest();
		req.txndate = "@@@";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_checksumInvalid() {
		RaiseComplaint req = validRequest();
		req.checksum = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_typeInvalid() {
		RaiseComplaint req = validRequest();
		req.type = "123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_subTypeInvalid() {
		RaiseComplaint req = validRequest();
		req.subType = "123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_initiationModeInvalid() {
		RaiseComplaint req = validRequest();
		req.initiationMode = "A1";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_reqAdjFlagInvalid() {
		RaiseComplaint req = validRequest();
		req.reqadjflag = "123";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	@Test
	void test_reqAdjCodeInvalid() {
		RaiseComplaint req = validRequest();
		req.reqadjcode = "ABC";

		assertThrows(IMPSException.class, () -> service.validateReqlegRegxRaiseCompliant(req));
	}

	// ------------------------------------------------
	// validateRequest mandatory failures
	// ------------------------------------------------

	@Test
	void test_missingMobProvider() {
		RaiseComplaint req = validRequest();
		req.mob_service_provider_id = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingRequestId() {
		RaiseComplaint req = validRequest();
		req.request_id = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingAmount() {
		RaiseComplaint req = validRequest();
		req.amount = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingChecksum() {
		RaiseComplaint req = validRequest();
		req.checksum = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingtype() {
		RaiseComplaint req = validRequest();
		req.request_type = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingremmob() {
		RaiseComplaint req = validRequest();
		req.remittor_mobile_number = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingremmmid() {
		RaiseComplaint req = validRequest();
		req.remittor_mmid = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingremacnum() {
		RaiseComplaint req = validRequest();
		req.remittor_accnt_num = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingname() {
		RaiseComplaint req = validRequest();
		req.remittor_name = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingremarks() {
		RaiseComplaint req = validRequest();
		req.remarks = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingtic() {
		RaiseComplaint req = validRequest();
		req.tran_init_channel_name = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingrrn() {
		RaiseComplaint req = validRequest();
		req.rrn = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingtxndate() {
		RaiseComplaint req = validRequest();
		req.txndate = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingadjcode() {
		RaiseComplaint req = validRequest();
		req.reqadjcode = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingadfjflag() {
		RaiseComplaint req = validRequest();
		req.reqadjflag = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missinginm() {
		RaiseComplaint req = validRequest();
		req.initiationMode = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missingsubtype() {
		RaiseComplaint req = validRequest();
		req.subType = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}

	@Test
	void test_missing2type() {
		RaiseComplaint req = validRequest();
		req.type = null;

		assertThrows(IMPSException.class, () -> service.validateRequest(req));
	}
}