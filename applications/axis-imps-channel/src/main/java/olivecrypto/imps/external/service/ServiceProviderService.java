package olivecrypto.imps.external.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import lombok.Generated;
import olivecrypto.imps.dto.ServiceProviderDto;
import reactor.core.publisher.Mono;

@Service
public class ServiceProviderService {
  @Generated
  private static final Logger log = LoggerFactory.getLogger(olivecrypto.imps.external.service.ServiceProviderService.class);
  
  private final WebClient webClient;
  
  private final Map<String, ServiceProviderDto> dataCache;
  
  @Value("${imps.config.api.base-url}")
  private String baseUrl;
  
  public ServiceProviderService(WebClient webClient) {
    this.webClient = webClient;
    this.dataCache = new ConcurrentHashMap<>();
  }
  
  @PostConstruct
  public void init() {
    fetchAllServiceProviders()
      .doOnSuccess(v -> log.info("Loaded {} service providers into cache", Integer.valueOf(this.dataCache.size())))
      .doOnError(e -> log.error("Error fetching service providers", e))
      .subscribe();
  }
  //Clear the cache
  public void clearCache() {
      dataCache.clear();
  }
  
  //Reload service providers from DB
	public void refreshAllFromDb() {
		log.info("Refreshing Service Providers from DB");
		clearCache();
		fetchAllServiceProviders().doOnSuccess(v -> log.info("Service Providers refreshed, count={}", dataCache.size()))
				.doOnError(e -> log.error("Service Provider refresh failed", e)).subscribe();
	}
  
  public Mono<Void> fetchAllServiceProviders() {
    return this.webClient.get()
      .uri(uriBuilder -> uriBuilder.path("/service-providers").build(new Object[0]))
      .accept(MediaType.APPLICATION_JSON) 
      .retrieve()
      .bodyToFlux(ServiceProviderDto.class)
      .filter(dto -> {
          String mspId = (dto.getMspId());
          boolean isValid = (mspId != null && !mspId.isBlank());
          if (!isValid)
            log.info("Skipping service provider with invalid mspId: {}", dto); 
          return isValid;
        }).collectMap(ServiceProviderDto::getMspId, dto -> dto)
      .doOnNext(map -> {
          log.info("Service providers fetched: {}", map.keySet());
          this.dataCache.putAll(map);
        }).then()
      .onErrorResume(e -> {
          log.error("Failed to fetch service providers", e);
          return Mono.empty();
        });
  }
  
  public Map<String, ServiceProviderDto> getDataCache() {
    return this.dataCache;
  }
  
  public Mono<ServiceProviderDto> getServiceProviderByMspId(String mspId) {
      if (mspId == null || mspId.isBlank()) {
          log.warn("Invalid mspId provided.");
          return Mono.empty();
      }

      ServiceProviderDto cached = dataCache.get(mspId);
      if (cached != null) {
          log.debug("Returning cached service provider for mspId: {}", mspId);
          return Mono.just(cached);
      }

      try {
          ServiceProviderDto provider = webClient
                  .get()
                  .uri(baseUrl + "/service-provider/{mspId}", mspId)
                  .accept(MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML, MediaType.ALL)
                  .retrieve()
                  .bodyToMono(ServiceProviderDto.class)
                  .block();

          if (provider == null) {
              log.warn("No service provider found for mspId: {}", mspId);
              return Mono.empty();
          }

          dataCache.put(mspId, provider);
          log.debug("Fetched and cached service provider for mspId: {}", mspId);

          return Mono.just(provider);

      } catch (Exception e) {
          log.error("Failed to fetch service provider for mspId: {} error: {}", mspId, e.getMessage());
          return Mono.empty();
      }
  }
}
