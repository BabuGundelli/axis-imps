package olivecrypto.imps.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ReqTraceFields;

class FindNbinServiceImplTest {

    @Mock
    PropertyService propertyService;

    @InjectMocks
    FindNbinServiceImpl service;

    PropertyConfiguration property;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

        property = mock(PropertyConfiguration.class);

        when(property.getPropertyValue()).thenReturn("123456");
        when(propertyService.findBySourceAndPropertyName("imps", "axisbin"))
                .thenReturn(property);

        service.init(); // simulate @PostConstruct
    }

    // -------------------------------------------------------
    // trace null -> exception
    // -------------------------------------------------------
    @Test
    void test_findNbin_traceNull() {

        IMPSException ex = assertThrows(IMPSException.class,
                () -> service.findNbin(null));

    }

    // -------------------------------------------------------
    // contextMap null -> exception
    // -------------------------------------------------------
    @Test
    void test_findNbin_contextMapNull() {

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = null;

        IMPSException ex = assertThrows(IMPSException.class,
                () -> service.findNbin(trace));

    }

    // -------------------------------------------------------
    // ONUS branch
    // -------------------------------------------------------
    @Test
    void test_findNbin_ONUS() throws Exception {

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.apiName = "TESTAPI";
        trace.txnId = "TXN123";

        trace.contextMap.put(ReqTraceFields.NBIN, "123456");

        service.findNbin(trace);

        assertEquals("ONUS", trace.contextMap.get("ONUSOFFUS"));
    }

    // -------------------------------------------------------
    // OFFUS branch
    // -------------------------------------------------------
    @Test
    void test_findNbin_OFFUS() throws Exception {

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.apiName = "TESTAPI";
        trace.txnId = "TXN456";

        trace.contextMap.put(ReqTraceFields.NBIN, "999999");

        service.findNbin(trace);

        assertEquals("OFFUS", trace.contextMap.get("ONUSOFFUS"));
    }
}