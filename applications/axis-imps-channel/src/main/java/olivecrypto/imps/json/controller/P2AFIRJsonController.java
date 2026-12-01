package olivecrypto.imps.json.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.enquiry.service.P2AFirEnquiryService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.pay.service.P2AFirPaymentService;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.Util;
import olivecrypto.imps.vo.ChannelResp;
import olivecrypto.imps.vo.OutwardRequest;

@RestController
@RequestMapping("/mSwitch/v1")
@Slf4j
public class P2AFIRJsonController extends CommonResp {

	private final ChannelProperties channelProperties;
	P2AFirPaymentService firPaymentService;
	P2AFirEnquiryService p2aFirEnquiryService;
	ValidateJsonRequest validateJsonRequest;
	public static final String TXNTYPE = "P2AFIR";

	public P2AFIRJsonController(ChannelProperties channelProperties, ValidateJsonRequest validateJsonRequest, P2AFirPaymentService firPaymentService,
			P2AFirEnquiryService p2aFirEnquiryService) {
		this.channelProperties = channelProperties;
		this.firPaymentService = firPaymentService;
		this.p2aFirEnquiryService = p2aFirEnquiryService;
		this.validateJsonRequest = validateJsonRequest;
	}

	@PostMapping(value = "/p2afir", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public DeferredResult<Object> processP2AFirJson(@Valid @RequestBody OutwardRequest req,
			@RequestParam(name = "channel", required = true) String channel,
			@RequestParam(required = true, name = "requestid") String requestid, HttpServletRequest httpclientreq) throws IMPSException{
		DeferredResult<Object> dr;
		log.info("P2AFIR JSON request landed for requestId:{} type:{}, channel:{} Request:{}", requestid, req.requesttype, channel, Log.toJson(req));
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		try {
			switch (req.requesttype.toUpperCase()) {
			case "R" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.P2AFirReqPayTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				paymentRequest(req, httpclientreq, dr, txnid);
			}
			case "E" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.enquiryTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				enquiryRequest(req, dr, txnid);
			}
			default -> throw new IllegalArgumentException("Unsupported REQUEST_TYPE: " + req.requesttype);
			}
		}catch (IMPSException e) {
			log.warn("Error throwing as Transaction specific type parameters missing:{}", e.getDescription());
			throw e;
		}
		catch (Exception e) {
			log.error("Exception in processFirPayRequest details:{}", e);
			ChannelResp error = getDefaultResponse(ChannelRespCode.SYSTEM_MALFUNCTION,
					ChannelTraceFields.SYSTEM_MALFUNCTION, req.requestid);
			dr = new DeferredResult<>();
			dr.setResult(error);
		}
		return dr;
	}

	public void enquiryRequest(OutwardRequest req, DeferredResult<Object> dr, String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2AFIR_ENQUIRY");
		String enc_req = "true";
		p2aFirEnquiryService.processP2AFirEnquiry(req.mspid, req.requestid, req.requesttype, req.remittermobilenumber,
				req.remittermmid, req.checksum, reqTrace, dr, enc_req);
	}

	public void paymentRequest(OutwardRequest req, HttpServletRequest httpclientreq, DeferredResult<Object> dr,
			String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException{
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_FIR_REQPAY");
		String enc_req = "true";
		firPaymentService.processFirPayRequest(txnid, req.mspid, req.requestid, req.requesttype,
				req.remittermobilenumber, req.remittermmid, req.remitteraccntnum, req.remittername, req.beneaccntnum,
				req.beneifsc, req.amount, req.traninitchannelname, req.remarks, req.isforeignremittance,
				req.correspondentbankifsc, req.respondentaccountno, req.respondentname, req.originatorname,
				req.originatorid, req.originatoraddress, req.beneficiarycustomername, req.purposecode, req.checksum,
				reqTrace, dr, enc_req);
	}
}
