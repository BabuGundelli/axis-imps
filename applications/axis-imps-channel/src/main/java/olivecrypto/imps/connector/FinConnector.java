package olivecrypto.imps.connector;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.UdirResponse;

@Component
@Slf4j
public class FinConnector {

	
	@Value("${webclient.address.fin}")
	String webclientAddrFin;
	
	@Value("${webclient.codec.max-in-memory-size:30}")
	private int webClientMaxInMemorySize;

	private WebClient webClientFin;

	String ipAddress;
	
	@PostConstruct
	public void init() {
		final int size = webClientMaxInMemorySize * 1024 * 1024;
		final ExchangeStrategies strategies = ExchangeStrategies.builder()
				.codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size))
				.build();
		webClientFin = WebClient.builder()
				.baseUrl(webclientAddrFin)
				.exchangeStrategies(strategies)
				.build();
	}
	
	public P2AResponse getP2AReqPay(P2AOutwardRequest request, String txnid) {
		String uri = "outwardFin/P2AReqPay/txnId:"+request.txnid;
		log.info("sending request to IMPS client url::{}",webclientAddrFin+uri);
		ParameterizedTypeReference<P2AResponse> responseType =
                new ParameterizedTypeReference<P2AResponse>() {};
		return webClientFin.post().uri(uri,txnid).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(request).retrieve().bodyToMono(responseType).block();
	}

	public UdirResponse getComplaintResp(RaiseComplaint req) {
		String uri = "outwardudir/raisecomplaint/txnId:"+req.txnid;
		log.info("sending request to IMPS client url:::{}",webclientAddrFin+uri);
		ParameterizedTypeReference<UdirResponse> responseType =
                new ParameterizedTypeReference<UdirResponse>() {};
		return webClientFin.post().uri(uri,req.txnid).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}

	public UdirResponse getUdirCheckResp(ReqChkTxnStatus reqchk, String txnid) {
		String uri = "outwardudir/checkstatus/txnId:"+txnid;
		log.info("sending request to IMPS client url::{}",webclientAddrFin+uri);
		ParameterizedTypeReference<UdirResponse> responseType =
                new ParameterizedTypeReference<UdirResponse>() {};
		return webClientFin.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(reqchk).retrieve().bodyToMono(responseType).block();
	}

	public P2PResponse getP2PPayResp(P2POutwardRequest req) {
		String uri="outwardFin/P2PReqPay/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",webclientAddrFin+uri);
		ParameterizedTypeReference<P2PResponse> responseType =
                new ParameterizedTypeReference<P2PResponse>() {};
		return webClientFin.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}

	public P2FirResponse getP2AFirRespPay(P2AOutwardRequest req) {
		
		String uri="outwardFin/P2AFirReqPay/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",webclientAddrFin+uri);
		ParameterizedTypeReference<P2FirResponse> responseType =
                new ParameterizedTypeReference<P2FirResponse>() {};
		return webClientFin.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}
	
    public P2AResponse getP2ACheckStatus(P2ACheckStatus req) {	
		String uri="outwardFin/P2AReqChkTxn/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",webclientAddrFin+uri);
		ParameterizedTypeReference<P2AResponse> responseType =
                new ParameterizedTypeReference<P2AResponse>() {};
		return webClientFin.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}
    public P2PResponse getP2PCheckStatus(P2PCheckStatus req) {	
		String uri="outwardFin/P2PReqChkTxn/txnId:"+req.txnid;
		log.info("sending request to IMPS client url::{}",webclientAddrFin+uri);
		ParameterizedTypeReference<P2PResponse> responseType =
                new ParameterizedTypeReference<P2PResponse>() {};
		return webClientFin.post().uri(uri).contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
				.bodyValue(req).retrieve().bodyToMono(responseType).block();
	}
	
	
}
