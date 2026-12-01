
package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ws.client.core.WebServiceMessageCallback;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;

import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicket;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicketResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiry;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse2;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransaction;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransactionResponse;

@ExtendWith(MockitoExtension.class)
class CreditClientTest {

	@InjectMocks
	private CreditClient creditClient;

	@Mock
	private SaajSoapMessageFactory saajSoapMessageFactory;

	@Mock
	private WebServiceTemplate webServiceTemplate;

	private static final String URL = "http://localhost:8080/creditcard";
	private static final String ACTION = "CreditCardAction";
	private static final String HEADER_KEY = "Authorization";
	private static final String HEADER_VALUE = "Bearer test-token";

	@BeforeEach
	void setUp() {
		creditClient.setWebServiceTemplate(webServiceTemplate);
		creditClient.setHeaderKey(HEADER_KEY);
		creditClient.setHeaderValue(HEADER_VALUE);
		creditClient.setTimeOut(10000);
	}

	@Test
	void getAndSetProperties() {
		creditClient.setHeaderKey("Test-Key");
		creditClient.setHeaderValue("Test-Value");
		creditClient.setTimeOut(5000);

		assertEquals("Test-Key", creditClient.getHeaderKey());
		assertEquals("Test-Value", creditClient.getHeaderValue());
		assertEquals(5000, creditClient.getTimeOut());
	}

	@Test
	void enquiryCreditCard_EntityInquiry_success() throws Exception {
		EntityInquiry request = mock(EntityInquiry.class);
		EntityInquiryResponse2 expectedResponse = mock(EntityInquiryResponse2.class);

		when(webServiceTemplate.marshalSendAndReceive(eq(URL), same(request), any(WebServiceMessageCallback.class)))
				.thenReturn(expectedResponse);

		EntityInquiryResponse2 actualResponse = creditClient.enquiryCreditCard(request, URL, ACTION);

		assertNotNull(actualResponse);
		assertSame(expectedResponse, actualResponse);

		verify(webServiceTemplate).setMessageFactory(saajSoapMessageFactory);
		verify(webServiceTemplate).marshalSendAndReceive(eq(URL), same(request), any(WebServiceMessageCallback.class));
	}

	@Test
	void enquiryCreditCard_AcquireTicket_success() throws Exception {
		AcquireTicket request = mock(AcquireTicket.class);
		AcquireTicketResponse expectedResponse = mock(AcquireTicketResponse.class);

		when(webServiceTemplate.marshalSendAndReceive(eq(URL), same(request), any(WebServiceMessageCallback.class)))
				.thenReturn(expectedResponse);

		AcquireTicketResponse actualResponse = creditClient.enquiryCreditCard(request, URL, ACTION);

		assertNotNull(actualResponse);
		assertSame(expectedResponse, actualResponse);

		verify(webServiceTemplate).setMessageFactory(saajSoapMessageFactory);
		verify(webServiceTemplate).marshalSendAndReceive(eq(URL), same(request), any(WebServiceMessageCallback.class));
	}

	@Test
	void postCreditCard_success() throws Exception {
		PostTransaction request = mock(PostTransaction.class);
		PostTransactionResponse expectedResponse = mock(PostTransactionResponse.class);

		when(webServiceTemplate.marshalSendAndReceive(eq(URL), same(request), any(WebServiceMessageCallback.class)))
				.thenReturn(expectedResponse);

		PostTransactionResponse actualResponse = creditClient.postCreditCard(request, URL, ACTION);

		assertNotNull(actualResponse);
		assertSame(expectedResponse, actualResponse);

		verify(webServiceTemplate).setMessageFactory(saajSoapMessageFactory);
		verify(webServiceTemplate).marshalSendAndReceive(eq(URL), same(request), any(WebServiceMessageCallback.class));
	}
}
