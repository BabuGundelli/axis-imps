package olivecrypto.imps.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.AccountProvidersService;
import olivecrypto.imps.data.RespAccPvd;
import olivecrypto.imps.data.RespAccPvdListData;
import olivecrypto.imps.data.RespListAccPvdData;
import olivecrypto.imps.domain.AccountProviders;
import olivecrypto.imps.serviceImpl.RespListAccProviderServiceImpl;

@ExtendWith(MockitoExtension.class)
class RespListAccProviderServiceImplTest {

    @InjectMocks
    private RespListAccProviderServiceImpl service;

    @Mock
    private AccountProvidersService accountProvidersService;

    private RespListAccPvdData data;
    private IMPSReqTrace trace;

    @BeforeEach
    void setUp() {
        // Prepare IMPSReqTrace
        trace = new IMPSReqTrace();
        trace.txnId = "TXN001";
        trace.apiName = "API1";
        trace.contextMap = new HashMap<>();
        // Prepare data wrapper
        data = new RespListAccPvdData();
        data.impsReqTrace = trace;
        // Create wrapper for respAccPvdListData
        data.respAccPvdListData = new RespAccPvdListData();
        // Add two sample RespAccPvd entries
        RespAccPvd p1 = new RespAccPvd();
        p1.setIin("IIN1"); p1.setUrl("URL1"); p1.setSpocEmail("email1");
        p1.setProds("prod1"); p1.lastModifiedTs = "20250726"; p1.setSpocName("Name1");
//        p1.setActive(true); p1.setIfsc("IFSC1"); p1.setName("Provider1"); p1.setSpocPhone("12345");

        RespAccPvd p2 = new RespAccPvd();
        p2.setIin("IIN2"); p2.setUrl("URL2"); p2.setSpocEmail("email2");
        p2.setProds("prod2"); p2.lastModifiedTs = "20250727"; p2.setSpocName("Name2");
//        p2.setActive(false); p2.setIfsc("IFSC2"); p2.setName("Provider2"); p2.setSpocPhone("67890");

        List<RespAccPvd> list = Arrays.asList(p1, p2);
        data.respAccPvdListData.respAccPvd = list;
    }

    @Test
    void process_success_savesAllProviders() {
        service.process(data);
        ArgumentCaptor<AccountProviders> captor = ArgumentCaptor.forClass(AccountProviders.class);
        verify(accountProvidersService, times(2)).save(captor.capture());

        List<AccountProviders> saved = captor.getAllValues();
        assertEquals(2, saved.size());
        // verify first saved object
        AccountProviders a1 = saved.get(0);
        assertEquals("IIN1", a1.getIin());
        assertEquals("URL1", a1.getUrl());
        assertEquals("email1", a1.getSpocEmail());
        assertEquals("prod1", a1.getProds());
        assertEquals("20250726", a1.getUpdatedBy());
        assertEquals("Name1", a1.getSpocName());
        assertEquals("IFSC1", a1.getIfsc());
        assertEquals("Provider1", a1.getName());
        assertEquals("12345", a1.getSpocPhone());
    }

    @Test
    void process_exception_logsAndContinues() {
        doThrow(new RuntimeException("DB down")).when(accountProvidersService).save(any());
        RespListAccProviderServiceImpl spySvc = spy(service);
        ReflectionTestUtils.setField(spySvc, "accountProvidersService", accountProvidersService);
        assertDoesNotThrow(() -> spySvc.process(data));
        verify(accountProvidersService, times(1)).save(any());
    }
}
