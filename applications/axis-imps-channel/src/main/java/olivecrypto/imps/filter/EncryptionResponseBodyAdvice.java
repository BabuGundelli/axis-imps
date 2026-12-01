package olivecrypto.imps.filter;

import java.util.LinkedHashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import org.springframework.web.util.UriComponentsBuilder;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import olivecrypto.imps.benenamelookup.CommonVo;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CryptoUtil;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.vo.ChannelResp;

@ControllerAdvice
public class EncryptionResponseBodyAdvice implements ResponseBodyAdvice<Object> {
	
	private static final Logger logger = LoggerFactory.getLogger(EncryptionResponseBodyAdvice.class);
	
	private static final ObjectMapper objectMapper = new ObjectMapper();
	
    @Override
    public boolean supports(MethodParameter returnType,
                            Class<? extends HttpMessageConverter<?>> converterType) {
        return true; // apply globally
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

		try {
			String channel = UriComponentsBuilder.fromUri(request.getURI()).build().getQueryParams()
					.getFirst("channel");
			HttpServletRequest req = ((ServletServerHttpRequest) request).getServletRequest();

			String channelName = channel != null ? channel : null;
			if (!StringUtils.hasText(channelName) || !(req.getRequestURI().contains("/mSwitch/v1"))
					|| (String) req.getAttribute("enc_key") == null) {
				return body; // no encryption
			}
			if (body == null) {
	            return null;
	        }

	        String encKey = (String) req.getAttribute("enc_key");
	        String requestId = (String) req.getAttribute("requestid");
	        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
	        Map<String, Object> responseMap = new LinkedHashMap<>();
	        if (req.getRequestURI().contains("/mSwitch/v1/payeelookup")
	                && body instanceof Result<?> result
	                && result.getData() instanceof CommonVo commonVo) {

	            logger.debug("Encrypting Bene Lookup payload using AES256");

	            String encryptedPayload = CryptoUtil.encrypt(commonVo.getPayload(), encKey);
	            if(!StringUtils.hasText(encryptedPayload)) {
	            	result.setCode(ChannelRespCode.ENCRYPTION_OR_DECRYPTION_FAILURE);
					result.setResult(ChannelTraceFields.FAILURE);
	            }
	            commonVo.setPayload(encryptedPayload);
	            commonVo.setRequestid(requestId);

	            putIfNotNull(responseMap, "requestid", requestId);
	            putIfNotNull(responseMap, "code", result.getCode());
	            putIfNotNull(responseMap, "result", result.getResult());
	            putIfNotNull(responseMap, "data", objectMapper.writeValueAsString(commonVo));
	            return responseMap;
	        }
			String plainText;
			if (body instanceof String) {
				plainText = (String) body;
			} else {
				plainText = objectMapper.writeValueAsString(body);
				logger.debug("Encrypting the plain response: {}", plainText);
			}
			
			String encrypted = CryptoUtil.encrypt(plainText, encKey);
			response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
			logger.debug("Sending the encrypted response: {}", encrypted);
			responseMap.put("requestid", requestId);
			
			if(body instanceof Result result) {
				putIfNotNull(responseMap, "code", result.getCode());
	            putIfNotNull(responseMap, "result", result.getResult());
	            putIfNotNull(responseMap, "data", encrypted);
				return responseMap;
			}

			if (body instanceof ChannelResp chresp) {
				responseMap.put("result", chresp.description);
				responseMap.put("rc", chresp.getResponsecode());
				responseMap.put("payload", encrypted);
				return responseMap;
			} 
			logger.warn("{}::{} default response sending to channel :{}", req.getRequestURI(), requestId, GsonUtil.getGson().toJson(body));
			return  body;
		} catch (Exception e) {
        	logger.error("Exception occured in beforeBodyWrite: ", e);
        	throw new IllegalStateException("Response encryption failed");
        }
    }
    
    private void putIfNotNull(Map<String, Object> map, String key, Object value) {
        if (value != null) {
            map.put(key, value);
        }
    }
}
