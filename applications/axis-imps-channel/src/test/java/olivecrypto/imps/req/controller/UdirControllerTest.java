package olivecrypto.imps.req.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.request.async.DeferredResult;

import com.fasterxml.jackson.databind.ObjectMapper;

import olivecrypto.imps.common.CommonRequest;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.UdirService;
import olivecrypto.imps.util.ChannelProperties;

class UdirControllerTest {

    @Mock
    private UdirService udirService;

    @Mock
    private ChannelProperties channelProperties;

    private MockMvc mockMvc;

    private ObjectMapper mapper = new ObjectMapper();

    private UdirController controller;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);

        when(channelProperties.udirTimeOut()).thenReturn("30000");
        when(channelProperties.bankname()).thenReturn("TESTBANK");

        controller = new UdirController(udirService, channelProperties);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void testUdirTest() throws Exception {

        mockMvc.perform(get("/mSwitch/udir"))
                .andExpect(status().isOk());

    }

    @Test
    void testRaiseComplaint() throws Exception {

        RaiseComplaint req = new RaiseComplaint();
        req.request_id = "REQ001";

        mockMvc.perform(post("/mSwitch/raisecomplaint")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).processComplaintRequest(
                any(RaiseComplaint.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                anyString(),
                eq(false));

    }

    @Test
    void testCheckStatus() throws Exception {

        ReqChkTxnStatus req = new ReqChkTxnStatus();
        req.request_id = "REQ002";

        mockMvc.perform(post("/mSwitch/udir/checkstatus")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).processUdirCheckStatus(
                any(ReqChkTxnStatus.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                anyString(),
                eq(false));

    }

    @Test
    void testRaiseComplaintEnc() throws Exception {

        CommonRequest req = new CommonRequest();
        req.requestid = "REQ003";

        mockMvc.perform(post("/mSwitch/raisecomplaint/enc")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).processRaiseRequestenc(
                any(CommonRequest.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                anyString(),
                eq(true));

    }

    @Test
    void testEncryptRaiseComplaint() throws Exception {

        RaiseComplaint req = new RaiseComplaint();
        req.request_id = "REQ004";

        mockMvc.perform(post("/mSwitch/raisecomplaintenc")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).encrequest(
                any(RaiseComplaint.class),
                any(),
                eq(false));

    }

    @Test
    void testEncryptCheckStatus() throws Exception {

        ReqChkTxnStatus req = new ReqChkTxnStatus();
        req.request_id = "REQ005";

        mockMvc.perform(post("/mSwitch/udir/checkstatusenc")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).encCheckStatus(
                any(ReqChkTxnStatus.class),
                any());

    }

    @Test
    void testCheckStatusEnc() throws Exception {

        CommonRequest req = new CommonRequest();
        req.requestid = "REQ006";

        mockMvc.perform(post("/mSwitch/udir/checkstatus/enc")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).processUdirCheckStatusenc(
                any(CommonRequest.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                anyString(),
                eq(true));

    }

    @Test
    void testProcessRaiseComplaintV1() throws Exception {

        RaiseComplaint req = new RaiseComplaint();
        req.request_id = "REQ007";

        mockMvc.perform(post("/mSwitch/v1/raisecomplaint")
                .param("channel", "MOB")
                .param("requestid", "REQ007")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).processComplaintRequest(
                any(RaiseComplaint.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                anyString(),
                eq(false));

    }

    @Test
    void testProcessCheckStatusV1() throws Exception {

        ReqChkTxnStatus req = new ReqChkTxnStatus();
        req.request_id = "REQ008";

        mockMvc.perform(post("/mSwitch/v1/udir/checkstatus")
                .param("channel", "MOB")
                .param("requestid", "REQ008")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(udirService).processUdirCheckStatus(
                any(ReqChkTxnStatus.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                anyString(),
                eq(false));

    }

}