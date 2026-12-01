package olivecrypto.imps.req.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.benelookup.service.BenelookupService;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.CommonVo;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.util.ChannelProperties;

class PayeeNameLookupControllerTest {

    @Mock
    private BenelookupService benelookupService;

    @Mock
    private ChannelProperties channelProperties;

    private MockMvc mockMvc;

    private final ObjectMapper mapper = new ObjectMapper();

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);

        when(channelProperties.bankname()).thenReturn("TESTBANK");
        when(channelProperties.benelookupTimeout()).thenReturn("30000");

        PayeeNameLookupController controller =
                new PayeeNameLookupController(benelookupService, channelProperties);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void testGetPayeeName() throws Exception {

        CommonVo request = new CommonVo();

        mockMvc.perform(post("/mSwitch/payeelookup")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(benelookupService).processRequest(
                any(CommonVo.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any());

    }

    @Test
    void testEncryptedPayeeLookup() throws Exception {

        BeneLookUpRequest request = new BeneLookUpRequest();
        request.requestid = "REQ123";

        mockMvc.perform(post("/mSwitch/payeelookupenc")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(benelookupService).processRequestenc(
                any(BeneLookUpRequest.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                any(IMPSReqTrace.class));

    }

    @Test
    void testV1PayeeLookup() throws Exception {

        BeneLookUpRequest request = new BeneLookUpRequest();

        mockMvc.perform(post("/mSwitch/v1/payeelookup")
                .param("channel", "MOBILE")
                .param("requestid", "REQ999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(benelookupService).processRequest(
                any(BeneLookUpRequest.class),
                ArgumentMatchers.<DeferredResult<Result<String>>>any(),
                any(IMPSReqTrace.class));

    }
}