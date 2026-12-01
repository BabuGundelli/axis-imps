import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.EntityStanService;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class AxisHandlerTest {

    @InjectMocks
    private AxisHandler axisHandler;

    @Mock
    private PropertyService propertyService;

    @Mock
    private EntityStanService entityStanService;

    @Mock
    private NBinService nBinService;

    private IMPSReqTrace trace;
    private TranLog tranLog;
    private ISOMsg msg;

    @BeforeEach
    void setup() throws Exception {

        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        tranLog = new TranLog();

        tranLog.setRemarks("PAYMENT123");
        tranLog.setRemittoraccountnumber("123456789012");
        tranLog.setRemittorMobileNumber("919999999999");
        tranLog.setBeneMobileNumber("9888888888");
        tranLog.setBenemmid("1234567");
        tranLog.setBeneaccountnumber("987654321012");
        tranLog.setTid("HDF12345");
        tranLog.setMspId("OTHER");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        msg = new ISOMsg();
        msg.set(11, "123456");
    }
    @Test
    void testPrepareOutward_P2A_Normal_WithNBIN() throws Exception {

        tranLog.setTrantype("48");

        trace.contextMap.put(ReqTraceFields.BENENAME, "BENEFICIARY");

        NBin nbin = new NBin();
        nbin.setName("STATE BANK OF INDIA");

        trace.contextMap.put("NBIN_TAB", nbin);
        String result = axisHandler.prepareOutward(trace, msg);
        System.out.println("Result: " + result);
        String[] arr = result.split("~");

        assertTrue(arr[0].contains("BENEFICIARY"));
        assertTrue(arr[0].contains("X321012"));

        assertEquals("HDF/PAYMENT12", arr[2]);
    }
}