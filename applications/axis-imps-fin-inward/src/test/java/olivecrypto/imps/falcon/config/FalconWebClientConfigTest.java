
package olivecrypto.imps.falcon.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import javax.net.ssl.SSLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class FalconWebClientConfigTest {

	@Mock(answer = Answers.RETURNS_DEEP_STUBS)
	private PropertyService propertyService;

	private FalconWebClientConfig config;

	@BeforeEach
	void setUp() {
		config = new FalconWebClientConfig(propertyService);
	}

	@Test
	void falconWebClient_success() throws SSLException {

		stubAllProperties();

		WebClient webClient = config.falconWebClient();

		assertNotNull(webClient);
	}

	@Test
	void falconWebClient_invalidConnectionPoolTime() {

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falconconnpooltime").getPropertyValue())
				.thenReturn("INVALID");

		assertThrows(NumberFormatException.class, () -> config.falconWebClient());
	}

	@Test
	void falconWebClient_invalidMaxConnections() {

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falconconnpooltime").getPropertyValue())
				.thenReturn("60");

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "maxConnections").getPropertyValue())
				.thenReturn("INVALID");

		assertThrows(NumberFormatException.class, () -> config.falconWebClient());
	}

	@Test
	void falconWebClient_invalidConnectionTimeout() {

		stubPoolProperties();

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falconconntimeout").getPropertyValue())
				.thenReturn("INVALID");

		assertThrows(NumberFormatException.class, () -> config.falconWebClient());
	}

	@Test
	void falconWebClient_invalidResponseTimeout() {

		stubPoolProperties();
		stubConnectionTimeout();

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falconresptimeout").getPropertyValue())
				.thenReturn("INVALID");

		assertThrows(NumberFormatException.class, () -> config.falconWebClient());
	}

	@Test
	void falconWebClient_invalidDataByteCount() {

		stubPoolProperties();
		stubConnectionTimeout();
		stubResponseTimeout();

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falcondatabytecount").getPropertyValue())
				.thenReturn("INVALID");

		assertThrows(NumberFormatException.class, () -> config.falconWebClient());
	}

	@Test
	void falconWebClient_propertyServiceException() {

		doThrow(new IllegalStateException("Property service error")).when(propertyService)
				.findBySourceAndPropertyName("falcon.inward", "falconconnpooltime");

		assertThrows(IllegalStateException.class, () -> config.falconWebClient());
	}

	private void stubAllProperties() {

		stubPoolProperties();
		stubConnectionTimeout();
		stubResponseTimeout();

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falcondatabytecount").getPropertyValue())
				.thenReturn("10");
	}

	private void stubPoolProperties() {

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falconconnpooltime").getPropertyValue())
				.thenReturn("60");

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "maxConnections").getPropertyValue())
				.thenReturn("100");
	}

	private void stubConnectionTimeout() {

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falconconntimeout").getPropertyValue())
				.thenReturn("5000");
	}

	private void stubResponseTimeout() {

		when(propertyService.findBySourceAndPropertyName("falcon.inward", "falconresptimeout").getPropertyValue())
				.thenReturn("10000");
	}
}
