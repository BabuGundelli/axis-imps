package olivecrypto.imps.dto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;

public record P2ATransactionRequest(
    @NotNull(message = "Mobile Service Provider ID is required")
    @JsonProperty("MOB_SERVICE_PROVIDER_ID")
    String mobServiceProviderId,

    @NotNull(message = "Request ID is required")
    @JsonProperty("REQUEST_ID")
    String requestId,

    @NotNull(message = "Request Type is required")
    @JsonProperty("REQUEST_TYPE")
    String requestType,

    @NotNull(message = "Remittor Mobile Number is required")
    @JsonProperty("REMITTOR_MOBILE_NUMBER")
    String remittorMobileNumber,

    @NotNull(message = "Remittor MMID is required")
    @JsonProperty("REMITTOR_MMID")
    String remittorMmid,

    @NotNull(message = "Remittor Account Number is required")
    @JsonProperty("REMITTOR_ACCNT_NUM")
    String remittorAccountNumber,

    @JsonProperty("REMITTOR_NAME")
    String remittorName,

    @NotNull(message = "Beneficiary Account Number is required")
    @JsonProperty("BENE_ACCNT_NUM")
    String beneAccountNumber,

    @NotNull(message = "Beneficiary IFSC is required")
    @JsonProperty("BENE_IFSC")
    String beneIfsc,

    @NotNull(message = "Amount is required")
    @JsonProperty("AMOUNT")
    String amount,

    @JsonProperty("REMARKS")
    String remarks,

    @JsonProperty("TRAN_INIT_CHANNEL_NAME")
    String tranInitChannelName,

    @JsonProperty("CHECKSUM")
    String checksum,

    @JsonProperty("CHEQUE_DETAILS")
    String chequeDetails,

    @JsonProperty("BENE_NAME")
    String beneName,

    @JsonProperty("CUSTOMER_ID")
    String customerId,

    @JsonProperty("EXTERNAL_TRANSACTION_ID")
    String externalTransactionId,

    @JsonProperty("DEBIT_CUSTOMER_ID")
    String debitCustomerId,

    @JsonProperty("CREDIT_PAYER_NAME")
    String creditPayerName,

    @JsonProperty("CREDIT_MESSAGE")
    String creditMessage,

    @JsonProperty("DEVICE_ID")
    String deviceId,

    @JsonProperty("USER_DATA")
    String userData,

    @JsonProperty("SESSION_ID")
    String sessionId,

    @JsonProperty("CRN_NUMBER")
    String crnNumber,

    @JsonProperty("CHEQUE_DATE")
    String chequeDate,

    @JsonProperty("RPT_CODE")
    String rptCode
) {}