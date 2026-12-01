package olivecrypto.imps.cache.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.dao.service.PropertyConfigurationService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class PropertySerivceDataImplTest {

    @Mock
    private PropertyConfigurationService propertyConfigService;

    @InjectMocks
    private PropertySerivceDataImpl propertySerivceDataImpl;

    private PropertyConfiguration propertyConfiguration;

    @BeforeEach
    void setup() {
        propertyConfiguration = new PropertyConfiguration();
        propertyConfiguration.setPropertyValue("TEST_VALUE");
    }

    // ===================== getAll =====================

    @Test
    void testGetAll_success() {
        List<PropertyConfiguration> mockList =
                Arrays.asList(propertyConfiguration);

        when(propertyConfigService.findAll()).thenReturn(mockList);

        List<Object> result = propertySerivceDataImpl.getAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(propertyConfigService, times(1)).findAll();
    }

    @Test
    void testGetAll_emptyList() {
        when(propertyConfigService.findAll())
                .thenReturn(Collections.emptyList());

        List<Object> result = propertySerivceDataImpl.getAll();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(propertyConfigService, times(1)).findAll();
    }

    // ===================== getDetails =====================

    @Test
    void testGetDetails_success() {
        when(propertyConfigService.findProperty("SOURCE", "PROP"))
                .thenReturn(propertyConfiguration);

        String result = propertySerivceDataImpl
                .getDetails("SOURCE", "PROP");

        assertEquals("TEST_VALUE", result);
        verify(propertyConfigService, times(1))
                .findProperty("SOURCE", "PROP");
    }

    @Test
    void testGetDetails_nullPropertyConfiguration() {
        when(propertyConfigService.findProperty("SOURCE", "PROP"))
                .thenReturn(null);

        assertThrows(NullPointerException.class, () ->
                propertySerivceDataImpl.getDetails("SOURCE", "PROP"));

        verify(propertyConfigService, times(1))
                .findProperty("SOURCE", "PROP");
    }
}