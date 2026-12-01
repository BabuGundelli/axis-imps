package olivecrypto.imps.css;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.cc.css.CreateCreditCardTranlogService;
import olivecrypto.imps.cc.css.CreditAmountValidationResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CreditCardTranlogService;
import olivecrypto.imps.domain.CreditCardTranlog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class CreateCreditCardTranlogServiceTest {

    @Mock
    private CreditCardTranlogService creditcardService;

    @InjectMocks
    private CreateCreditCardTranlogService service;

    @Captor
    private ArgumentCaptor<CreditCardTranlog> captor;

    private IMPSReqTrace trace;

    @BeforeEach
    void setup() {
        trace = new IMPSReqTrace();
        trace.txnId = "TXN123456";
        trace.apiName = "CSS_VALIDATION";
    }

    // ---------- Helper Methods ----------

    private TranLog createTranLog(String beneAccount) {
        TranLog log = new TranLog();
        log.setTxnid("TXN001qwerty1234567sdfghjk");
        log.setRrn("234567890122345");
        log.setAmount(5000);
        log.setBeneaccountnumber(beneAccount);
        return log;
    }
/*Response preparation */
    private CreditAmountValidationResponse createResponse(String result,
                                                         String respCode,
                                                         String respDesc,
                                                         String allow,
                                                         String holderName) {

        CreditAmountValidationResponse response = new CreditAmountValidationResponse();

        CreditAmountValidationResponse.Response res = new CreditAmountValidationResponse.Response();
        CreditAmountValidationResponse.Header header = new CreditAmountValidationResponse.Header();
        CreditAmountValidationResponse.Body body = new CreditAmountValidationResponse.Body();
        CreditAmountValidationResponse.CreditAmountValidation validation =
                new CreditAmountValidationResponse.CreditAmountValidation();

        header.setResult(result);
        header.setRespCode(respCode);
        header.setRespDesc(respDesc);

        validation.setIsAllowed(allow);
        validation.setCardHolderName(holderName);

        body.setCreditAmountValidationResponse(validation);
        res.setHeader(header);
        res.setBody(body);
        response.setResponse(res);

        return response;
    }


    @Test
    void saveCreditCardTranLog_virtualCard_success() {

        TranLog tranLog = createTranLog("9198765432101234");
        CreditAmountValidationResponse response =
                createResponse("SUCCESS", "000", "Request Succeeded", "Yes", "BHARGAV");

        service.saveCreditCardTranLog(tranLog, response, trace, true);

        verify(creditcardService).save(captor.capture());

        CreditCardTranlog saved = captor.getValue();

        assertAll(
                () -> assertEquals("TXN001qwerty1234567sdfghjk", saved.getTxnid()),
                () -> assertEquals("234567890122345", saved.getRrn()),
                () -> assertEquals("5000", saved.getAmount()),
                () -> assertEquals("9198765432101234", saved.getVirtualnumber()),
                () -> assertEquals("9876543210", saved.getMobile()),
                () -> assertNull(saved.getCardnumber()),
                () -> assertEquals(ResultCode.TXN_SUCESS, saved.getVerifyrc()),
                () -> assertEquals("SUCCESS", saved.getResult()),
                () -> assertEquals("000", saved.getResponsecode()),
                () -> assertEquals("Request Succeeded", saved.getRespdescription()),
                () -> assertEquals("Yes", saved.getAllow()),
                () -> assertEquals("BHARGAV", saved.getCardholdername()),
                () -> assertNotNull(saved.getCreatedate()),
                () -> assertNotNull(saved.getUpdatedate())
        );
    }


    @Test
    void saveCreditCardTranLog_normalCard_failure() {

        TranLog tranLog = createTranLog("5432123412341234");
        CreditAmountValidationResponse response =
                createResponse("FAILED", "102", "Amount exceeded", "No", "TEST USER");

        service.saveCreditCardTranLog(tranLog, response, trace, false);

        verify(creditcardService).save(captor.capture());

        CreditCardTranlog saved = captor.getValue();

        assertAll(
                () -> assertEquals("5432123412341234", saved.getCardnumber()),
                () -> assertNull(saved.getVirtualnumber()),
                () -> assertNull(saved.getMobile()),
                () -> assertEquals(ResultCode.INVALID_MAS, saved.getVerifyrc()),
                () -> assertEquals("FAILED", saved.getResult()),
                () -> assertEquals("102", saved.getResponsecode()),
                () -> assertEquals("Amount exceeded", saved.getRespdescription()),
                () -> assertEquals("No", saved.getAllow()),
                () -> assertEquals("TEST USER", saved.getCardholdername())
        );
    }


    @Test
    void saveCreditCardTranLog_blankCssFields() {

        TranLog tranLog = createTranLog("5432123412341234");
        CreditAmountValidationResponse response =
                createResponse("", "", "", "", "");

        service.saveCreditCardTranLog(tranLog, response, trace, true);

        verify(creditcardService).save(captor.capture());

        CreditCardTranlog saved = captor.getValue();

        assertAll(
                () -> assertNull(saved.getResult()),
                () -> assertNull(saved.getResponsecode()),
                () -> assertNull(saved.getRespdescription()),
                () -> assertNull(saved.getAllow()),
                () -> assertNull(saved.getCardholdername()),
                () -> assertEquals(ResultCode.TXN_SUCESS, saved.getVerifyrc())
        );
    }


    @Test
    void saveCreditCardTranLog_nullAmount() {

        TranLog tranLog = createTranLog("5432123412341234");
        tranLog.setAmount(null);

        CreditAmountValidationResponse response =
                createResponse("SUCCESS", "000", "OK", "Yes", "RAM");

        service.saveCreditCardTranLog(tranLog, response, trace, true);

        verify(creditcardService).save(captor.capture());

        CreditCardTranlog saved = captor.getValue();

        assertNull(saved.getAmount());
    }


    @Test
    void saveCreditCardTranLog_exceptionWhileSaving() {

        TranLog tranLog = createTranLog("5432123412341234");
        CreditAmountValidationResponse response =
                createResponse("SUCCESS", "000", "OK", "Yes", "VIJAY");

        doThrow(new RuntimeException("DB Error"))
                .when(creditcardService)
                .save(any(CreditCardTranlog.class));

        assertDoesNotThrow(() ->
                service.saveCreditCardTranLog(tranLog, response, trace, true));

        verify(creditcardService).save(any(CreditCardTranlog.class));
    }
}