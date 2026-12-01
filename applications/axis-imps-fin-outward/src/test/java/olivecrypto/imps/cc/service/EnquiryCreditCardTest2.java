package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

import java.lang.reflect.Field;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.google.gson.Gson;

import jakarta.xml.bind.JAXBException;
import jakarta.xml.soap.SOAPException;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CreditCardTranlogService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiry;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse2;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result;

@ExtendWith(MockitoExtension.class)
class EnquiryCreditCardTest2 {

    @Mock
    private TranLogService tranLogService;

    @Mock
    private PropertyService propertyService;

    @Mock
    private CreditClient creditCardApi;

    @Mock
    private CreditCardTranlogService creditCardTranlogService;

    @InjectMocks
    private ESBPostUtil esbPostUtil;
    @Mock
    RestTemplate restTemplate;

    @Mock
    private Gson gson;

    private Jaxb2Marshaller jaxb2Marshaller;

    @InjectMocks
    private EnquiryCreditCard enquiryService;

    private IMPSReqTrace trace;
    private TranLog tranLog;
    
    @Mock(answer = org.mockito.Answers.RETURNS_DEEP_STUBS)
    private WebClient webClient;

    @BeforeEach
    void setup() throws Exception {
        trace = new IMPSReqTrace();
        trace.apiName = "IMPS";
        trace.txnId = "TXN123";
        trace.contextMap = new HashMap<>();

        tranLog = new TranLog();
        tranLog.setRrn("RRN123");
        tranLog.setAmount(1000);
        tranLog.setBeneaccountnumber("9112345678901234");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "9112345678901234");

        enquiryService.ccCardSatuss = "ACTIVE,OPEN";
        enquiryService.publicKey = "dummyKey";
        enquiryService.ccurl = "http://dummy";
        enquiryService.printResponse = false;
        ReflectionTestUtils.setField(enquiryService, "ccCardSatuss", "ACTIVE");


        PropertyConfiguration token = new PropertyConfiguration();
        token.setPropertyValue("AAFF");
        lenient().when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN"))
                .thenReturn(token);
        
        jaxb2Marshaller = new Jaxb2Marshaller();
        jaxb2Marshaller.setContextPath(
            "olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices"
        );
        jaxb2Marshaller.afterPropertiesSet();

