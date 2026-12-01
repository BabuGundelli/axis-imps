package olivecrypto.imps.p2p.service;

import java.net.MalformedURLException;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.ISOUtil;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.meta.resp.service.ProcessOnusP2PCbsResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.PrepareISOReq;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class P2POnUsNamingInquiryRequest extends PublishResponseService {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	PrepareISOReq prepareISOReq;
	AumService aumService;
	PropertyService propertyService;
	ResultCodeService resultCodeService;
	ProcessOnusP2PCbsResponse onUsCbsResponse;
	CbsResponseCodeMapService cbsResponseCodeService;
	NameInquiryDbService dbService;
	NameEnqTranlogService nameEnqTranlogService;

	public P2POnUsNamingInquiryRequest(PrepareISOReq prepareISOReq, AumService aumService,
			PropertyService propertyServic, ResultCodeService resultCodeService,
			ProcessOnusP2PCbsResponse onUsCbsResponse, CbsResponseCodeMapService cbsResponseCodeService,
			NameEnqTranlogService nameEnqTranlogService, NameInquiryDbService dbService) {
		this.prepareISOReq = prepareISOReq;
		this.aumService = aumService;
		this.propertyService = propertyServic;
		this.resultCodeService = resultCodeService;
		this.onUsCbsResponse = onUsCbsResponse;
		this.cbsResponseCodeService = cbsResponseCodeService;
		this.nameEnqTranlogService = nameEnqTranlogService;
		this.dbService=dbService;
	}

	public void processP2POnUsNamingInquiryReq(P2PNamingEnquiryRequest req) {
		try {
			log.info("{} :: {} Processing P2PNamingInquiry as a Onus",req.reqTrace.txnId,req.reqTrace.apiName);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			String account = null;
			log.info("{}::{}  BENE_MMID::{}  BENE_MOBILE_NUMBER::{}", req.reqTrace.txnId, req.reqTrace.apiName, req.benemmid, req.benemobilenumber);
			String channelId = propertyService.findBySourceAndPropertyName("this.channelid", "AUM").getPropertyValue();
			String action = propertyService.findBySourceAndPropertyName("this.action", "AUM").getPropertyValue();
			String url = propertyService.findBySourceAndPropertyName("this.url", "AUM").getPropertyValue();
			account = aumService.getByMobileNoNbinMas(channelId, url, req, action);
			log.info(" {}::{} Account number for Aum Service is :{}", req.reqTrace.txnId, req.reqTrace.apiName, account);
			req.reqTrace.contextMap.put("TRANINFO", "P2P");
			if (account != null && StringUtils.hasText(account)) {
				String remeAcctNo = ISOUtil.strpad("211", 11) + ISOUtil.strpad(account.substring(0, 3), 8) + ISOUtil.strpad(account, 19);
				ISOMsg request = prepareISOReq.getNameEnq(remeAcctNo, rrn); 
				if(request==null) {
					log.info("{} :: {} CBS Request failed",req.reqTrace.txnId,req.reqTrace.apiName);
					publishP2PResponse(ResultCode.INVALID_MAS, "CBS REQUEST FAILED", req);
				    return;
				}
				String targetMux = propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux").getPropertyValue();
				log.info("{} :: {} P2P CBS Mux for Naming enquiry is :{}", req.reqTrace.txnId, req.reqTrace.apiName, targetMux);
				long cbsTimeOut = Long.parseLong(propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.timeout").getPropertyValue());
				MUX mux = (MUX) QMUX.getMUX(targetMux);
				ISOResponseListener rl = new ISOResponseListener() {
					@Override
					public void responseReceived(ISOMsg res, Object arg1) {
						CBSResponseCode cbsCode = cbsResponseCodeService.findByCbsRc(res.getString(39));
						String rc = (cbsCode != null && cbsCode.getImpsrc() != null)? cbsCode.getImpsrc() : ResultCode.ISSUER_INOPERATIVE;
						req.reqTrace.addNewEntry("CBS_RESPONSE");
						req.reqTrace.contextMap.put(ReqTraceFields.RC, rc);
						onUsCbsResponse.processOnusCbsP2PNameInquiryResponse(req, res.getString(125));
					}

					@Override
					public void expired(Object arg0) {
						req.reqTrace.addNewEntry("CBS RESPONSE DECLINED WITH 91");
						req.reqTrace.log();
						publishP2PResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, req);
					}
				};
				mux.request(request, cbsTimeOut, rl, request);
			} else {
				aumfailureResponse(req);
			}
		} catch (NotFoundException | ISOException |MalformedURLException e) {
			log.error("{} :: {} Exception in CBS Naming Enquiry details:{}", req.reqTrace.txnId,req.reqTrace.apiName, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, reason(ResultCode.SYSTEM_MALFUNCTION), req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		} catch (Exception e) {
			log.error("{} :: {} Exception in CBS Naming Enquiry details:{}", req.reqTrace.txnId,req.reqTrace.apiName, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION,reason(ResultCode.SYSTEM_MALFUNCTION), req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public void aumfailureResponse(P2PNamingEnquiryRequest req) {
		req.reqTrace.addNewEntry("AUM FAILURE");
		req.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.SYSTEM_MALFUNCTION);
		req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, null);
		NameEnqTranlog enqTranlog=new NameEnqTranlog();
		dbService.saveinTranlogP2PReq(enqTranlog, req);
		enqTranlog.setStatus(ReqTraceFields.FAILURE);
		enqTranlog.setAuxrc(null);
		nameEnqTranlogService.save(enqTranlog);
		publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, reason(ResultCode.SYSTEM_MALFUNCTION), req);
		req.reqTrace.responsecode=ResultCode.SYSTEM_MALFUNCTION;
		req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		req.reqTrace.log();
	}
}
