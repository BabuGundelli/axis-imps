package olivecrypto.imps.serviceImpl;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.IFSCService;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.domain.IFSC;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.serviceImpl.FindNbinServiceImpl;

@ExtendWith(MockitoExtension.class)
class FindNbinServiceImplTest {

    @Mock
    private IFSCService ifscService;
    
    @Mock
    private NBinService nBinService;
    
    @Spy
    @InjectMocks
    private FindNbinServiceImpl findNbinService;
    @Mock
    Environment env;
    @Mock
    Gson gson;
    
    private P2ANamingInquiryRequest request;
    private IMPSReqTrace reqTrace;
    DeferredResult<P2AResponse> dr=new DeferredResult();
    @BeforeEach
    void setUp() {
        request = new P2ANamingInquiryRequest();
        reqTrace = new IMPSReqTrace();
        request.reqTrace = reqTrace;
        request.reqTrace.contextMap = new java.util.HashMap<>();
    	request.reqTrace.contextMap.put("DEFERREDRESULT", dr);
        request.beneifsc = "ABCD1234567";
    }

    @Test
    void testFindNbin_WhenIfscHasNbin() {
        IFSC mockIfsc = new IFSC();
        mockIfsc.setNbin("VALIDNBIN");
        when(ifscService.findByIfsc("ABCD1234567")).thenReturn(mockIfsc);
        findNbinService.findNbin(request);
        verify(findNbinService, never()).publishP2AResponse(anyString(), anyString(), eq(request));
        verify(nBinService, never()).findByNbin(anyString());
        assert request.reqTrace.contextMap.get("NBIN").equals("VALIDNBIN");
    }

    @Test
    void testFindNbin_WhenIfscMissingNbinButNbinTableHasIt() {
        IFSC mockIfsc = new IFSC();
        NBin mockNBin = new NBin();
        mockNBin.setNbin("FALLBACKNBIN");
        
        when(ifscService.findByIfsc("ABCD1234567")).thenReturn(mockIfsc);
        when(nBinService.findByNbin("ABCD")).thenReturn(mockNBin);
        findNbinService.findNbin(request);
        verify(findNbinService, never()).publishP2AResponse(anyString(), anyString(), eq(request));
        assert request.reqTrace.contextMap.get("NBIN").equals("FALLBACKNBIN");
    }

    @Test
    void testFindNbin_WhenNbinNotFoundAnywhere() {
        when(ifscService.findByIfsc("ABCD1234567")).thenReturn(null);
        when(nBinService.findByNbin("ABCD")).thenReturn(null);
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        findNbinService.findNbin(request);
        assert !request.reqTrace.contextMap.containsKey("NBIN");
    }

    @Test
    void testFindNbin_WhenIfscHasEmptyNbinButNbinTableHasIt() {
        IFSC mockIfsc = new IFSC();
        mockIfsc.setNbin(""); 
        NBin mockNBin = new NBin();
        mockNBin.setNbin("VALIDNBIN");
        when(ifscService.findByIfsc("ABCD1234567")).thenReturn(mockIfsc);
        when(nBinService.findByNbin("ABCD")).thenReturn(mockNBin);
        findNbinService.findNbin(request);
        verify(findNbinService, never()).publishP2AResponse(anyString(), anyString(), eq(request));
        assert request.reqTrace.contextMap.get("NBIN").equals("VALIDNBIN");
    }

    @Test
    void testFindNbin_WhenExceptionOccurs() {
        when(ifscService.findByIfsc("ABCD1234567")).thenThrow(new RuntimeException("DB Error"));
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        findNbinService.findNbin(request);
        verify(findNbinService).publishP2AResponse("96", "System Malfunction", request);
        assert !request.reqTrace.contextMap.containsKey("NBIN");
    }
}