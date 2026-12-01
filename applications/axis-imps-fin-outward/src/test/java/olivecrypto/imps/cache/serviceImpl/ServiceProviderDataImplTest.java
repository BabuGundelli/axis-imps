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

import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.mapper.ServiceProviderMapper;

@ExtendWith(MockitoExtension.class)
class ServiceProviderDataImplTest {

    @Mock
    private ServiceProviderService serviceProviderService;

    @Mock
    private ServiceProviderMapper serviceProviderMapper;

    @InjectMocks
    private ServiceProviderDataImpl serviceProviderDataImpl;

    private ServiceProvider serviceProvider;

    @BeforeEach
    void setup() {
        serviceProvider = new ServiceProvider();
        serviceProvider.setMspId("MSP001");
    }

    // ===================== getAllServiceProvoders =====================

    @Test
    void testGetAllServiceProviders_success() {

        List<ServiceProvider> mockList =
                Arrays.asList(serviceProvider);

        when(serviceProviderService.findAll())
                .thenReturn(mockList);

        List<Object> result =
                serviceProviderDataImpl.getAllServiceProvoders();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(serviceProviderService, times(1)).findAll();
    }

    @Test
    void testGetAllServiceProviders_emptyList() {

        when(serviceProviderService.findAll())
                .thenReturn(Collections.emptyList());

        List<Object> result =
                serviceProviderDataImpl.getAllServiceProvoders();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(serviceProviderService, times(1)).findAll();
    }

    // ===================== getServiceProvider =====================

    @Test
    void testGetServiceProvider_success() {

        when(serviceProviderService.getByMSPId("MSP001"))
                .thenReturn(serviceProvider);

        ServiceProvider result =
                serviceProviderDataImpl.getServiceProvider("MSP001");

        assertNotNull(result);
        assertEquals("MSP001", result.getMspId());
        verify(serviceProviderService, times(1))
                .getByMSPId("MSP001");
    }

    @Test
    void testGetServiceProvider_nullCase() {

        when(serviceProviderService.getByMSPId("MSP001"))
                .thenReturn(null);

        ServiceProvider result =
                serviceProviderDataImpl.getServiceProvider("MSP001");

        assertNull(result);
        verify(serviceProviderService, times(1))
                .getByMSPId("MSP001");
    }
}