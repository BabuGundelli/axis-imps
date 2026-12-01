
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class InwardFinKillServiceTest {

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private PropertyService propertyService;

    @Test
    void checkFinKill_TimeGapExceedsTimeout_ShouldReturnTrue() {

        InwardFinKillService service = new InwardFinKillService(propertyService);

        when(propertyService.findBySourceAndPropertyName(
                "inward.fin", "fin.kill.rc").getPropertyValue())
                .thenReturn("12");

        when(propertyService.findBySourceAndPropertyName(
                "inward.fin", "fin.kill.timeout").getPropertyValue())
                .thenReturn("5000");

        IMPSReqTrace reqTrace = mock(IMPSReqTrace.class);
        when(reqTrace.getTimeGap()).thenReturn(6000L);

        boolean result = service.checkFinKill(reqTrace);

        assertEquals(true, result);
        assertEquals("12", reqTrace.responsecode);

        verify(reqTrace).addNewEntry("DECLINED_BY_FINKILL");
    }

    @Test
    void checkFinKill_TimeGapBelowTimeout_ShouldReturnFalse() {

        InwardFinKillService service = new InwardFinKillService(propertyService);

        when(propertyService.findBySourceAndPropertyName(
                "inward.fin", "fin.kill.rc").getPropertyValue())
                .thenReturn("12");

        when(propertyService.findBySourceAndPropertyName(
                "inward.fin", "fin.kill.timeout").getPropertyValue())
                .thenReturn("5000");

        IMPSReqTrace reqTrace = mock(IMPSReqTrace.class);
        when(reqTrace.getTimeGap()).thenReturn(3000L);

        boolean result = service.checkFinKill(reqTrace);

        assertFalse(result);

        verify(reqTrace, never()).addNewEntry("DECLINED_BY_FINKILL");
    }

    @Test
    void checkFinKill_TimeGapEqualsTimeout_ShouldReturnFalse() {

        InwardFinKillService service = new InwardFinKillService(propertyService);

        when(propertyService.findBySourceAndPropertyName(
                "inward.fin", "fin.kill.rc").getPropertyValue())
                .thenReturn("12");

        when(propertyService.findBySourceAndPropertyName(
                "inward.fin", "fin.kill.timeout").getPropertyValue())
                .thenReturn("5000");

        IMPSReqTrace reqTrace = mock(IMPSReqTrace.class);
        when(reqTrace.getTimeGap()).thenReturn(5000L);

        boolean result = service.checkFinKill(reqTrace);

        assertFalse(result);

        verify(reqTrace, never()).addNewEntry("DECLINED_BY_FINKILL");
    }
}
