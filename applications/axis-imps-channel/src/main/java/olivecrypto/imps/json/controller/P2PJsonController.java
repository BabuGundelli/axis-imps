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
import olivecrypto.imps.checkstatus.service.P2PCheckStatusService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.enquiry.service.P2PEnquiryService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.namingenquiry.service.NamingEnquiryService;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.pay.service.P2PPaymentService;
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
public class P2PJsonController extends CommonResp {

	private final ChannelProperties channelProperties;
	P2PPaymentService p2pPaymentService;
	P2PCheckStatusService p2pCheckStatusService;
	NamingEnquiryService namingEnquiryService;
	P2PEnquiryService p2pEnquiryService;
	ValidateJsonRequest validateJsonRequest;
	public static final String TXNTYPE = "P2P";
	
	public P2PJsonController(ChannelProperties channelProperties, P2PPaymentService p2pPaymentService,
			P2PCheckStatusService p2pCheckStatusService, NamingEnquiryService namingEnquiryService,
			P2PEnquiryService p2pEnquiryService, ValidateJsonRequest validateJsonRequest) {
		this.channelProperties = channelProperties;
		this.p2pPaymentService = p2pPaymentService;
		this.p2pCheckStatusService = p2pCheckStatusService;
		this.namingEnquiryService = namingEnquiryService;
		this.p2pEnquiryService = p2pEnquiryService;
		this.validateJsonRequest = validateJsonRequest;
	}

	@PostMapping(value = "/p2p", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public DeferredResult<Object> processP2PJson(@Valid @RequestBody OutwardRequest req,
			@RequestParam(name = "channel", required = true) String channel,
			@RequestParam(required = true, name = "requestid") String requestid, HttpServletRequest httpclientreq) throws IMPSException{
		DeferredResult<Object> dr;
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		log.info("P2P JSON request landed for requestId:{} type:{}, channel:{} Request:{}", requestid, req.requesttype, channel, Log.toJson(req));
		try {
			switch (req.requesttype.toUpperCase()) {
			case "R" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.P2PReqPayTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				paymentRequest(req, httpclientreq, dr, txnid);
			}
			case "C" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.checkStatusTimout()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				checkStatusRequest(req, httpclientreq, dr, txnid);
			}
			case "N" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.P2PNamingTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				namingEnqRequest(req, dr, txnid);
			}
			case "E" -> {
				dr = new DeferredResult<>(Long.valueOf(channelProperties.enquiryTimeOut()),
						CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid));
				enquiryRequest(req, dr, txnid);
			}
			default -> throw new IllegalArgumentException("Unsupported REQUEST_TYPE: " + req.requesttype);
			}
		} catch (IMPSException e) {
			log.warn("Error throwing as Transaction specific type parameters missing:{}", e.getDescription());
			throw e;
		}
		catch (Exception e) {
			log.error("Exception in processP2PJson details:{}", e);
			ChannelResp error = getDefaultResponse(ChannelRespCode.SYSTEM_MALFUNCTION,
					ChannelTraceFields.SYSTEM_MALFUNCTION, req.requestid);
			dr = new DeferredResult<>();
			dr.setResult(error);
		}
		return dr;
	}

	public void enquiryRequest(OutwardRequest req, DeferredResult<Object> dr, String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2P_TRANSACTION_ENQUIRY");
		String enc_req = "true";
		p2pEnquiryService.processP2Pnquiry(req.mspid, req.requestid, req.requesttype,
				req.remittermobilenumber, req.remittermmid, req.checksum, reqTrace, dr,  enc_req);
	}

	public void namingEnqRequest(OutwardRequest req, DeferredResult<Object> dr, String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException{
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2P_NAMING_ENQUIRY");
		String enc_req = "true";
		namingEnquiryService.processP2PNameInquiry(req.mspid, req.requestid, req.requesttype,
				req.remittermobilenumber, req.remittermmid, req.remitteraccntnum, req.remittername,
				req.benemobilenumber, req.benemmid, req.amount, req.traninitchannelname,
				req.remarks, req.checksum, req.customerid, req.externaltransactionid,
				req.debitcustomerid, req.creditpayername, req.creditmessage, req.deviceid,
				req.userdata, req.sessionid, reqTrace, dr, enc_req);
	}

	public void checkStatusRequest(OutwardRequest request, HttpServletRequest httpclientreq, DeferredResult<Object> dr,
			String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException{
		validateJsonRequest.validateParameters(request, TXNTYPE);
		P2PCheckStatus checkStatus = new P2PCheckStatus();
		checkStatus.requestid = request.requestid;
		checkStatus.txnid = txnid;
		checkStatus.mspid = request.mspid;
		checkStatus.checksum = request.checksum;
		checkStatus.remittermmid = request.remittermmid;
		checkStatus.remittermobilenumber = request.remittermobilenumber;
		checkStatus.requesttype = request.requesttype;
		checkStatus.ipAddress = ServerInfo.getIpAddress();
		checkStatus.port = ServerInfo.getPort();
		checkStatus.reqTrace = new IMPSReqTrace(txnid, "P2PCHECKSTATUS");
		String enc_req = "true";
		p2pCheckStatusService.processP2PCheckStatus(checkStatus, dr, enc_req);
	}

	public void paymentRequest(OutwardRequest req, HttpServletRequest httpclientreq, DeferredResult<Object> dr,
			String txnid) throws IMPSException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException{
		validateJsonRequest.validateParameters(req, TXNTYPE);
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2P_REQPAY");
		String enc_req = "true";
		
		p2pPaymentService.processP2PPayRequest(txnid, req.mspid, req.requestid, req.requesttype,
				req.remittermobilenumber, req.remittermmid, req.remitteraccntnum, req.remittername,
				req.benemobilenumber, req.benemmid, req.amount, req.traninitchannelname,
				req.remarks, req.checksum, req.customerid, req.externaltransactionid,
				req.debitcustomerid, req.creditpayername, req.creditmessage, req.deviceid,
				req.userdata, req.sessionid, req.beneaccnttype, reqTrace, dr, enc_req);
	}

}