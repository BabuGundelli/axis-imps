package olivecrypto.imps.external.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import olivecrypto.imps.dto.PropertyConfigurationDto;
import org.springframework.stereotype.Component;

@Component
public class ImpsPropertyCache {
  private final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
  
  public void clear() {
      cache.clear();
  }
  
  public String get(String source, String propertyName) {
      return cache.get(buildKey(source, propertyName));
  }

  public void put(String source, String propertyName, String propertyValue) {
      if (source == null || propertyName == null || propertyValue == null) {
          return;
      }
      cache.put(buildKey(source, propertyName), propertyValue);
  }

  public boolean contains(String source, String propertyName) {
      return cache.containsKey(buildKey(source, propertyName));
  }

  public void putAll(Iterable<PropertyConfigurationDto> entries) {
	  if (entries == null) return;

      for (PropertyConfigurationDto e : entries) {
          if (e == null) continue; 
          
          put(e.getSource(), e.getPropertyName(), e.getPropertyValue());
      }
  }

  private String buildKey(String source, String propertyName) {
      return source + "::" + propertyName;
  }

  public List<PropertyConfigurationDto> getAllProperties() {
      List<PropertyConfigurationDto> properties = new ArrayList<>();
      cache.forEach((key, value) -> {
          String[] parts = key.split("::", 2);
          if (parts.length == 2) {
              PropertyConfigurationDto dto = new PropertyConfigurationDto();
              dto.setSource(parts[0]);
              dto.setPropertyName(parts[1]);
              dto.setPropertyValue(value);
              properties.add(dto);
          }
      });
      return properties;
  }
}