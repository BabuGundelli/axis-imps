package olivecrypto.imps.bank;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.AccountsTypeConfigService;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.meta.valadd.PrepareValAddResponse;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class BankValAddServiceImplTest2 {

	    @Mock
	    private CbsResponseCodeMapService cbsResponseCodeService;

	    @Mock
	    private AccountsTypeConfigService accountsTypeConfigService;

	    @Mock
	    private ISOMsg res;

	    @Mock
	    private ISOMsg request;


	   @InjectMocks
       private BankValAddServiceImpl service;
	  
	    @Mock
	    private PrepareValAddResponse respValAddService;

	    @BeforeEach
	    void setup() {
	        service = new BankValAddServiceImpl(
	                propertyService,
	                aumService,
	                respValAddService,
	                cbsResponseCodeService,
	                accountsTypeConfigService
	        );
	    }
	


	    @Mock
	    private PropertyService propertyService;

	    @Mock
	    private AumService aumService;

	    @Test
	    void testInit() {
	        PropertyConfiguration prop = new PropertyConfiguration();
	        prop.setPropertyValue("30");

	        when(propertyService.findBySourceAndPropertyName(
	                eq("naming_enquiry"), eq("naming_enquiry_cbs_timeout")))
	                .thenReturn(prop);

	        service.init();

	        assertEquals("30", service.cbsTimeout);
	    }
	    
	    @Test
	    void nameWithLeadingSpaces() {
	    	
			ReqValAddData reqValAddData = new ReqValAddData();
			reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");

			reqValAddData.payee = new Payee();
			reqValAddData.payer = new Payer();
			reqValAddData.payer.setAcifsc("IFSC001");
			// Mock CBS response code
			CBSResponseCode cbsCode = new CBSResponseCode();
			cbsCode.setImpsrc(ResultCode.APPROVED);

			when(res.getString(39)).thenReturn("00");
			when(cbsResponseCodeService.findByCbsRc("00")).thenReturn(cbsCode);

			// Mock field 125 string (must have enough length)
			String field125 = "SBAINRSBEZY20230721A        +0000000405794196SANKET SANJAY DEORA HUF                                                                                                 +0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000005000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000405789196+0000000005500000+0000000411289196";

			when(res.getString(125)).thenReturn(field125);

			// Spy service to mock accountTypeValidations
			BankValAddServiceImpl spyService = Mockito.spy(service);
			doReturn("SAVINGS").when(spyService).accountTypeValidations(anyString(), any());

			// Execute
			spyService.processRespValAdd(res, request, reqValAddData);


			assertEquals("SANKET SANJAY DEORA HUF",
					reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME));

	    }
	    
	    @Test
	    void withpipeName() {
			ReqValAddData reqValAddData = new ReqValAddData();
			reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
			reqValAddData.payee = new Payee();
			reqValAddData.payer = new Payer();
			reqValAddData.payer.setAcifsc("IFSC001");
			// Mock CBS response code
			CBSResponseCode cbsCode = new CBSResponseCode();
			cbsCode.setImpsrc(ResultCode.APPROVED);
			when(res.getString(39)).thenReturn("00");
			when(cbsResponseCodeService.findByCbsRc("00")).thenReturn(cbsCode);
			// Mock field 125 string (must have enough length)
			String field125 = "SBAINRSBEZY20230721A        +0000000405794196SIVA                                                                                               hjgafajgfdas";
			when(res.getString(125)).thenReturn(field125);
			// Spy service to mock accountTypeValidations
			BankValAddServiceImpl spyService = Mockito.spy(service);
			doReturn("SAVINGS").when(spyService).accountTypeValidations(anyString(), any());
			// Execute
			spyService.processRespValAdd(res, request, reqValAddData);

			String beneName = (String) reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME);
			System.out.println("BeneName : "+beneName);
			assertEquals("SIVA                                                                                               h",
					reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME));

	    }

	    
	    
	    @Test
	    void trailspaces() {
			ReqValAddData reqValAddData = new ReqValAddData();
			reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
			reqValAddData.payee = new Payee();
			reqValAddData.payer = new Payer();
			reqValAddData.payer.setAcifsc("IFSC001");
			// Mock CBS response code
			CBSResponseCode cbsCode = new CBSResponseCode();
			cbsCode.setImpsrc(ResultCode.APPROVED);
			when(res.getString(39)).thenReturn("00");
			when(cbsResponseCodeService.findByCbsRc("00")).thenReturn(cbsCode);
			// Mock field 125 string (must have enough length)
			String field125 = "SBAINRSBEZY20230721A        +0000000405794196    SANKET SANJAY DEORA HUF          | hlkgfsdfsdlhsefjhsdlkflsdk                                                                                       +0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000005000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000405789196+0000000005500000+0000000411289196";
			when(res.getString(125)).thenReturn(field125);
			// Spy service to mock accountTypeValidations
			BankValAddServiceImpl spyService = Mockito.spy(service);
			doReturn("SAVINGS").when(spyService).accountTypeValidations(anyString(), any());
			// Execute
			spyService.processRespValAdd(res, request, reqValAddData);

			String beneName = (String) reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME);
			System.out.println("BeneName : "+beneName);
			assertEquals("    SANKET SANJAY DEORA HUF          | hlkgfsdfsdlhsefjhsdlkflsdk",
					reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME));

	    }
	    
	    
	    @Test
	    void nameWithAccountholderandManagername() {
			ReqValAddData reqValAddData = new ReqValAddData();
			reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");
			reqValAddData.payee = new Payee();
			reqValAddData.payer = new Payer();
			reqValAddData.payer.setAcifsc("IFSC001");
			// Mock CBS response code
			CBSResponseCode cbsCode = new CBSResponseCode();
			cbsCode.setImpsrc(ResultCode.APPROVED);
			when(res.getString(39)).thenReturn("00");
			when(cbsResponseCodeService.findByCbsRc("00")).thenReturn(cbsCode);
			// Mock field 125 string (must have enough length)
			String field125 = "SBAINRSBEZY20230721A        +0000000405794196SANKET SANJAY DEORA HUF    | hlkgfsdfsdlhsefjhsdlkflsdkqwertyuiopasdfghjklSivaSatyanarayanamarlapatiSivaSatyanarayanamar                                                                                       +0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000005000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000405789196+0000000005500000+0000000411289196";
			when(res.getString(125)).thenReturn(field125);
			// Spy service to mock accountTypeValidations
			BankValAddServiceImpl spyService = Mockito.spy(service);
			doReturn("SAVINGS").when(spyService).accountTypeValidations(anyString(), any());
			// Execute
			spyService.processRespValAdd(res, request, reqValAddData);

			String beneName = (String) reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME);
			System.out.println("BeneName : "+beneName);
			assertEquals("SANKET SANJAY DEORA HUF    | hlkgfsdfsdlhsefjhsdlkflsdkqwertyuiopasdfghjkl",
					reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME));

	    }
	    
	    
	    @Test
	    void failureCase() {
	    	
			ReqValAddData reqValAddData = new ReqValAddData();
			reqValAddData.impsReqTrace = new IMPSReqTrace("txn123", "P2AEnquiry");

			reqValAddData.payee = new Payee();
			reqValAddData.payer = new Payer();
			reqValAddData.payer.setAcifsc("IFSC001");
			// Mock CBS response code
			CBSResponseCode cbsCode = new CBSResponseCode();
			cbsCode.setImpsrc("91");

			when(res.getString(39)).thenReturn("907");
			when(cbsResponseCodeService.findByCbsRc("907")).thenReturn(cbsCode);

			// Mock field 125 string (must have enough length)
			String field125 = "SBAINRSBEZY20230721A        +0000000405794196SANKET SANJAY DEORA HUF                                                                                                 +0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000005000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000000000000+0000000405789196+0000000005500000+0000000411289196";

			when(res.getString(125)).thenReturn(field125);

			// Spy service to mock accountTypeValidations
			BankValAddServiceImpl spyService = Mockito.spy(service);
			doReturn("SAVINGS").when(spyService).accountTypeValidations(anyString(), any());

			PropertyConfiguration p=new PropertyConfiguration();
			p.setSource("m1.to.12.enable");
			p.setPropertyName("inward");
			p.setPropertyValue("true");
			
			PropertyConfiguration p1=new PropertyConfiguration();
			p1.setSource("m1.to.12.enable");
			p1.setPropertyName("ifsccodes");
			p1.setPropertyValue("IFSC001,IFSC002");
			 // Mock property values
			    when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward"))
			            .thenReturn(p);

			    when(propertyService.findBySourceAndPropertyName("m1.to.12.enable", "ifsccodes"))
			            .thenReturn(p1);

			// Execute
			spyService.processRespValAdd(res, request, reqValAddData);


			assertEquals("SANKET SANJAY DEORA HUF",
					reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME));

	    }
}