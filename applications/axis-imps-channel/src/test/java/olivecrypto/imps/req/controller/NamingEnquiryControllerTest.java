package olivecrypto.imps.req.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import olivecrypto.imps.namingenquiry.service.NamingEnquiryService;
import olivecrypto.imps.service.LoggingService;

@WebMvcTest(NamingEnquiryController.class)
class NamingEnquiryControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private LoggingService loggingService;

    @MockBean
    private NamingEnquiryService namingEnquiryService;

    private String p2aUrl = "/mSwitch/impsp2a";
    private String p2pUrl = "/mSwitch/impsp2p";


    @Test
    void testProcessP2ANameInquiry() throws Exception {
        mockMvc.perform(post(p2aUrl)
                .param("MOB_SERVICE_PROVIDER_ID", "1001")
                .param("REQUEST_ID", "REQ12345")
                .param("REQUEST_TYPE", "N")
                .param("REMITTOR_MOBILE_NUMBER", "9999999999")
                .param("REMITTOR_MMID", "1234567")
                .param("REMITTOR_ACCNT_NUM", "123456789012")
                .param("BENE_ACCNT_NUM", "987654321098")
                .param("BENE_IFSC", "IFSC001")
                .param("REMITTOR_NAME", "Siva")
                .param("REMARKS", "test")
                .param("TRAN_INIT_CHANNEL_NAME", "MOBILE")
                .param("CHECKSUM", "abc123")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void testProcessP2PNameInquiry() throws Exception {
        mockMvc.perform(post(p2pUrl)
                .param("REQUEST_TYPE", "N")
                .param("MOB_SERVICE_PROVIDER_ID", "2002")
                .param("REQUEST_ID", "REQ56789")
                .param("REMITTOR_MOBILE_NUMBER", "8888888888")
                .param("REMITTOR_MMID", "7654321")
                .param("REMITTOR_ACCNT_NUM", "223344556677")
                .param("REMITTOR_NAME", "Ram")
                .param("BENE_MOBILE_NUMBER", "7777777777")
                .param("BENE_MMID", "4567890")
                .param("REMARKS", "p2p test")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void testHomeEndpoint() throws Exception {
        mockMvc.perform(get("/mSwitch/home"))
                .andExpect(status().isOk());
    }
}
