package olivecrypto.imps.cc.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.test.util.ReflectionTestUtils;

import jakarta.xml.soap.SOAPException;
import olivecrypto.imps.cc.virtual.post.vo.Result;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CreditCardTranlogService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CreditCardTranlog;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransactionResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransactionResponse2;

@ExtendWith(MockitoExtension.class)
class CreditCardPaymentPostingTest {

    @Mock
    private CreditClient creditCardApi;

    @Mock
    private TranLogService tranLogService;

    @Mock
    private PropertyService propertyService;

    @Mock
    private CreditCardTranlogService creditCardTranlogService;

    private Jaxb2Marshaller jaxb2Marshaller;

    @InjectMocks
    private CreditCardPaymentPosting service;

    private IMPSReqTrace reqTrace;
    private TranLog tranLog;

    
    
    @BeforeEach
    void setup() throws Exception {

        reqTrace = new IMPSReqTrace();
        reqTrace.apiName = "IMPS_CC";
        reqTrace.txnId = "TXN123";
        reqTrace.contextMap = new HashMap<>();

        tranLog = new TranLog();
        tranLog.setRrn("RRN123");
        tranLog.setAmount(10); // paise
        tranLog.setBeneaccountnumber("1234567890123456");

        reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        reqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, "9876543210987654");

        PropertyConfiguration token = new PropertyConfiguration();
        token.setPropertyValue("AAFF");

        PropertyConfiguration url = new PropertyConfiguration();
        url.setPropertyValue("http://dummy-url");

        PropertyConfiguration action = new PropertyConfiguration();
        action.setPropertyValue("SOAP_ACTION");

        lenient().when(propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN"))
                .thenReturn(token);
        lenient().when(propertyService.findBySourceAndPropertyName("CREDITCARD", "posting.url"))
                .thenReturn(url);
        lenient().when(propertyService.findBySourceAndPropertyName("CREDITCARD", "posting.soap.action"))
                .thenReturn(action);

        // JAXB marshal → do nothing
//        doNothing().when(jaxb2Marshaller).marshal(any(), any());
        

        jaxb2Marshaller = new Jaxb2Marshaller();
        jaxb2Marshaller.setContextPath(
            "olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices"
        );
        jaxb2Marshaller.afterPropertiesSet();

        service = new CreditCardPaymentPosting(
            creditCardApi,
            tranLogService,
            propertyService,
            creditCardTranlogService
        );

        // Inject manually (field injection)
        ReflectionTestUtils.setField(service, "jaxb2Mashaller", jaxb2Marshaller);
    
    }

    @Test
    void testProcessPaymentPosting_successResponse() throws SOAPException {

        PostTransactionResponse response = new PostTransactionResponse();
        PostTransactionResponse2 rw = new PostTransactionResponse2();
        olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result result = new olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result();
        result.setCode(1);
        rw.setResult(result);
        rw.setResponseCode("00");
        response.setPostTransactionResult(rw);
        System.out.println(response.getPostTransactionResult().getResult());
        when(creditCardApi.postCreditCard(any(), any(), any()))
                .thenReturn(response);

        service.processPaymentPosting(reqTrace);

    }

    @Test
    void testProcessPaymentPosting_16DigitCreditCardFlow() throws SOAPException {

        tranLog.setBeneaccountnumber("9112345678901234");

        CreditCardTranlog ccLog = new CreditCardTranlog();
        ccLog.setVirtualnumber("9999888877776666");

        lenient().when(creditCardTranlogService.findByRrn("RRN123"))
                .thenReturn(ccLog);

        lenient().when(creditCardApi.postCreditCard(any(), any(), any()))
                .thenReturn(null);

        service.processPaymentPosting(reqTrace);

    }

    @Test
    void testProcessPaymentPosting_responseWithoutResult() throws SOAPException {

        PostTransactionResponse response = new PostTransactionResponse();
        response.setPostTransactionResult(new PostTransactionResponse2());

        when(creditCardApi.postCreditCard(any(), any(), any()))
                .thenReturn(response);

        service.processPaymentPosting(reqTrace);

        verify(creditCardApi).postCreditCard(any(), any(), any());
    }

    @Test
    void testProcessPaymentPosting_exceptionFlow() {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenThrow(new RuntimeException("DB down"));

        service.processPaymentPosting(reqTrace);

        // No exception should propagate
        verifyNoInteractions(creditCardApi);
    }
}
