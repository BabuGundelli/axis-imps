package olivecrypto.imps.connector;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.ChannelProperties;

@Component
@Slf4j
public class MetaConnector {

	private final ChannelProperties channelProperties;
	
	public MetaConnector(ChannelProperties channelProperties) {
		this.channelProperties=channelProperties;
	}
	
	private WebClient webClientMeta;
	
	@PostConstruct
	public void init() {
		final int size = channelProperties.webclientCodecMaxInMemorySize() * 1024 * 1024;
		final ExchangeStrategies strategies = ExchangeStrategies.builder()
				.codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size))
				.build();
		webClientMeta = WebClient.builder()
				.baseUrl(channelProperties.webclientAddrMeta())
				.exchangeStrategies(strategies)
				.build();
	}
	
	public P2AResponse getP2AReqValAdd(P2ANamingInquiryRequest req) {
		String uri="outwardMeta/P2AReqValAdd/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",channelProperties.webclientAddrMeta()+uri);
		ParameterizedTypeReference<P2AResponse> responseType =
                new ParameterizedTypeReference<P2AResponse>() {};
		return webClientMeta.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}
	
	public P2PResponse getP2PReqValAdd(P2PNamingEnquiryRequest req) {
		String uri="outwardMeta/P2PReqValAdd/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",channelProperties.webclientAddrMeta()+uri);
		ParameterizedTypeReference<P2PResponse> responseType =
                new ParameterizedTypeReference<P2PResponse>() {};
		return webClientMeta.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}

	public P2AResponse processP2AEnquiry(P2AEnquiryRequest req) {
		String uri="outwardMeta/P2AEnquiry/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",channelProperties.webclientAddrMeta()+uri);
		ParameterizedTypeReference<P2AResponse> responseType =
                new ParameterizedTypeReference<P2AResponse>() {};
		return webClientMeta.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}

	public P2PResponse processP2PEnquiry(P2PEnquiryRequest req) {
		String uri="outwardMeta/P2PEnquiry/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",channelProperties.webclientAddrMeta()+uri);
		ParameterizedTypeReference<P2PResponse> responseType =
                new ParameterizedTypeReference<P2PResponse>() {};
		return webClientMeta.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}

	public P2FirResponse getStatusP2AFirEnquiry(P2AFirEnquiryRequest req) {
		String uri="outwardMeta/P2AFirEnquiry/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",channelProperties.webclientAddrMeta()+uri);
		ParameterizedTypeReference<P2FirResponse> responseType =
                new ParameterizedTypeReference<P2FirResponse>() {};
		return webClientMeta.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}

	public Result<BeneLookUpResponse> benelookupResp(BeneLookUpRequest req) {
		String uri="outwardMeta/ReqBeneDetails/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",channelProperties.webclientAddrMeta()+uri);
		ParameterizedTypeReference<Result<BeneLookUpResponse>> responseType =
                new ParameterizedTypeReference<Result<BeneLookUpResponse>>() {};
		return webClientMeta.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}

	
}
