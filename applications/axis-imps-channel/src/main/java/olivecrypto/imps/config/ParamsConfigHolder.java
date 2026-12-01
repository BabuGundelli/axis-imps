package olivecrypto.imps.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class ParamsConfigHolder {

	@Value("${api.params.file-path}")
	private String paramsFilePath; 

	private Map<String, Map<String, Set<String>>> mandatoryParamsPerApi;
	private Map<String, Map<String, Set<String>>> allowedParamsPerApi;

	@PostConstruct
	public void init() throws IOException {
		File file = new File(paramsFilePath);
		if (!file.exists()) {
			throw new IOException("Params file not found at: " + file.getAbsolutePath());
		}

		try (FileInputStream fis = new FileInputStream(file)) {
			ParamsFileLoader.ParamsData data = ParamsFileLoader.load(fis);
			this.mandatoryParamsPerApi = data.mandatoryParams;
			this.allowedParamsPerApi = data.allowedParams;
		}
	}

	public Map<String, Map<String, Set<String>>> getMandatoryParamsPerApi() {
		return mandatoryParamsPerApi;
	}

	public Map<String, Map<String, Set<String>>> getAllowedParamsPerApi() {
		return allowedParamsPerApi;
	}
}