        enquiryService = new EnquiryCreditCard(tranLogService,propertyService, esbPostUtil, 
        		creditCardTranlogService, creditCardApi);
        ReflectionTestUtils.setField(enquiryService, "jaxb2Mashaller", jaxb2Marshaller);
        
//        Field field = ESBPostUtil.class.getDeclaredField("webClient");
//        field.setAccessible(true);
//        field.set(esbPostUtil, webClient);
    }

    // -------------------------
    // 16-digit SUCCESS FLOW
    // -------------------------
    

	private PropertyConfiguration prop(String value) {
		PropertyConfiguration pc = new PropertyConfiguration();
		pc.setPropertyValue(value);
		return pc;
	}
    
    // -------------------------
    // 16-digit NULL RESPONSE
    // -------------------------
    @Test
    void testProcessEnquiry_non_virtualCard_nullResponse() throws SOAPException {

        tranLog.setBeneaccountnumber("1234567890");

        EntityInquiryResponse2 response = new EntityInquiryResponse2();
        EntityInquiryResponse e = new EntityInquiryResponse();
        
        Result r = new Result();
        r.setCode(0);
        e.setResult(r);
        response.setEntityInquiryResult(e);

        PropertyConfiguration url = new PropertyConfiguration();
        url.setPropertyValue("url");
        PropertyConfiguration act = new PropertyConfiguration();
        act.setPropertyValue("action");

        when(propertyService.findBySourceAndPropertyName("CREDITCARD", "url")).thenReturn(url);
        when(propertyService.findBySourceAndPropertyName("CREDITCARD", "soapAction")).thenReturn(act);
        when(creditCardApi.enquiryCreditCard(any(EntityInquiry.class), any(), any()))
                .thenReturn(null);
        String result = enquiryService.processEnquiry(trace);

        assertEquals("MQ", result);
    }

    // -------------------------
    // NON-16 DIGIT SOAP SUCCESS
    // -------------------------
    @Test
    void testProcessEnquiry_nonVirtual_success() throws SOAPException, JAXBException {

        tranLog.setBeneaccountnumber("1234567890");
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><EntityInquiryResponse xmlns=\"http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices\" xmlns:ns2=\"CTL.COM.Services\"><EntityInquiryResult><Header><MessageID>8facf41d-635e-4ff8-a02e-9f9c22c57c1d</MessageID><CorrelationID>60091285407\r\n"
        		+ "2</CorrelationID></Header><Result><Code>0</Code><SubCode>0</SubCode><Description></Description></Result><Customer><Number>200000000008415</Number><Account><Number>20000\r\n"
        		+ "0000008712</Number><AccountSerno>69185</AccountSerno><Data><ProductName>900</ProductName><LocalizedProduct>900</LocalizedProduct><CreditLimit>500000</CreditLimit><StGen\r\n"
        		+ "eral>NORM</StGeneral><Currency>356</Currency><Balance>2019789.33</Balance><LastTrxnDate>2057-04-02</LastTrxnDate><CurrentMinimumAmount>0</CurrentMinimumAmount><AccountT\r\n"
        		+ "ype>F</AccountType><CreateDate>2035-12-19</CreateDate><SpendingLimit>500000</SpendingLimit><DirectDebit>0</DirectDebit><ProductSerno>1004</ProductSerno><ProductShortCod\r\n"
        		+ "e>P0222</ProductShortCode><StFinanacial>NORM</StFinanacial><StAuthorization>NORM</StAuthorization><PaymentFreeMonth>N</PaymentFreeMonth><GracePeriod>-2</GracePeriod><Cu\r\n"
        		+ "tOffGracePeriod>2</CutOffGracePeriod><BillingMethod>S</BillingMethod><NextStatementDate>2057-10-12</NextStatementDate><MinimumToPayData><Amount>100</Amount><Percentage>\r\n"
        		+ "2</Percentage><Combination>Greater</Combination></MinimumToPayData><ExcludeFromProbe>N</ExcludeFromProbe><DataVersion>1135</DataVersion><ChargeOffAmount>0.00</ChargeOff\r\n"
        		+ "Amount><PaymentBehavior>TTTTTTTTTTTT</PaymentBehavior><InstalmentBalance>-1468.90</InstalmentBalance></Data><Statement><GenerateDate>2057-02-12</GenerateDate><OpeningBa\r\n"
        		+ "lance>2001493.59</OpeningBalance><ClosingBalance>2019903.33</ClosingBalance><MinDue>0</MinDue><DueDate>2057-02-19</DueDate><PrintDueDate>2057-02-17</PrintDueDate><Point\r\n"
        		+ "sAdded>23.00</PointsAdded><PointsRedeemed>0.00</PointsRedeemed><PointsAdjustedDebit>0.00</PointsAdjustedDebit><PointsAdjustedCredit>0.00</PointsAdjustedCredit><PointsEx\r\n"
        		+ "pired>0.00</PointsExpired><ClosingRewardPoints>42530.00</ClosingRewardPoints><OpeningRewardPoints>42507.00</OpeningRewardPoints><StatementDeliveryOption>1</StatementDel\r\n"
        		+ "iveryOption></Statement><Overdue><LastOverdueAmount>0</LastOverdueAmount><LastOverdueCycles>0</LastOverdueCycles><CurrentOverdueAmount>0</CurrentOverdueAmount><CurrentO\r\n"
        		+ "verdueCycles>0</CurrentOverdueCycles></Overdue><Payment><PaymentDate>2057-04-02</PaymentDate><PaymentAmount>171</PaymentAmount></Payment><Rewards><Amount>42530</Amount>\r\n"
        		+ "</Rewards><People><PersonEntity><Title>MR</Title><LastName>LNAMEZERO</LastName><SSN>AEJPI2478R</SSN><CustId>098900032</CustId><LanguageCode>en-GB</LanguageCode><Role>ow\r\n"
        		+ "ner</Role><LegalEntity>0</LegalEntity><DOB>1990-05-22</DOB><Gender>M</Gender><MaritalStatus>M</MaritalStatus><StGeneral>NORM</StGeneral><PersonSerno>46577</PersonSerno>\r\n"
        		+ "<Organization>AXIS BANK</Organization><Department>IT</Department><Position>MANAGER</Position><PersonType>0</PersonType><Resident>N</Resident><DataVersion>4</DataVersion\r\n"
        		+ "></PersonEntity></People><Extensions><Field Number=\"90142\" DataVersion=\"2\">1</Field></Extensions><Card><Number>4700110100061904</Number><CardSerno>102384</CardSerno><Da\r\n"
        		+ "ta><ProductName>521</ProductName><LocalizedProduct>521</LocalizedProduct><EmbossingName>indrajit</EmbossingName><EmbNameFromPerson>0</EmbNameFromPerson><ExpDate>1240</E\r\n"
        		+ "xpDate><StGeneral>M   </StGeneral><PrimaryCard>0</PrimaryCard><ProductSerno>60</ProductSerno><Virtual>0</Virtual><Activated>A</Activated><CardType>C</CardType><ProductS\r\n"
        		+ "hortCode>P0108</ProductShortCode><StFinancial>M   </StFinancial><StAuthorization>M   </StAuthorization><StEmbossing>NREN</StEmbossing><CreateDate>2035-12-20</CreateDate\r\n"
        		+ "><DefaultAccountType>30</DefaultAccountType><DataVersion>17</DataVersion><ACSEnrollmentStatus>N</ACSEnrollmentStatus><EmbossingValidFrom>2035-12-20</EmbossingValidFrom>\r\n"
        		+ "<LogAction>Upd_Status</LogAction></Data><People><PersonEntity><Title>MR</Title><FirstName>Jayesh</FirstName><LastName>Gaikwad</LastName><CustId>018900032</CustId><Langu\r\n"
        		+ "ageCode>en-GB</LanguageCode><Role>owner</Role><LegalEntity>0</LegalEntity><DOB>1990-04-10</DOB><Gender>T</Gender><MaritalStatus>M</MaritalStatus><StGeneral>NORM</StGene\r\n"
        		+ "ral><PersonSerno>46579</PersonSerno><PersonType>0</PersonType><DataVersion>1</DataVersion></PersonEntity></People><Authorization/></Card><Card><Number>XXXXXXXXXXXX3559<\r\n"
        		+ "/Number><CardSerno>102350</CardSerno><Data><ProductName>900</ProductName><LocalizedProduct>900</LocalizedProduct><EmbossingName>EMBOSSINGNAMEFOUR</EmbossingName><EmbNam\r\n"
        		+ "eFromPerson>0</EmbNameFromPerson><ExpDate>1240</ExpDate><StGeneral>NORM</StGeneral><PrimaryCard>1</PrimaryCard><ProductSerno>1004</ProductSerno><Virtual>0</Virtual><Act\r\n"
        		+ "ivated>A</Activated><CardType>C</CardType><ProductShortCode>P0222</ProductShortCode><StFinancial>NORM</StFinancial><StAuthorization>NORM</StAuthorization><StEmbossing>N\r\n"
        		+ "ORM</StEmbossing><CreateDate>2035-12-19</CreateDate><DefaultAccountType>30</DefaultAccountType><DataVersion>79</DataVersion><ACSEnrollmentStatus>N</ACSEnrollmentStatus>\r\n"
        		+ "<EmbossingValidFrom>2035-12-19</EmbossingValidFrom><LogAction>online file</LogAction></Data><People><PersonEntity><Title>MR</Title><LastName>LNAMEZERO</LastName><SSN>AE\r\n"
        		+ "JPI2478R</SSN><CustId>098900032</CustId><LanguageCode>en-GB</LanguageCode><Role>owner</Role><LegalEntity>0</LegalEntity><DOB>1990-05-22</DOB><Gender>M</Gender><MaritalS\r\n"
        		+ "tatus>M</MaritalStatus><StGeneral>NORM</StGeneral><PersonSerno>46577</PersonSerno><Organization>AXIS BANK</Organization><Department>IT</Department><Position>MANAGER</Position><PersonType>0</PersonType><Resident>N</Resident><DataVersion>4</DataVersion></PersonEntity></People><Authorization/><Extensions><Field Number=\"80164\" DataVersion=\"2\">1</Field></Extensions></Card></Account><DataVersion>0</DataVersion></Customer></EntityInquiryResult></EntityInquiryResponse>";
        xml = xml.replace("\r", "").replace("\n", "").replace("\t", "");

        EntityInquiryResponse2 response =Log.xmlToObject(xml, EntityInquiryResponse2.class);
//        EntityInquiryResponse2 response = new EntityInquiryResponse2();
//        EntityInquiryResponse e = new EntityInquiryResponse();
//        
//        Result r = new Result();
//        r.setCode(0);
//        e.setResult(r);
//        response.setEntityInquiryResult(e);

        when(creditCardApi.enquiryCreditCard(any(EntityInquiry.class), any(), any()))
                .thenReturn(response);

        PropertyConfiguration url = new PropertyConfiguration();
        url.setPropertyValue("url");
        PropertyConfiguration act = new PropertyConfiguration();
        act.setPropertyValue("action");

        when(propertyService.findBySourceAndPropertyName("CREDITCARD", "url")).thenReturn(url);
        when(propertyService.findBySourceAndPropertyName("CREDITCARD", "soapAction")).thenReturn(act);

        String result = enquiryService.processEnquiry(trace);

        assertEquals(ResultCode.TXN_SUCESS, result);
    }

    // -------------------------
    // NON-16 DIGIT INVALID
    // -------------------------
    @Test
    void testProcessEnquiry_nonVirtual_invalid() throws SOAPException {

        tranLog.setBeneaccountnumber("1234567890");

        EntityInquiryResponse2 response = new EntityInquiryResponse2();
        EntityInquiryResponse e = new EntityInquiryResponse();
        
        Result r = new Result();
        r.setCode(1);
        e.setResult(r);
        response.setEntityInquiryResult(e);

        when(creditCardApi.enquiryCreditCard(any(EntityInquiry.class), any(), any()))
                .thenReturn(response);

        PropertyConfiguration url = new PropertyConfiguration();
        url.setPropertyValue("url");
        PropertyConfiguration act = new PropertyConfiguration();
        act.setPropertyValue("action");

        when(propertyService.findBySourceAndPropertyName("CREDITCARD", "url")).thenReturn(url);
        when(propertyService.findBySourceAndPropertyName("CREDITCARD", "soapAction")).thenReturn(act);

        String result = enquiryService.processEnquiry(trace);

        assertEquals(ResultCode.INVALID_MAS, result);
    }

    // -------------------------
    // isContains coverage
    // -------------------------
    @Test
    void testIsContains() {
        enquiryService.ccCardSatuss = "A,B,C";
        assertTrue(enquiryService.isContains("A"));
        assertFalse(enquiryService.isContains("X"));
    }
}
