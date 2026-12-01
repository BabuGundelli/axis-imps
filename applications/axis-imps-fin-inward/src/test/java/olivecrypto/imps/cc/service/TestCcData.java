package olivecrypto.imps.cc.service;

import olivecrypto.imps.cc.virtual.post.vo.CreditCardResponse;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardResponseBody;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardResponseMain;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardResponseMainHeader;
import olivecrypto.imps.cc.virtual.post.vo.FetchCardStatusResponse;
import olivecrypto.imps.cc.virtual.post.vo.Result;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse2;

public final class TestCcData {

    private TestCcData() {
    }

    // -------------------------------------------------------
    // JSON (Virtual Card) RESPONSE BUILDERS
    // -------------------------------------------------------

    public static CreditCardResponseMain creditCardSuccessResponse(String encryptedValue) {

        CreditCardResponseMain main = new CreditCardResponseMain();
        CreditCardResponse response = new CreditCardResponse();
        CreditCardResponseMainHeader mResp = new CreditCardResponseMainHeader();
        CreditCardResponseBody body = new CreditCardResponseBody();
        FetchCardStatusResponse fetch = new FetchCardStatusResponse();
        fetch.encryptedResponse = encryptedValue;
        body.fetchCardStatusResponse = fetch;
        response.body = body;
        response.header = mResp;
        main.response = response;
        return main;
    }

    public static String decryptedSuccessJson() {
        return "{\n" +
                "  \"responseBody\": {\n" +
                "    \"record\": {\n" +
                "      \"cardNumber\": \"1234567890123456\",\n" +
                "      \"cardStatus\": \"ACTIVE\",\n" +
                "      \"mobileNumber\": \"9876543210\",\n" +
                "      \"accountSerNumber\": \"9198765432101234\"\n" +
                "    }\n" +
                "  }\n" +
                "}";
    }

    public static String decryptfailJson() {
        return "{\n" +
                "  \"responseBody\": {\n" +
                "    \"record\": {\n" +
                "      \"cardNumber\": \"1234567890123456\",\n" +
                "      \"cardStatus\": \"INACTIVE\",\n" +
                "      \"mobileNumber\": \"9876543210\",\n" +
                "      \"accountSerNumber\": \"9198765432101234\"\n" +
                "    }\n" +
                "  }\n" +
                "}";
    }
    public static String decryptedJsonWithStatus(String status) {
        return "{\n" +
                "  \"responseBody\": {\n" +
                "    \"record\": {\n" +
                "      \"cardNumber\": \"1234567890123456\",\n" +
                "      \"cardStatus\": \"" + status + "\",\n" +
                "      \"mobileNumber\": \"9876543210\",\n" +
                "      \"accountSerNumber\": \"9198765432101234\"\n" +
                "    }\n" +
                "  }\n" +
                "}";
    }

    // -------------------------------------------------------
    // SOAP (NON-VIRTUAL CARD) RESPONSE BUILDERS
    // -------------------------------------------------------

    public static EntityInquiryResponse2 soapSuccess() {

        EntityInquiryResponse2 response = new EntityInquiryResponse2();
        EntityInquiryResponse re= new EntityInquiryResponse();
        
        olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result r = new olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result();
        r.setCode(0); // FAILURE

        re.setResult(r);
        response.setEntityInquiryResult(re);
        return response;
    }

    public static EntityInquiryResponse2 soapFailure() {

        EntityInquiryResponse2 response = new EntityInquiryResponse2();
        EntityInquiryResponse result =
                new EntityInquiryResponse();

        olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result r = new olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result();
        r.setCode(1); // FAILURE

        result.setResult(r);
        response.setEntityInquiryResult(result);

        return response;
    }
}
