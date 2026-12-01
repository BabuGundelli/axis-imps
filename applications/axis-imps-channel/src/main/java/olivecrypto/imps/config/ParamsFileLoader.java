package olivecrypto.imps.config;

import java.io.*;
import java.util.*;

public class ParamsFileLoader {

    public static class ParamsData {
        public final Map<String, Map<String, Set<String>>> mandatoryParams;
        public final Map<String, Map<String, Set<String>>> allowedParams;

        public ParamsData(Map<String, Map<String, Set<String>>> mandatoryParams,
                          Map<String, Map<String, Set<String>>> allowedParams) {
            this.mandatoryParams = mandatoryParams;
            this.allowedParams = allowedParams;
        }
    }

    // Existing method - keep it
    public static ParamsData load(String filePath) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            return load(fis);
        }
    }

    // New overloaded method - used by ParamsConfigHolder
    public static ParamsData load(InputStream inputStream) throws IOException {
        Map<String, Map<String, Set<String>>> mandatoryParams = new HashMap<>();
        Map<String, Map<String, Set<String>>> allowedParams = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue; // skip header
                }
                String[] parts = line.split(",", 4);
                if (parts.length < 4) continue; // skip invalid lines

                String path = parts[0].trim();
                String requestType = parts[1].trim();
                Set<String> mandatory = new HashSet<>(Arrays.asList(parts[2].split("\\|")));
                Set<String> allowed = new HashSet<>(Arrays.asList(parts[3].split("\\|")));

                mandatoryParams.computeIfAbsent(path, k -> new HashMap<>()).put(requestType, mandatory);
                allowedParams.computeIfAbsent(path, k -> new HashMap<>()).put(requestType, allowed);
            }
        }

        return new ParamsData(mandatoryParams, allowedParams);
    }
}