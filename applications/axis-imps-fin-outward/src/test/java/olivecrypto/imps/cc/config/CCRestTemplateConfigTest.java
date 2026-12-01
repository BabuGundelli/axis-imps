
package olivecrypto.imps.cc.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import javax.net.ssl.SSLContext;

import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.apache.hc.core5.ssl.SSLContexts;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;

import org.springframework.core.env.Environment;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

class CCRestTemplateConfigTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private Environment environment;

    private CCRestTemplateConfig config;

    @BeforeEach
    void setup() throws Exception {
        MockitoAnnotations.openMocks(this);

        config = new CCRestTemplateConfig(propertyService);

        setField("env", environment);
        setField("trustStore", "dummy-test-path.jks");
        setField("trustStorePassword", "test-password");
        setField("username", "testuser");
        setField("password", "testpass");
    }

    private void setField(String fieldName, Object value) throws Exception {
        Field field = CCRestTemplateConfig.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(config, value);
    }

    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration property = new PropertyConfiguration();
        property.setPropertyValue(value);
        return property;
    }

    private void mockPropertyService(String maxConnections,
                                     String maxConnectionsPerRoute) {

        when(propertyService.findBySourceAndPropertyName("cc", "ssl.version"))
                .thenReturn(mockProperty("TLSv1.2"));

        when(propertyService.findBySourceAndPropertyName("cc", "rest.max.connections"))
                .thenReturn(mockProperty(maxConnections));

        when(propertyService.findBySourceAndPropertyName("cc", "rest.max.connections.per.route"))
                .thenReturn(mockProperty(maxConnectionsPerRoute));

        when(environment.getProperty("credit.connectionTimeOut", "10000"))
                .thenReturn("10");
    }

    private RestTemplate executeRestTemplateTest() throws Exception {

        SSLContext sslContext = mock(SSLContext.class);

        SSLConnectionSocketFactory sslSocketFactory =
                mock(SSLConnectionSocketFactory.class);

        PoolingHttpClientConnectionManager connectionManager =
                mock(PoolingHttpClientConnectionManager.class);

        SSLContextBuilder sslContextBuilder =
                mock(SSLContextBuilder.class);

        SSLConnectionSocketFactoryBuilder socketFactoryBuilder =
                mock(SSLConnectionSocketFactoryBuilder.class);

        PoolingHttpClientConnectionManagerBuilder connectionManagerBuilder =
                mock(PoolingHttpClientConnectionManagerBuilder.class);

        HttpClientBuilder httpClientBuilder =
                mock(HttpClientBuilder.class);

        CloseableHttpClient httpClient = mock(CloseableHttpClient.class);

        try (
            MockedStatic<SSLContexts> sslContexts =
                    mockStatic(SSLContexts.class);

            MockedStatic<SSLConnectionSocketFactoryBuilder> socketFactories =
                    mockStatic(SSLConnectionSocketFactoryBuilder.class);

            MockedStatic<PoolingHttpClientConnectionManagerBuilder> managers =
                    mockStatic(PoolingHttpClientConnectionManagerBuilder.class);

            MockedStatic<HttpClients> httpClients =
                    mockStatic(HttpClients.class)
        ) {

            // SSL context mocking
            sslContexts.when(SSLContexts::custom)
                    .thenReturn(sslContextBuilder);

            when(sslContextBuilder.setProtocol("TLSv1.2"))
                    .thenReturn(sslContextBuilder);

            when(sslContextBuilder.loadTrustMaterial(
                    any(File.class), any(char[].class)))
                    .thenReturn(sslContextBuilder);

            when(sslContextBuilder.build())
                    .thenReturn(sslContext);

            // SSL socket factory mocking
            socketFactories.when(SSLConnectionSocketFactoryBuilder::create)
                    .thenReturn(socketFactoryBuilder);

            when(socketFactoryBuilder.setSslContext(sslContext))
                    .thenReturn(socketFactoryBuilder);

            when(socketFactoryBuilder.build())
                    .thenReturn(sslSocketFactory);

            // Connection manager mocking
            managers.when(PoolingHttpClientConnectionManagerBuilder::create)
                    .thenReturn(connectionManagerBuilder);

            when(connectionManagerBuilder.setSSLSocketFactory(sslSocketFactory))
                    .thenReturn(connectionManagerBuilder);

            when(connectionManagerBuilder.setMaxConnTotal(any(Integer.class)))
                    .thenReturn(connectionManagerBuilder);

            when(connectionManagerBuilder.setMaxConnPerRoute(any(Integer.class)))
                    .thenReturn(connectionManagerBuilder);

            when(connectionManagerBuilder.build())
                    .thenReturn(connectionManager);

            // HTTP client mocking
            httpClients.when(HttpClients::custom)
                    .thenReturn(httpClientBuilder);

            when(httpClientBuilder.setConnectionManager(connectionManager))
                    .thenReturn(httpClientBuilder);

            when(httpClientBuilder.setDefaultHeaders(any()))
                    .thenReturn(httpClientBuilder);

            when(httpClientBuilder.build())
                    .thenReturn(httpClient);

            // Execute production method
            return config.restTemplate();
        }
    }

    @Test
    void testRestTemplateWithCustomConnections() throws Exception {

        mockPropertyService("50", "10");

        RestTemplate template = executeRestTemplateTest();

        assertNotNull(template);
    }

    @Test
    void testRestTemplateWithDefaultConnections() throws Exception {

        mockPropertyService(null, null);

        RestTemplate template = executeRestTemplateTest();

        assertNotNull(template);
    }

    @Test
    void testBasicAuthHeaderPrivateMethod() throws Exception {

        Method method = CCRestTemplateConfig.class.getDeclaredMethod(
                "basicAuthHeader", String.class, String.class);

        method.setAccessible(true);

        String result = (String) method.invoke(config, "user", "pass");

        assertNotNull(result);
        assertTrue(result.startsWith("Basic "));
    }
}
