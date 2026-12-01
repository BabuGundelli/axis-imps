package olivecrypto.imps.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.service.impl.SewaValidationServiceImpl;
import olivecrypto.imps.util.AESUtil;

@ExtendWith(MockitoExtension.class)
class SewaValidationServiceImplTest {

    @Mock
    private PropertyService propertyService;

    private SewaValidationServiceImpl service;

    @BeforeEach
    void setup() {
        service = new SewaValidationServiceImpl(propertyService);

        // mock property values
        PropertyConfiguration user = mock(PropertyConfiguration.class);
        PropertyConfiguration pwd = mock(PropertyConfiguration.class);
        PropertyConfiguration key = mock(PropertyConfiguration.class);

        when(user.getPropertyValue()).thenReturn("admin");
        when(pwd.getPropertyValue()).thenReturn("secret");
        when(key.getPropertyValue()).thenReturn("publicKey");

        when(propertyService.findBySourceAndPropertyName("sewa", "username"))
                .thenReturn(user);
        when(propertyService.findBySourceAndPropertyName("sewa", "password"))
                .thenReturn(pwd);
        when(propertyService.findBySourceAndPropertyName("sewa", "key"))
                .thenReturn(key);

        // call @PostConstruct manually
        service.init();
    }

    // -------------------------------------------------
    // ✅ SUCCESS CASE
    // -------------------------------------------------
    @Test
    void processSewa_whenValidCredentials_shouldReturnImpsSwitch() {

        try (MockedStatic<AESUtil> aesMock = mockStatic(AESUtil.class)) {

            aesMock.when(() -> AESUtil.decryptAES128("encUser", "publicKey"))
                    .thenReturn("admin");
            aesMock.when(() -> AESUtil.decryptAES128("encPwd", "publicKey"))
                    .thenReturn("secret");

            String result = service.processSewa(" encUser ", " encPwd ");

            assertEquals("IMPS SWITCH", result);
        }
    }

    // -------------------------------------------------
    // ✅ INVALID CREDENTIALS
    // -------------------------------------------------
    @Test
    void processSewa_whenInvalidCredentials_shouldReturnInvalid() {

        try (MockedStatic<AESUtil> aesMock = mockStatic(AESUtil.class)) {

            aesMock.when(() -> AESUtil.decryptAES128(anyString(), anyString()))
                    .thenReturn("wrong");

            String result = service.processSewa("encUser", "encPwd");

            assertEquals("INVALID CREDENTIALS", result);
        }
    }

    // -------------------------------------------------
    // ✅ EXCEPTION PATH
    // -------------------------------------------------
    @Test
    void processSewa_whenExceptionOccurs_shouldReturnError() {

        try (MockedStatic<AESUtil> aesMock = mockStatic(AESUtil.class)) {

            aesMock.when(() -> AESUtil.decryptAES128(anyString(), anyString()))
                    .thenThrow(new RuntimeException("AES failure"));

            String result = service.processSewa("encUser", "encPwd");

            assertEquals("ERROR", result);
        }
    }
}
