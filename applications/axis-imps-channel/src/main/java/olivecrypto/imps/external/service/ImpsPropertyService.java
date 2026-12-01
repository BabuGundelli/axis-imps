package olivecrypto.imps.external.service;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import lombok.Generated;
import olivecrypto.imps.dto.PropertyConfigurationDto;
import reactor.core.publisher.Mono;

@Service
public class ImpsPropertyService {
  @Generated
  private static final Logger log = LoggerFactory.getLogger(olivecrypto.imps.external.service.ImpsPropertyService.class);
  
  private final WebClient webClient;
  
  private final ImpsPropertyCache impsPropertyCache;
  
  @Value("${imps.config.api.base-url}")
  private String baseUrl;
  
  @PostConstruct
  public void inti() {
    preloadAllProperties();
    log.info("<<<<<<<<<<< ImpsPropertyService Details are loaded >>>>>>>>>>>>");
  }
  
  public ImpsPropertyService(WebClient webClient, ImpsPropertyCache impsPropertyCache) {
    this.webClient = webClient;
    this.impsPropertyCache = impsPropertyCache;
    preloadAllProperties();
  }
  
  public ImpsPropertyService(WebClient webClient) {
    this.webClient = webClient;
    this.impsPropertyCache = new ImpsPropertyCache();
  }
  
	public void preloadAllProperties() {
		Objects.requireNonNull(impsPropertyCache);
		this.webClient.get().uri(baseUrl + "/properties")
		            .accept(MediaType.APPLICATION_JSON).retrieve()
				    .bodyToFlux(PropertyConfigurationDto.class)
				    .filter(Objects::nonNull)
				    .collectList().doOnNext(list -> {impsPropertyCache.putAll(list);
					log.info("IMPS Properties reloaded from DB. count = {}", list.size());})
				 .doOnError(e -> log.error("Error reloading IMPS properties from DB", e))
				 .subscribe();
	}
 /* 
  public List<PropertyConfigurationDto> getAll() {
    try {
      return this.webClient.get()
        .uri(this.baseUrl + "/properties")
        .accept(MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML, MediaType.ALL)
        .retrieve()
        .onStatus(status -> status.isError(), response -> Mono.error(new RuntimeException("API call failed with status: " + String.valueOf(response.statusCode()))))
        
        .bodyToFlux(PropertyConfigurationDto.class)
        .collectList()
        .blockOptional()
        .orElse(Collections.emptyList());
    } catch (Exception e) {
      log.error("Error fetching properties", e);
      return Collections.emptyList();
    } 
  }*/
  
  public List<PropertyConfigurationDto> getAll() {
	    try {
	        return webClient.get()
	            .uri(baseUrl + "/properties")
	            .accept(MediaType.APPLICATION_JSON)
	            .retrieve()
	            .onStatus(status -> status.isError(),
	                      resp -> Mono.error(new RuntimeException("API error: " + resp.statusCode())))
	            .bodyToFlux(PropertyConfigurationDto.class)
	            .filter(dto -> dto != null
	                       && dto.getSource() != null
	                       && dto.getPropertyName() != null
	                       && dto.getPropertyValue() != null)
	            .collectList()
	            .blockOptional()
	            .orElse(Collections.emptyList());

	    } catch (Exception e) {
	        log.error("Error fetching properties", e);
	        return Collections.emptyList();
	    }
	}


  
  public Mono<String> getPropertyValue(String source, String propertyName) {
    String value = impsPropertyCache.get(source, propertyName);
    if (value != null)
      return Mono.just(value); 
    return webClient.get()
                         .uri(baseUrl + "/property?source="+source+"&propertyName="+propertyName)
                         .retrieve()
                         .bodyToMono(PropertyConfigurationDto.class)
                         .map(resp -> {impsPropertyCache.put(source, propertyName, resp.getPropertyValue());
          return resp.getPropertyValue();
        }).onErrorResume(ex -> Mono.empty());
  }
  
  
  
   // Load all properties from DB (Config Service) into cache
  public void reloadFromDb() {
      log.info("Reloading IMPS properties from DB");
      impsPropertyCache.clear();
      preloadAllProperties();
  }
  
}
