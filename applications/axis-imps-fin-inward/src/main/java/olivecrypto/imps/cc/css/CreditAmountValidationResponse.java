package olivecrypto.imps.cc.css;

import lombok.Data;

@Data
public class CreditAmountValidationResponse {

    private Response Response;

    @Data
    public static class Response {

        private Header Header;
        private Body Body;
    }

    @Data
    public static class Header {

        private String Result;
        private String RespCode;
        private String RespDesc;
    }

    @Data
    public static class Body {

        private CreditAmountValidation CreditAmountValidationResponse;
    }

    @Data
    public static class CreditAmountValidation {

        private String IsAllowed;
        private String MaskedCardNo;
        private String CardHolderName;
        private String OutstandingAmnt;
        private String MaxAmntAllowed;
    }
}