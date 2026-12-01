package olivecrypto.imps.filter;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.GenericFilterBean;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.external.service.ServiceProviderService; 

@Component
public class IMPSChannelFilter extends GenericFilterBean {

	protected Logger logger = LoggerFactory.getLogger(IMPSChannelFilter.class);
	ServiceProviderService spService;
	ImpsPropertyService impsPropertyService;

	public IMPSChannelFilter(ServiceProviderService spService, ImpsPropertyService impsPropertyService) throws Exception {
		this.impsPropertyService = impsPropertyService;
		this.spService = spService;
	}

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, final FilterChain filterChain)
			throws ServletException, IOException {
		HttpServletRequest request = (HttpServletRequest) req;
		HttpServletResponse response = (HttpServletResponse) res;
		logger.debug("req param channel :{}", request.getParameter("channel"));
		logger.debug("In Filter::" + request.getRequestURI() + " from " + req.getRemoteHost());
		response.setHeader("Cache-Control",
				"no-store, no-cache, must-revalidate, max-age=0, post-check=0, pre-check=0");

		String channel = request.getParameter("channel");
		RequestWrapper wrappedRequest = new RequestWrapper(request);
		String body = wrappedRequest.getPayload();
		String contentType = request.getContentType();
		boolean isEncrypted = false;

		try {
			if(contentType != null && contentType.contains(MediaType.APPLICATION_JSON_VALUE)) {
				JsonNode node = new ObjectMapper().readTree(body);
				isEncrypted = node.has("payload") && node.has("requestid");
			}
//			normal api's will go in below plain block and existing 128 encrypted api's also will go this block
			if ((!isEncrypted && !request.getRequestURI().contains("/mSwitch/v1")) || (!StringUtils.hasText(channel) && !request.getRequestURI().contains("/mSwitch/v1"))) {
				logger.debug("Processing PLAIN request");
				filterChain.doFilter(wrappedRequest, response);
				return;
			}
			// encryption flow starts from here
			if (channel != null && !isEncrypted && request.getRequestURI().contains("/mSwitch/v1")) {
				logger.error("plain request received for new encrypted json api's:{}::{}", channel, body);
				throw new IMPSException("400", "plain request wont be processed");
			}
			ServiceProviderDto sp = spService.getServiceProviderByMspId(channel).block();
			if(sp == null || sp.getApienckey() == null) {
				logger.error("Encryption parameters missing for channel: {},  sp enc key: {}", channel, sp!=null ? sp.getApienckey(): null);
				throw new IMPSException("400", "Encryption parameters missing");
			}
			DecryptedRequestWrapper decryptedRequest = new DecryptedRequestWrapper(wrappedRequest, sp.getApienckey());
			String queryRequestId = request.getParameter("requestid");
			validateRequestId(decryptedRequest, queryRequestId);
			// add encryption key attribute to decryptrequest that was used while decrypting
			// the request to encrypt the reponse
			decryptedRequest.setAttribute("enc_key", sp.getApienckey());
			decryptedRequest.setAttribute("requestid", queryRequestId);
			logger.debug("Processing decrypted request for URI: {}", request.getRequestURI());
			filterChain.doFilter(decryptedRequest, response);
		} catch (IMPSException ex) {
			String queryRequestId = request.getParameter("requestid");
			String message = ex.getDescription()!=null ?ex.getDescription() : "Decryption failed or key mismatched";
			logger.error("Request decryption failed: {} for RequestId:{} message :{}", ex.getCode(), queryRequestId, message);
			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			response.setContentType("application/json");
			response.getWriter()
					.write("{\"status\":\"FAILED\",\"errorCode\":\"DEC_001\"," + "\"message\":\"" +   message+"\",\"RequestId\":\"" + queryRequestId +"\"}");
			return;
		} catch (Exception e) {
			String queryRequestId = request.getParameter("requestid");
			logger.error("Exception in IMPSChannelFilter while decrypting: {} for RequestId:{}", e, queryRequestId);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.setContentType("application/json");
			response.getWriter().write("{\"status\":\"FAILED\",\"message\":\"Internal server error\","+"\"RequestId\":\""+ queryRequestId +"\"}");
			return;
		}
	}

	private void validateRequestId(DecryptedRequestWrapper decryptedRequest,
			String queryRequestId) throws JsonProcessingException, JsonMappingException, IOException, IMPSException {
		// get decrypted body
		String decryptedBody = decryptedRequest.getPayload();

		// parse JSON
		JsonNode decryptedJson = new ObjectMapper().readTree(decryptedBody);
		String payloadRequestId = decryptedJson.has("requestid") ? decryptedJson.get("requestid").asText()
				: decryptedJson.has("requestId") ? decryptedJson.get("requestId").asText() : decryptedJson.has("request_id") ? decryptedJson.get("request_id").asText() : null;
		if (!StringUtils.hasText(queryRequestId) || !StringUtils.hasText(payloadRequestId)
				|| !queryRequestId.equals(payloadRequestId)) {
			logger.info("RequestId mismatch: query={}, payload={}", queryRequestId, payloadRequestId);
			throw new IMPSException("400", "requestid mismatch");

		}
	}

}
