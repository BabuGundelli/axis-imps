package olivecrypto.imps.udir.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.service.RaiseComplaintValidationService;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.util.UdirUtil;

/*
 * This class is used to validate the Raise Complaint request parameters for both mandatory and regex validation.
 */
@Service
@Slf4j
public class RaiseComplaintValidationServiceImpl implements RaiseComplaintValidationService {

	@Override
	public void validateReqlegRegxRaiseCompliant(RaiseComplaint req) throws IMPSException {
		if (req.mob_service_provider_id.length() > 20) {
			throw new IMPSException("LTM", "mob_service_provider_id Length or Type Mismatch in the Request Parameters");
		}
		if (req.request_id.length() > 20) {
			throw new IMPSException("LTM", "request_id Length or Type Mismatch in the Request Parameters");
		}
		if (req.request_type.length() > 1 || !req.request_type.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "request_type Length or Type Mismatch in the Request Parameters");
		}
		if (req.remittor_mobile_number.length() != 12 || !req.remittor_mobile_number.matches("^[0-9]+$")) {
			throw new IMPSException("LTM", "remittor_mobile_number Length or Type Mismatch in the Request Parameters");
		}
		if (req.remittor_mmid.length() != 7 || !req.remittor_mmid.matches("^[0-9]+$")) {
			throw new IMPSException("LTM", "remittor_mmid Length or Type Mismatch in the Request Parameters");
		}
		if (req.remittor_accnt_num.length() > 25 || !req.remittor_accnt_num.matches("^[0-9]+$")) {
			throw new IMPSException("LTM", "remittor_accnt_num Length or Type Mismatch in the Request Parameters");
		}
		if (!req.remittor_name.matches("^[a-zA-Z0-9 ]+$")) {
			throw new IMPSException("LTM", "remittor_name Length or Type Mismatch in the Request Parameters");
		}
		if (req.amount.length() > 11 || !req.amount.matches("^[0-9.]+$")) {
			throw new IMPSException("LTM", "amount Length or Type Mismatch in the Request Parameters");
		}
		if (req.remarks.length() > 20 || !req.remarks.matches("^[a-zA-Z0-9 ]+$")) {
			throw new IMPSException("LTM", "remarks Length or Type Mismatch in the Request Parameters");
		}
		if (req.tran_init_channel_name.length() > 20 || !req.tran_init_channel_name.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "tran_init_channel_name Length or Type Mismatch in the Request Parameters");
		}
		if (req.rrn.length() != 12 || !req.rrn.matches("^[0-9]+$")) {
			throw new IMPSException("LTM", "rrn Length or Type Mismatch in the Request Parameters");
		}
		if (req.txndate.length() > 50 || !req.txndate.matches("^[a-zA-Z0-9\\-. :]+$")) {
			throw new IMPSException("LTM", "txndate Length or Type Mismatch in the Request Parameters");
		}
		if (req.checksum.length() > 10 || !req.checksum.matches("^[0-9]+$")) {
			throw new IMPSException("LTM", "checksum Length or Type Mismatch in the Request Parameters");
		}
		if (req.type.length() > 10 || !req.type.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "type Length or Type Mismatch in the Request Parameters");
		}
		if (req.subType.length() > 10 || !req.subType.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "subType Length or Type Mismatch in the Request Parameters");
		}
		if (req.initiationMode.length() != 2 || !req.initiationMode.matches("^[0-9]+$")) {
			throw new IMPSException("LTM", "initiationMode Length or Type Mismatch in the Request Parameters");
		}
		if (req.reqadjflag.length() > 5 || !req.reqadjflag.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "reqadjflag Length or Type Mismatch in the Request Parameters");
		}
		if (req.reqadjcode.length() > 5 || !req.reqadjcode.matches("^[0-9]+$")) {
			throw new IMPSException("LTM", "reqadjcode Length or Type Mismatch in the Request Parameters");
		}
		req.reqTrace.addNewEntry("VALIDATION_COMPLETED");
	}

	@Override
	public void validateRequest(RaiseComplaint req) throws IMPSException {
		if (!UdirUtil.isNotNullorEmpty(req.mob_service_provider_id)) {
			throw new IMPSException("RMP", "mob_service_provider_id missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.request_id)) {
			throw new IMPSException("RMP", "request_id missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.request_type)) {
			throw new IMPSException("RMP", "request_type missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_mobile_number)) {
			throw new IMPSException("RMP", "remittor_mobile_number missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_mmid)) {
			throw new IMPSException("RMP", "remittor_mmid missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_accnt_num)) {
			throw new IMPSException("RMP", "remittor_accnt_num missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_name)) {
			throw new IMPSException("RMP", "remittor_name missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.amount)) {
			throw new IMPSException("RMP", "amount missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remarks)) {
			throw new IMPSException("RMP", "remarks missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.tran_init_channel_name)) {
			throw new IMPSException("RMP", "tran_init_channel_name missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.rrn)) {
			throw new IMPSException("RMP", "rrn missed in Request");

		}
		if (!UdirUtil.isNotNullorEmpty(req.txndate)) {
			throw new IMPSException("RMP", "txndate missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.reqadjcode)) {
			throw new IMPSException("RMP", "reqAdjCode missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.reqadjflag)) {
			throw new IMPSException("RMP", "reqAdjFlag missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.initiationMode)) {
			throw new IMPSException("RMP", "initiationMode missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.subType)) {
			throw new IMPSException("RMP", "subType missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.type)) {
			throw new IMPSException("RMP", "Type missed in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.checksum)) {
			throw new IMPSException("RMP", "checksum missed in Request");
		}
		req.reqTrace.addNewEntry("VALIDATION_COMPLETED_MANDATORY");
	}

}
