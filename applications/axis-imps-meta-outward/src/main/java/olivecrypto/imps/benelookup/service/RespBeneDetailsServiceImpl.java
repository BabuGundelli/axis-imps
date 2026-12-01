package olivecrypto.imps.benelookup.service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import olivecrypto.imps.benelookup.RespBeneDetailsService;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.data.RespBeneDetailsData;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class RespBeneDetailsServiceImpl implements RespBeneDetailsService{
	private Logger log = LoggerFactory.getLogger("ESB");
	
	ImpsErrorCodeService impsErrorCodeService;	
	APITraceLogService apiTraceLogService;
	private final ImpsProperties impsProperties;
    public WebClient webClientMeta;
	
	public RespBeneDetailsServiceImpl(ImpsProperties impsProperties,ImpsErrorCodeService impsErrorCodeService,APITraceLogService apiTraceLogService,WebClient webClientMeta) {
		this.impsProperties=impsProperties;
		this.impsErrorCodeService=impsErrorCodeService;
		this.apiTraceLogService=apiTraceLogService;
		this.webClientMeta=webClientMeta;
	}
	
	@PostConstruct
	public void init() {
		final int size = impsProperties.webclientCodecMaxInMemorySize() * 1024 * 1024;
		final ExchangeStrategies strategies = ExchangeStrategies.builder()
				.codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size))
				.build();
		webClientMeta = WebClient.builder()
				.baseUrl(impsProperties.webclientAddrMeta())
				.exchangeStrategies(strategies)
				.build();
	}
	
	@Override
    public void process(RespBeneDetailsData respBeneDetailData) {
		log.info("{} :: {} Processing RespbeneDetails from NPCI",respBeneDetailData.impsReqTrace.txnId,respBeneDetailData.impsReqTrace.apiName);
        respBeneDetailData.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
        respBeneDetailData.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		String txnId = respBeneDetailData.getTxn().getId();
        try {
        	String hostNameAndPort = null;
        	APITraceLog apiTraceLog = validateAPITraceLog(respBeneDetailData);
			respBeneDetailData.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);
            BeneLookUpResponse beneResp=new BeneLookUpResponse();
            String resp = respBeneDetailData.getResp();
            beneResp.respcode=ReqTraceFields.SUCCESS.equalsIgnoreCase(resp)?ResultCode.APPROVED:respBeneDetailData.getRespErrorCode();
            if(!ReqTraceFields.SUCCESS.equalsIgnoreCase(resp)) {
            	beneResp.respcode=Optional.ofNullable(impsErrorCodeService.findByNpciRc( beneResp.respcode))
            			                  .map(ImpsErrorCode::getNpciRc)
            			                  .orElse(beneResp.respcode);
            }
            beneResp.txnid=txnId;
            beneResp.respmessage=respBeneDetailData.getResp();
			beneResp.benename = respBeneDetailData.getRespBeneName() != null
					&& respBeneDetailData.getRespBeneName().length() > 199
							? respBeneDetailData.getRespBeneName().substring(0, 199)
							: respBeneDetailData.getRespBeneName();
		    beneResp.ackflg="Y";
		    
		    respBeneDetailData.impsReqTrace.addNewEntry("RESPONSE PREPARED");
            String uri = "/outwardMeta/RespBeneDetails/txnId:" + txnId;
            if (apiTraceLog != null) {
				apiTraceLog.setStatus(beneResp.respmessage);
				apiTraceLog.setResponsecode(beneResp.respcode);
				apiTraceLog.setResponselogtime(new Date());
				if (apiTraceLog.getServeripport() == null) {
					log.error(
							"{} :: {} Server IP and Port not found in APITraceLog, cannot send response to channel for URI: {}",
							txnId, respBeneDetailData.impsReqTrace.apiName, uri);
					return;
				}
				hostNameAndPort = "http://" + apiTraceLog.getServeripport();
				apiTraceLogService.save(apiTraceLog);
				respBeneDetailData.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_RESPONSE);
			}
            log.info("{} :: {} Final response posting to channel for URI: {} | Payload: {}", txnId,respBeneDetailData.impsReqTrace.getApiName(), impsProperties.webclientAddrMeta() + uri, Log.toJson(beneResp));
            webClientMeta.post()
                    .uri(hostNameAndPort+uri)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .bodyValue(beneResp)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
            respBeneDetailData.impsReqTrace.responsecode=beneResp.respcode;
            respBeneDetailData.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
            respBeneDetailData.impsReqTrace.log();
        } catch (Exception e) {
            log.error("{} :: {} Exception while sending response to channel: {}", txnId,respBeneDetailData.impsReqTrace.getApiName(), e);
            respBeneDetailData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
        }
    }

	public APITraceLog validateAPITraceLog(RespBeneDetailsData respBeneDetailData) {
		List<String> apinameList = Arrays.asList(ReqTraceFields.REQBENEDETAILS,respBeneDetailData.impsReqTrace.apiName);
		List<APITraceLog> apiTraceLogs = apiTraceLogService.findByApinameAndTxnidAndTxndate(apinameList,respBeneDetailData.txn.getId(), DateUtil.getDate(respBeneDetailData.head.ts));
		APITraceLog apiTraceLog = apiTraceLogs.isEmpty() ? null : apiTraceLogs.get(0);
		if(apiTraceLog==null)log.info("ApiTraceLog Not found for TxnId : {} ApiName : {}",respBeneDetailData.txn.getId(),apinameList);
		return apiTraceLog;
	}

	
}
