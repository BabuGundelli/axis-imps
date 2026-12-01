package olivecrypto.imps.udir.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.service.UdirChkStatusValidationService;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.util.UdirUtil;

/*
 * This class is used to validate the request parameters for Udir Check Status API. 
 * It checks for the length and type of the parameters and throws an exception if any parameter is invalid.
 */
@Service
@Slf4j
public class UdirChkStatusValidationServiceImpl implements UdirChkStatusValidationService {

	public void validateReqlegRegxCheckStatus(ReqChkTxnStatus req) throws IMPSException {
		if (req.mob_service_provider_id.length() > 20) {
			throw new IMPSException("LTM", "mob_service_provider_id Length or Type Mismatch in the Request Parameters");
		}
		if (req.request_id.length() > 20) {
			throw new IMPSException("LTM", "request_id Length or Type Mismatch in the Request Parameters");
		}
		if (req.request_type.length() > 1 || !req.request_type.matches("^[a-zA-Z]+$")) {
			log.debug("request_type Length should be 1 or  request_type should be Alphabetic ");
			throw new IMPSException("LTM", "request_type Length or Type Mismatch in the Request Parameters");
		}
		if (req.remittor_mobile_number.length() > 12 || !req.remittor_mobile_number.matches("^[0-9]+$")
				|| req.remittor_mobile_number.length() < 12) {
			throw new IMPSException("LTM", "mob_service_provider_id Length or Type Mismatch in the Request Parameters");
		}
		if (req.remittor_mmid.length() > 7 || !req.remittor_mmid.matches("^[0-9]+$")
				|| req.remittor_mmid.length() < 7) {
			throw new IMPSException("LTM", "mob_service_provider_id Length or Type Mismatch in the Request Parameters");
		}
		if (req.remittor_accnt_num.length() > 25 || !req.remittor_accnt_num.matches("^[0-9]+$")) {
			throw new IMPSException("LTM","remittor_accnt_num Length should be 25 or  remittor_mobile_number should be Numeric");
		}
		if (req.subtype.length() > 10 || !req.subtype.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "subType Length should be 10 or  subType should be Alphabetic");
		}
		if (req.udir.length() > 1 || !req.udir.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "udir Length or Type Mismatch in the Request Parameters");
		}
		if (!req.remittor_name.matches("^[a-zA-Z0-9 ]+$")) {
			throw new IMPSException("LTM", "remittor_name Length or Type Mismatch in the Request Parameters");
		}
		if (req.amount.length() > 10 || !req.amount.matches("^[0-9//.]+$")) {
			throw new IMPSException("LTM", "amount Length or Type Mismatch in the Request Parameters");
		}
		if (req.remarks.length() > 20 || !req.remarks.matches("^[a-zA-Z0-9 ]+$")) {
			throw new IMPSException("LTM", "remarks Length or Type Mismatch in the Request Parameters");
		}
		if (req.tran_init_channel_name.length() > 5 || !req.tran_init_channel_name.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "tran_init_channel_name Length or Type Mismatch in the Request Parameters");
		}
		if (req.rrn.length() > 12 || !req.rrn.matches("^[0-9]+$") || req.rrn.length() < 12) {
			throw new IMPSException("LTM", "rrn Length or Type Mismatch in the Request Parameters");
		}
		if (req.txndate.length() > 50 || !req.txndate.matches("^[a-zA-Z0-9\\-.: ]+$")) {
			throw new IMPSException("LTM", "txndate Length or Type Mismatch in the Request Parameters");
		}
		if (req.type.length() > 10 || !req.type.matches("^[a-zA-Z]+$")) {
			throw new IMPSException("LTM", "type Length or Type Mismatch in the Request Parameters");
		}
		req.reqTrace.addNewEntry("VALIDATION_COMPLETED");
	}

	public void validateReqChk(ReqChkTxnStatus req, String txnid) throws IMPSException {
		if (req.remittor_mobile_number.length() == 10) {
			req.remittor_mobile_number = "91" + req.remittor_mobile_number;
		}
		if (!UdirUtil.isNotNullorEmpty(req.mob_service_provider_id)) {
			throw new IMPSException("RMP", "mob_service_provider_id missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.request_id)) {
			throw new IMPSException("RMP", "request_id missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.request_type)) {
			throw new IMPSException("RMP", "mob_service_provider_id missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_mobile_number)) {
			throw new IMPSException("RMP", "remittor_mobile_number missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_mmid)) {
			throw new IMPSException("RMP", "remittor_mmid missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_accnt_num)) {
			throw new IMPSException("RMP", "remittor_accnt_num missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.subtype)) {
			throw new IMPSException("RMP", "subtype missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remittor_name)) {
			throw new IMPSException("RMP", "remittor name missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.amount)) {
			throw new IMPSException("RMP", "amount missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.remarks)) {
			throw new IMPSException("RMP", "remarks missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.tran_init_channel_name)) {
			throw new IMPSException("RMP", "tran_init_channel_name missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.rrn)) {
			throw new IMPSException("RMP", "rrn missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.txndate)) {
			throw new IMPSException("RMP", "txndate missing in Request");
		}
		if (!UdirUtil.isNotNullorEmpty(req.type)) {
			throw new IMPSException("RMP", "Type missing in Request");
		}

		if (!UdirUtil.isNotNullorEmpty(req.udir)) {
			throw new IMPSException("RMP", "udir missing in Request");
		}
		req.reqTrace.addNewEntry("VALIDATION_COMPLETED_MANDATORY");
	}
}
