package olivecrypto.imps.bank;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.net.MalformedURLException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;

import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.AccountsTypeConfigService;
import olivecrypto.imps.dao.service.CBSResponseCodeService;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.AccountsTypeConfig;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.meta.valadd.PrepareValAddResponse;
import olivecrypto.imps.service.CreateImpsDbService;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
public class BankValAddServiceImplTest {

    @InjectMocks
    BankValAddServiceImpl service;
    
    @Mock
    PropertyService propertyConfigService;

    @Mock
    AumService aumService;

    @Mock
    NameEnqTranlogService tranLogService;

    @Mock
    ImpsConnector impsConnector;

    @Mock
    PrepareValAddResponse respValAddService;

    @Mock
    CreateImpsDbService impsDbService;

    @Mock
    Logger logger;
    
    @Mock
    MUX mockMux;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
//        ReflectionTestUtils.setField(service, "orgId", "ORG123");
//        ReflectionTestUtils.setField(service, "bankName", "XYZBANK");
    }

    @Test
    public void testProcessP2PFailure() throws MalformedURLException, Exception {
        ReqValAddData reqValAddData = new ReqValAddData();
        reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2PEnquiry");
        
        Txn txn = new Txn();
        txn.setId("txn123");
        reqValAddData.txn = txn;
        
        Payer payer = new Payer();
        payer.setMobnum("1234567890");  // Mobile number
        payer.setMmid("TEST1234567");   // MMID
        reqValAddData.setPayer(payer);
        Payee payee = new Payee();
        payee.mobileNum = "9876543210";
        payee.mmid = "MMID1234";
        reqValAddData.payee = payee;
        PropertyConfiguration channelConfig = new PropertyConfiguration();
        channelConfig.setPropertyValue("400005");
        when(propertyConfigService.findBySourceAndPropertyName("this.channelid", "AUM"))
            .thenReturn(channelConfig);

        PropertyConfiguration actionConfig = new PropertyConfiguration();
        actionConfig.setPropertyValue("AXIS");
        when(propertyConfigService.findBySourceAndPropertyName("this.action", "AUM"))
            .thenReturn(actionConfig);

        PropertyConfiguration urlConfig = new PropertyConfiguration();
        urlConfig.setPropertyValue("https://localhost:443/soapbody");
        when(propertyConfigService.findBySourceAndPropertyName("this.url", "AUM"))
            .thenReturn(urlConfig);
        NameEnqTranlog mockTranLog = new NameEnqTranlog();
        mockTranLog.setRrn("testRrn123");
        when(impsDbService.create(any(ReqValAddData.class))).thenReturn(mockTranLog);
        
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);
        when(aumService.getByMobileNoNbinMas(
            "400005", 
            "https://localhost:443/soapbody", 
            reqValAddData,
            "AXIS"
        )).thenReturn(""); 
        
        try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
            MUX mockMux = mock(MUX.class);
            qmuxMock.when(() -> QMUX.getMUX("testMux")).thenReturn(mockMux);
            
            when(mockMux.isConnected()).thenReturn(true);
            
            ISOMsg mockResponse = new ISOMsg();
            mockResponse.setMTI("1210");
            mockResponse.set(39, "M1"); 
            mockResponse.set(125, "12345678901234567890123456789012345678901234567890123456789012345");
            when(mockMux.request(any(ISOMsg.class), anyLong())).thenReturn(null);
            service.processP2P(reqValAddData);
        }
        verify(respValAddService, Mockito.never()).prepareRespValAdd(any());
    }
    
    @Test
    public void testProcessP2P() throws Exception {
        ReqValAddData reqValAddData = new ReqValAddData();
        reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2PEnquiry");
        
        Txn txn = new Txn();
        txn.setId("txn123");
        reqValAddData.txn = txn;
        
        Payer payer = new Payer();
        payer.setMobnum("1234567890");  // Mobile number
        payer.setMmid("TEST1234567");   // MMID
        reqValAddData.setPayer(payer);
        Payee payee = new Payee();
        payee.mobileNum = "9876543210";
        payee.mmid = "MMID1234";
        reqValAddData.payee = payee;
        PropertyConfiguration channelConfig = new PropertyConfiguration();
        channelConfig.setPropertyValue("400005");
        when(propertyConfigService.findBySourceAndPropertyName("this.channelid", "AUM"))
            .thenReturn(channelConfig);

        PropertyConfiguration actionConfig = new PropertyConfiguration();
        actionConfig.setPropertyValue("AXIS");
        when(propertyConfigService.findBySourceAndPropertyName("this.action", "AUM"))
            .thenReturn(actionConfig);

        PropertyConfiguration urlConfig = new PropertyConfiguration();
        urlConfig.setPropertyValue("https://localhost:443/soapbody");
        when(propertyConfigService.findBySourceAndPropertyName("this.url", "AUM"))
            .thenReturn(urlConfig);
        NameEnqTranlog mockTranLog = new NameEnqTranlog();
        mockTranLog.setRrn("testRrn123");
        when(impsDbService.create(any(ReqValAddData.class))).thenReturn(mockTranLog);
        
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);
        when(aumService.getByMobileNoNbinMas(
                "400005", 
                "https://localhost:443/soapbody", 
                reqValAddData,
                "AXIS"
            )).thenReturn("1234567890"); 
        
        try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
            MUX mockMux = mock(MUX.class);
            qmuxMock.when(() -> QMUX.getMUX("testMux")).thenReturn(mockMux);
            
            when(mockMux.isConnected()).thenReturn(true);
            
            ISOMsg mockResponse = new ISOMsg();
            mockResponse.setMTI("1210");
            mockResponse.set(39, "000");  // Must be "00" or "000"
            mockResponse.set(125, "12345678901234567890123456789012345678901234567890123456789012345");
            when(mockMux.request(any(ISOMsg.class), anyLong())).thenReturn(mockResponse);
            service.processP2P(reqValAddData);
        }
        
