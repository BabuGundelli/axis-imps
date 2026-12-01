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
import olivecrypto.imps.checkstatus.service.P2ACheckStatusService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.enquiry.service.P2AEnquiryService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.namingenquiry.service.NamingEnquiryService;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.pay.service.P2APaymentService;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.util.Util;
import olivecrypto.imps.vo.ChannelResp;
import olivecrypto.imps.vo.OutwardRequest;

@RestController
@RequestMapping("/mSwitch/v1")
@Slf4j
public class P2AJsonController extends CommonResp {

	private final ChannelProperties channelProperties;
	P2APaymentService p2aPaymentService;
	P2ACheckStatusService p2aCheckStatusService;
	NamingEnquiryService neService;
	P2AEnquiryService p2AEnquiryService;
	ValidateJsonRequest validateJsonRequest;
	public static final String TXNTYPE = "P2A";

	public P2AJsonController(ChannelProperties channelProperties, P2APaymentService p2aPaymentService,
			P2ACheckStatusService p2aCheckStatusService, NamingEnquiryService neService,
			P2AEnquiryService p2aEnquiryService, ValidateJsonRequest validateJsonRequest) {
		this.channelProperties = channelProperties;
		this.p2aPaymentService = p2aPaymentService;
		this.p2aCheckStatusService = p2aCheckStatusService;
		this.neService = neService;
		this.p2AEnquiryService = p2aEnquiryService;
		this.validateJsonRequest = validateJsonRequest;
	}

	@PostMapping(value = "/p2a", consumes =MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public DeferredResult<Object> processP2AJson(@Valid @RequestBody OutwardRequest req,
			@RequestParam(name = "channel", required = true) String channel,
			@RequestParam(required = true, name = "requestid") String requestid, HttpServletRequest httpclientreq) throws IMPSException{
		DeferredResult<Object> dr;
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		log.info("P2A JSON request landed for requestId:{} type:{}, channel:{} Request:{}", requestid, req.requesttype, channel, Log.toJson(req));
		try {
			switch (req.requesttype.toUpperCase()) {
			case "R" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.P2AReqPayTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				paymentRequest(req, httpclientreq, dr, txnid);
			}
			case "C" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.checkStatusTimout()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				checkStatusRequest(req, httpclientreq, dr, txnid);
			}
			case "N" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.P2ANamingTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				namingEnqRequest(req, dr, txnid);
			}
			case "E" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.enquiryTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				enquiryRequest(req, dr, txnid);
			}
			default -> throw new IllegalArgumentException("Unsupported request Type : " + req.requesttype);
			}
		} catch (IMPSException e) {
			log.warn("Error throwing as Transaction specific type parameters missing:{}", e.getDescription());
			throw e;
		} catch (Exception e) {
			log.error("Exception in processP2AJson details:{}", e);
			ChannelResp error = getDefaultResponse(ChannelRespCode.SYSTEM_MALFUNCTION,
					ChannelTraceFields.SYSTEM_MALFUNCTION, req.requestid);
			dr = new DeferredResult<>();
			dr.setResult(error);
		}
		return dr;
	}

	public void enquiryRequest(OutwardRequest req, DeferredResult<Object> dr, String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_ENQUIRY");
		String enc_req = "true";
		p2AEnquiryService.processP2AEnquiry(req.mspid, req.requestid, req.requesttype,
				req.remittermobilenumber, req.remittermmid, req.checksum, reqTrace, dr, enc_req);
	}

	public void namingEnqRequest(OutwardRequest req, DeferredResult<Object> dr, String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_NAMING_ENQUIRY");
		String enc_req = "true";
		neService.processP2ANameInquiry(req.mspid, req.requestid, req.requesttype, req.remittermobilenumber,
				req.remittermmid, req.remittername, req.remitteraccntnum, req.beneaccntnum, req.beneifsc, req.remarks,
				req.traninitchannelname, req.checksum, reqTrace, dr, enc_req);
	}

	public void checkStatusRequest(OutwardRequest req, HttpServletRequest httpclientreq, DeferredResult<Object> dr,
			String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
		validateJsonRequest.validateParameters(req, TXNTYPE);
		P2ACheckStatus checkStatus = new P2ACheckStatus();
		checkStatus.requestid = req.requestid;
		checkStatus.txnid = txnid;
		checkStatus.mspid = req.mspid;
		checkStatus.checksum = req.checksum;
		checkStatus.remittermmid = req.remittermmid;
		checkStatus.remittermobilenumber = req.remittermobilenumber;
		checkStatus.requesttype = req.requesttype;
		checkStatus.ipAddress = ServerInfo.getIpAddress();
		checkStatus.port = ServerInfo.getPort();
		checkStatus.reqTrace = new IMPSReqTrace(txnid, "P2ACHECKSTATUS");
		String enc_req = "true";
		p2aCheckStatusService.processP2ACheckStatus(checkStatus, dr, enc_req);
	}

	public void paymentRequest(OutwardRequest req, HttpServletRequest httpclientreq, DeferredResult<Object> dr,
			String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException{
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_Payment");
		String enc_req = "true";
		p2aPaymentService.processP2APayRequest(txnid, req.amount, req.beneaccntnum, req.beneifsc, req.benename,
				req.checksum, req.chequedate, req.chequedetails, req.creditmessage, req.creditpayername, req.crnnumber,
				req.customerid, req.debitcustomerid, req.deviceid, req.externaltransactionid, req.mspid, req.remarks,
				req.remitteraccntnum, req.remittermmid, req.remittermobilenumber, req.remittername, req.requestid,
				req.requesttype, req.sessionid, req.traninitchannelname, req.userdata, reqTrace, dr, req.rptcode, enc_req);
	}

}
