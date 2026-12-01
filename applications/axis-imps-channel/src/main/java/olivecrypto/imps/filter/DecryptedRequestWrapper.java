package olivecrypto.imps.filter;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.CryptoUtil;

public class DecryptedRequestWrapper extends HttpServletRequestWrapper {

	private static final Logger logger = LoggerFactory.getLogger(DecryptedRequestWrapper.class);
	Logger log = LoggerFactory.getLogger("API_LOG");
	private final String decryptedBody;
	private static final ObjectMapper objectMapper = new ObjectMapper();
	private final String encDecKey;

	public DecryptedRequestWrapper(HttpServletRequest request, String encDecKey)
			throws IMPSException, Exception {
		super(request);

		this.encDecKey = encDecKey;
		// Read the full request body (likely JSON)
		String body;

		if (request instanceof RequestWrapper) {
			body = ((RequestWrapper) request).getPayload();
		} else {
			throw new IMPSException("Request is not wrapped properly");
		}

		log.info("Encrypted request body received: {}", body);

		String decryptedJson = null;
		try {
			// Try parsing as JSON to extract payload field
			JsonNode rootNode = objectMapper.readTree(body);
			JsonNode encryptedNode = rootNode.get("payload");

			if (encryptedNode != null && encryptedNode.isTextual()) {
				String encryptedValue = encryptedNode.asText();
				decryptedJson = CryptoUtil.decrypt(encryptedValue, encDecKey);
				logger.debug("Successfully decrypted payload field using key: {}", encDecKey);
			} else {
				// If not JSON or no field found, assume raw encrypted text
				body = body.replaceAll("\\s+", "");
				decryptedJson = CryptoUtil.decrypt(body, encDecKey);
				logger.warn("Request body didn't contain payload field; decrypted raw body.");
			}
			
		} catch (IMPSException e) {
			throw e;
		} catch (Exception e) {// fallback when decryption failed with the new key
			logger.warn("Decryption failed due to :{}", e.getMessage());
		}

		this.decryptedBody = decryptedJson;
		logger.debug("Final decrypted JSON body: {} with EncLogic:{}", decryptedBody);
	}

	@Override
	public String getParameter(String name) {
		String value = super.getParameter(name);
		if (value == null || "channel".equals(name) || "requestid".equals(name)) {
			return ((HttpServletRequest) getRequest()).getParameter(name);
		}

		try {
			return CryptoUtil.decrypt(value, encDecKey);
		} catch (Exception e) {
			logger.error("Failed to decrypt request parameter '{}'", name, e);
			throw new IllegalArgumentException("Invalid encrypted param: " + name, e);
		}
	}

	public String getPayload() {
		return this.decryptedBody;
	}

	@Override
	public String[] getParameterValues(String name) {
		if ("channel".equals(name) || "requestid".equals(name))
			return super.getParameterValues(name);
		String[] values = super.getParameterValues(name);
		if (values == null) {
			return null;
		}

		String[] decryptedValues = new String[values.length];

		for (int i = 0; i < values.length; i++) {
			try {
				decryptedValues[i] = CryptoUtil.decrypt(values[i], encDecKey);
			} catch (Exception e) {
				logger.error("Failed to decrypt request parameter '{}'", name, e);
				throw new IllegalArgumentException("Invalid encrypted param: " + name, e);
			}
		}

		return decryptedValues;
	}

	@Override
	public ServletInputStream getInputStream() {
		final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(decryptedBody.getBytes());
		return new ServletInputStream() {
			@Override
			public int read() {
				return byteArrayInputStream.read();
			}

			@Override
			public boolean isFinished() {
				return byteArrayInputStream.available() == 0;
			}

			@Override
			public boolean isReady() {
				return true;
			}

			@Override
			public void setReadListener(ReadListener readListener) {
			}
		};
	}

	@Override
	public BufferedReader getReader() {
		return new BufferedReader(new InputStreamReader(getInputStream()));
	}
}