//        verify(respValAddService).processRespValAdd(
//            any(ReqValAddData.class)
//        );
    }
    
    @Test
    void testProcessP2A_WithMuxInteraction() throws Exception {
        ReqValAddData reqValAddData = new ReqValAddData();
        reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
        
        Payee payee = new Payee();
        payee.acnum = "1234567890";
        payee.acifsc = "TEST1234567";
        reqValAddData.payee = payee;
        
        NameEnqTranlog mockTranLog = new NameEnqTranlog();
        mockTranLog.setRrn("testRrn123");
        when(impsDbService.create(any(ReqValAddData.class))).thenReturn(mockTranLog);
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);
        try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
            MUX mockMux = mock(MUX.class);
            qmuxMock.when(() -> QMUX.getMUX("testMux")).thenReturn(mockMux);
            when(mockMux.isConnected()).thenReturn(true);
            ISOMsg mockResponse = new ISOMsg();
            mockResponse.setMTI("1210");
            mockResponse.set(39, "000");
            mockResponse.set(125, "12345678901234567890123456789012345678901234567890123456789012345");
            when(mockMux.request(any(ISOMsg.class), Mockito.anyLong())).thenReturn(mockResponse);
            
            service.processP2A(reqValAddData);
//            verify(mockMux).isConnected();
            verify(mockMux).request(any(ISOMsg.class), Mockito.anyLong());
        }
        
        verify(tranLogService).save(any(NameEnqTranlog.class));
    }
    
    @Test
    void testProcessP2A_DatabaseException() {
        ReqValAddData req = new ReqValAddData();
        req.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
        
        // Simulate database failure
        when(impsDbService.create(any(ReqValAddData.class)))
            .thenThrow(new RuntimeException("DB connection failed"));
        
        service.processP2A(req);
        
        // Verify error was logged and no further processing
        verify(respValAddService, Mockito.never()).prepareRespValAdd(any());
    }

    @Test
    void testProcessP2A_CBSConnectionException() {
        ReqValAddData req = new ReqValAddData();
        req.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
        Payee payee = new Payee();
        payee.acnum = "1234567890";
        req.payee = payee;
        
        when(impsDbService.create(any())).thenReturn(new NameEnqTranlog());
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);
        try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
        	
            qmuxMock.when(() -> QMUX.getMUX("testMux"))
                .thenThrow(new NotFoundException("MUX not found"));
            
            service.processP2A(req);
        }
        
        // Verify no response was sent
        verify(respValAddService, Mockito.never()).prepareRespValAdd(any());
    }

    @Test
    void testProcessP2P_AUMServiceException() throws MalformedURLException, Exception {
        ReqValAddData req = new ReqValAddData();
        req.impsReqTrace = new IMPSReqTrace("txn123", "P2PEnquiry");
        Payer payer = new Payer();
        payer.setMobnum("1234567890");
        req.setPayer(payer);
        Payee payee = new Payee();
        payee.mmid = "TEST123";
        req.payee = payee;
        Txn txn =new  Txn();
        txn.id="bdhsajkm";
        req.txn=txn;
        
        when(impsDbService.create(any())).thenReturn(new NameEnqTranlog());
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);
        when(aumService.getByMobileNoNbinMas(any(), any(), any(), any()))
            .thenThrow(new Exception("AUM service down"));
        
        service.processP2P(req);
        
    }

    @Test
    void testProcessP2P_CBSISOException() throws MalformedURLException, Exception {
        ReqValAddData req = new ReqValAddData();
        req.impsReqTrace = new IMPSReqTrace("txn123", "P2PEnquiry");
        Payer payer = new Payer();
        payer.setMobnum("1234567890");
        payer.setMmid("TEST123");
        req.setPayer(payer);
        Payee payee = new Payee();
        payee.mmid = "TEST456";
        req.payee = payee;
        Txn txn = new Txn();
        txn.setCustRef("custRef123");
        req.txn = txn;
        
        when(impsDbService.create(any())).thenReturn(new NameEnqTranlog());
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);
        when(aumService.getByMobileNoNbinMas(any(), any(), any(), any()))
            .thenReturn("1234567890");
        PropertyConfiguration muxConfig1 = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig1);        
        try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
            MUX mockMux = mock(MUX.class);
            qmuxMock.when(() -> QMUX.getMUX("testMux")).thenReturn(mockMux);
            
            when(mockMux.isConnected()).thenReturn(true);
            when(mockMux.request(any(ISOMsg.class), anyLong()))
                .thenThrow(new ISOException("ISO packing error"));
            
            service.processP2P(req);
        }
        
        // Verify no success response was sent
        verify(respValAddService, Mockito.never()).prepareRespValAdd(any());
    }

    @Test
    void testPrepareCBSNamingEnquiry_StringIndexException() throws Exception {
        ReqValAddData req = new ReqValAddData();
        req.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
        
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);        
        try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
            MUX mockMux = mock(MUX.class);
            qmuxMock.when(() -> QMUX.getMUX("testMux")).thenReturn(mockMux);
            
            when(mockMux.isConnected()).thenReturn(true);
            
            ISOMsg mockResponse = new ISOMsg();
            mockResponse.setMTI("1210");
            mockResponse.set(39, "00");
            // Field 125 too short for substring operations
            mockResponse.set(125, "12345");
            when(mockMux.request(any(ISOMsg.class), anyLong())).thenReturn(mockResponse);
            service.prepareCBSNamingEnquiry(req, "1234567890", "testRrn");
            
        }
    }

    @Test
    void testPrepareNaminEnquiry_ISOException() {
        IMPSReqTrace trace = new IMPSReqTrace("txn123", "P2AEnquiry");
        
        // Force ISOException during message creation
        ISOMsg result = service.prepareNaminEnquiry("account", "rrn123", trace);
        
        // Should return partially created message
        assert result != null;
    }
    
    @Test
    void testProcessP2P_DatabaseSaveException() throws MalformedURLException, Exception {
        ReqValAddData req = new ReqValAddData();
        req.impsReqTrace = new IMPSReqTrace("txn123", "P2PEnquiry");
        Payer payer = new Payer();
        payer.setMobnum("1234567890");
        payer.setMmid("TEST123");
        req.setPayer(payer);
        Payee payee = new Payee();
        payee.mmid = "TEST456";
        req.payee = payee;
        Txn txn=new Txn();
        txn.id="dns";
        req.txn=txn;
//        when(impsDbService.create(any())).thenReturn(new TranLog());
        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("40005");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);
        when(aumService.getByMobileNoNbinMas(any(), any(), any(), any()))
            .thenReturn("1234567890");
        
        doThrow(new RuntimeException("DB save failed")).when(tranLogService).save(any(NameEnqTranlog.class));
        
        service.processP2P(req);
    }
    
    
    @Test
    void testPrepareCBSNamingEnquiry_StringIndexExceptio1n() throws Exception {
        ReqValAddData req = new ReqValAddData();
        req.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");

        PropertyConfiguration muxConfig = new PropertyConfiguration();
        muxConfig.setPropertyValue("testMux");
        when(propertyConfigService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux"))
            .thenReturn(muxConfig);

        try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
            MUX mockMux = mock(MUX.class);
            qmuxMock.when(() -> QMUX.getMUX("testMux")).thenReturn(mockMux);

            // We need a latch to wait for async callback
            CountDownLatch latch = new CountDownLatch(1);

            // Stub the request(...) with listener
            doAnswer(invocation -> {
                ISOResponseListener listener = invocation.getArgument(2);
                ISOMsg mockResponse = new ISOMsg();
                mockResponse.setMTI("1210");
                mockResponse.set(39, "00");
                mockResponse.set(125, "12345"); // intentionally short
                listener.responseReceived(mockResponse, null);
                latch.countDown(); // signal callback completed
                return null;
            }).when(mockMux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class), any());

            // Call the service
            service.prepareCBSNamingEnquiry(req, "1234567890", "testRrn");

            // Wait until callback finishes
            assertTrue(latch.await(2, TimeUnit.SECONDS), "Listener was not invoked in time");
        }
    }

   // 1139-Issue Regarding Truncated Beneficiary Name in Pennyless API Response
    @Mock
    private ISOMsg res;
    
    @Mock
    private ISOMsg request;
    
    
    @Mock
    AccountsTypeConfigService accountsTypeConfigService;
    
    @Mock
    CBSResponseCodeService cbsResponseCodeService;
    @Test
    void testProcessRespValAdd_Approved() throws ISOException {
    	  ReqValAddData reqValAddData = new ReqValAddData();
          reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
          CBSResponseCode cbsResponseCode=new CBSResponseCode();
          cbsResponseCode.setCbsrc("000");
          cbsResponseCode.setImpsrc("00");

          String field125 = String.format("%-150s",
                  "SBACCT12345XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX" +
                  String.format("%-99s", "BENEFICIARY NAME"));

          ISOMsg res = new ISOMsg();
          res.set(39, "000");
          res.set(125, field125);

          when(cbsResponseCodeService.findByCbsrc("000"))
                  .thenReturn(cbsResponseCode);

          service.processRespValAdd(res, request, reqValAddData);

          verify(respValAddService).prepareRespValAdd(reqValAddData);
       //   Mockito.assertEquals(ResultCode.APPROVED,
                 // reqValAddData.impsReqTrace.responsecode);
    }
    
    
    
    @Test
    void testAccountTypeValidation_ConfiguredAccountType() {
        IMPSReqTrace trace = new IMPSReqTrace("TXN1", "API");

        AccountsTypeConfig config = new AccountsTypeConfig();
        config.setAccounttype("SAVINGS");
        
        Mockito.when(accountsTypeConfigService.findBySchemetype("SBA"))
                .thenReturn(config);

        String result =
                service.accountTypeValidations("SBA123", trace);
        System.out.println("Result: "+result);
        
    }
}
    
