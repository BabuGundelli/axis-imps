package olivecrypto.imps.cc.service;

import java.io.IOException;

import javax.xml.transform.TransformerException;

import org.apache.http.client.methods.HttpPost;
import org.apache.http.params.CoreConnectionPNames;
import org.springframework.http.client.ClientHttpRequest;
import org.springframework.util.StringUtils;
import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.core.WebServiceMessageCallback;
import org.springframework.ws.soap.saaj.SaajSoapMessage;
import org.springframework.ws.transport.WebServiceConnection;
import org.springframework.ws.transport.context.TransportContext;
import org.springframework.ws.transport.context.TransportContextHolder;
import org.springframework.ws.transport.http.ClientHttpRequestConnection;
import org.springframework.ws.transport.http.HttpComponentsConnection;

public class WsHttpHeaderCallback implements WebServiceMessageCallback {
    private final String headerKey;
    private final String headerValue;
    private final String soapAction;
    private final int timeout;

    public WsHttpHeaderCallback(String headerKey, String headerValue, String soapAction, int timeout) {
        this.headerKey = headerKey;
        this.headerValue = headerValue;
        this.soapAction = soapAction;
        this.timeout = timeout;
        validateRequiredFields();
    }

    @Override
    public void doWithMessage(WebServiceMessage message) throws IOException, TransformerException {
        addRequestHeader(headerKey, headerValue);
        if (StringUtils.hasText(soapAction)) {
            SaajSoapMessage axiomMessage = (SaajSoapMessage) message;
            axiomMessage.setSoapAction(soapAction);
        }
    }

    private void validateRequiredFields() {
        if (!StringUtils.hasText(headerKey)) {
            throw new IllegalArgumentException("Invalid HTTP header key: [" + headerKey + "]");
        }
        if (!StringUtils.hasText(headerValue)) {
            throw new IllegalArgumentException("Invalid HTTP header value: [" + headerValue + "]");
        }
    }

    private void addRequestHeader(String headerKey, String headerValue) {
        TransportContext context = TransportContextHolder.getTransportContext();
        WebServiceConnection connection = context.getConnection();

        if (connection instanceof HttpComponentsConnection) {
            HttpComponentsConnection conn = (HttpComponentsConnection) connection;
            HttpPost post = conn.getHttpPost();
            post.addHeader(headerKey, headerValue);
           // post.getParams().setParameter(CoreConnectionPNames.CONNECTION_TIMEOUT,  timeout);
            //post.getParams().setParameter(CoreConnectionPNames.SO_TIMEOUT, timeout);
        } else if (connection instanceof ClientHttpRequestConnection) {
            ClientHttpRequestConnection conn = (ClientHttpRequestConnection) connection;
            ClientHttpRequest httpRequest = conn.getClientHttpRequest();
            httpRequest.getHeaders().add(headerKey, headerValue);
           // httpRequest.setTimeout(timeout);
        }
    }
}