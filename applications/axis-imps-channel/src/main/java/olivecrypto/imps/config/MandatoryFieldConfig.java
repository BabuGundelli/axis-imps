package olivecrypto.imps.config;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class MandatoryFieldConfig {

	private final Map<String, List<String>> mandatoryFields = new HashMap<>();

	@Value("${json.api.fields.file-path}")
	private String jsonApiFieldsPath; 
	
	@PostConstruct
	public void loadCsv() throws IOException {

		File resource = new File(jsonApiFieldsPath);

		try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(resource)))) {

			String line;

			// Skip header
			reader.readLine();

			while ((line = reader.readLine()) != null) {

				if (line.trim().isEmpty()) {
					continue;
				}

				String[] parts = line.split(",", 3);

				String apiType = parts[0].trim().toUpperCase();
				String requestType = parts[1].trim().toUpperCase();

				List<String> fields = Arrays.stream(parts[2].split("\\|")).map(String::trim)
						.collect(Collectors.toList());

				mandatoryFields.put(apiType + "_" + requestType, fields);
			}
		}
	}

	public List<String> getMandatoryFields(String apiType, String requestType) {
		return mandatoryFields.get(apiType.toUpperCase() + "_" + requestType.toUpperCase());
	}
}