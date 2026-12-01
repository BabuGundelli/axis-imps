package olivecrypto.imps.service;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.cc.service.CreditCardService;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.efkon.service.EfkonService;
import olivecrypto.imps.eph.service.EphService;
import olivecrypto.imps.fitjee.service.FitJeeService;
import olivecrypto.imps.normal.services.NormalTxnService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class AccountBasedSelectorTest {

    @Mock PropertyService propertyService;
    @Mock FitJeeService fitJeeService;
    @Mock EfkonService efkonService;
    @Mock EphService ephService;
    @Mock CreditCardService ccService;
    @Mock NormalTxnService normalTxnService;

    @InjectMocks
    AccountBasedSelector selector;

    P2AOutwardRequest request;
    NameEnqSchema schema;

    @BeforeEach
    void setup() {
        request = new P2AOutwardRequest();
        request.beneAccntNum = "12345";
        request.beneIfsc = "IFSC001";

        request.reqTrace = new olivecrypto.imps.common.IMPSReqTrace();
        request.reqTrace.txnId = "TXN1";
        request.reqTrace.apiName = "API1";

        schema = new NameEnqSchema();
    }

    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }

    // 1️⃣ FitJee Branch
    @Test
    void test_fitjeeBranch() {
        when(propertyService.findBySourceAndPropertyName("accounts", "fitjee"))
                .thenReturn(mockProperty("12345,99999"));

        selector.accountBasedSelector(request, schema);

        verify(fitJeeService).processFitJee(request);
    }

    // 2️⃣ Efkon IFSC Branch
    @Test
    void test_efkonBranch() {

        when(propertyService.findBySourceAndPropertyName("accounts", "fitjee"))
                .thenReturn(mockProperty("99999"));

        when(propertyService.findBySourceAndPropertyName("efkon", "ifscs"))
                .thenReturn(mockProperty("IFSC001"));

        when(propertyService.findBySourceAndPropertyName("eph", "ifscs"))
                .thenReturn(mockProperty("IFSC002"));

        when(propertyService.findBySourceAndPropertyName("credit.card", "ifscs"))
                .thenReturn(mockProperty("IFSC003"));

        selector.accountBasedSelector(request, schema);

        verify(efkonService).processEfkon(request);
    }

    // 3️⃣ EPH Branch
    @Test
    void test_ephBranch() {

        request.beneIfsc = "IFSC002";

        when(propertyService.findBySourceAndPropertyName("accounts", "fitjee"))
                .thenReturn(mockProperty("99999"));

        when(propertyService.findBySourceAndPropertyName("efkon", "ifscs"))
                .thenReturn(mockProperty("IFSC001"));

        when(propertyService.findBySourceAndPropertyName("eph", "ifscs"))
                .thenReturn(mockProperty("IFSC002"));

        when(propertyService.findBySourceAndPropertyName("credit.card", "ifscs"))
                .thenReturn(mockProperty("IFSC003"));

        selector.accountBasedSelector(request, schema);

        verify(ephService).processEph(request);
    }

    // 4️⃣ Credit Card Branch
    @Test
    void test_creditCardBranch() {

        request.beneIfsc = "IFSC003";

        when(propertyService.findBySourceAndPropertyName("accounts", "fitjee"))
                .thenReturn(mockProperty("99999"));

        when(propertyService.findBySourceAndPropertyName("efkon", "ifscs"))
                .thenReturn(mockProperty("IFSC001"));

        when(propertyService.findBySourceAndPropertyName("eph", "ifscs"))
                .thenReturn(mockProperty("IFSC002"));

        when(propertyService.findBySourceAndPropertyName("credit.card", "ifscs"))
                .thenReturn(mockProperty("IFSC003"));

        selector.accountBasedSelector(request, schema);

        verify(ccService).processCc(request);
    }

    // 5️⃣ Default Branch
    @Test
    void test_defaultBranch() {

        request.beneIfsc = "UNKNOWN";

        when(propertyService.findBySourceAndPropertyName("accounts", "fitjee"))
                .thenReturn(mockProperty("99999"));

        when(propertyService.findBySourceAndPropertyName("efkon", "ifscs"))
                .thenReturn(mockProperty("IFSC001"));

        when(propertyService.findBySourceAndPropertyName("eph", "ifscs"))
                .thenReturn(mockProperty("IFSC002"));

        when(propertyService.findBySourceAndPropertyName("credit.card", "ifscs"))
                .thenReturn(mockProperty("IFSC003"));

        selector.accountBasedSelector(request, schema);

        verify(normalTxnService).processP2ANormalTxn(request, schema);
    }

    // 6️⃣ Exception Block Coverage
    @Test
    void test_exceptionBranch() {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenThrow(new RuntimeException("DB Error"));

        AccountBasedSelector spySelector = Mockito.spy(selector);

        doNothing().when(spySelector)
                .publishP2AResponse(any(), anyString(), any());

        spySelector.accountBasedSelector(request, schema);

        verify(spySelector)
                .publishP2AResponse(eq(ResultCode.SYSTEM_MALFUNCTION),
                        eq("SYSTEM_MALFUNCTION"), eq(request));
    }
}