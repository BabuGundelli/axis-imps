
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for APIResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="APIResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Header" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Header" minOccurs="0"/>
 *         &lt;element name="Result" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Result" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "APIResponse", propOrder = {
    "header",
    "result"
})
@XmlSeeAlso({
    EntityStatusMaintenanceResponse2 .class,
    ServiceMaintenanceResponse2 .class,
    ProfileInquiryResponse2 .class,
    InstalmentActionsResponse2 .class,
    GetMatchedTransactionsResponse2 .class,
    PeopleLinksMaintenanceResponse2 .class,
    FeeOverrideInquiryResponse2 .class,
    RepaymentPlanMaintenanceResponse2 .class,
    AcquireTicketResponse2 .class,
    CustomerAlertsInquiryResponse2 .class,
    InstalmentAmortizationInquiryResponse2 .class,
    GetStatisticsResponse2 .class,
    MemoMaintenanceResponse2 .class,
    ConvertTrxnToInstalmentResponse2 .class,
    BankAccountInformationResponse2 .class,
    PostponeTransactionResponse2 .class,
    PostponedTransactionsInquiryResponse2 .class,
    MoveAccountToCustomerResponse2 .class,
    InstalmentInquiryResponse2 .class,
    AdditionalAgreementsMaintenanceResponse2 .class,
    RetrieveMemosResponse2 .class,
    ProductInquiryResponse2 .class,
    DelinquencyActionsResponse.class,
    GetCountryDetailsResponse2 .class,
    BalanceBreakdownInquiryResponse2 .class,
    CureAccountFromCollectionResponse2 .class,
    CardTokenInquiryResponse2 .class,
    JoinCardToRewardsResponse2 .class,
    EntityListResponse2 .class,
    RepaymentPlanInquiryResponse2 .class,
    CISResponse.class,
    GiftRedemptionResponse2 .class,
    GetTranslatedPinBlockResponse2 .class,
    ExecutionTrackingResponse2 .class,
    OTPActivitiesResponse2 .class,
    EntityInquiryResponse.class,
    ServiceRequestResponse2 .class,
    JoinAccountToRewardsResponse2 .class,
    SendRecordToOnlineResponse2 .class,
    LoadBridgeXmlResponse2 .class,
    CorporateEntityInquiryResponse2 .class,
    AddressRoleMaintenanceResponse2 .class,
    StatementsListResponse2 .class,
    GetProbeDetailsResponse2 .class,
    CardTokenMaintenanceResponse2 .class,
    PostTransactionResponse2 .class,
    HierarchyRiskDomainInquiryResponse2 .class,
    GiftRedemptionInquiryResponse2 .class,
    SetTermsInformationResponse2 .class,
    FeeOverrideMaintenanceResponse2 .class,
    CustomerAlertsMaintenanceResponse2 .class,
    GetRiskDomainsForEntityResponse2 .class,
    StatementInquiryResponse2 .class,
    ReplaceCardResponse2 .class,
    MaintenanceUpdateResponse2 .class,
    ExtensionFieldMaintenanceResponse2 .class,
    AcquireOTPResponse2 .class,
    JoinLevelToRewardsResponse2 .class,
    GetCardSecurityDataResponse2 .class,
    StartDisputeCaseResponse2 .class,
    GetDirectDebitInformationResponse2 .class,
    RenewCardResponse2 .class,
    APIPingResponse2 .class,
    GetGlobalParametersResponse2 .class,
    GetPostCodesResponse2 .class,
    BankAccountMaintenanceResponse2 .class,
    GetCardTokenAuthentValueResponse.class,
    CreditInformationMaintenanceResponse2 .class,
    ConvertBalanceToInstalmentResponse2 .class,
    DisputeCaseResponse.class,
    InstalmentPlanResponse.class,
    InstalmentPlanMaintenanceResponse2 .class,
    AccountDelinquencyResponse.class,
    HierarchyInquiryResponse2 .class,
    GetEntityHistoryResponse2 .class,
    MergeCustomersResponse2 .class,
    InvoiceInquiryResponse2 .class,
    GetAdditionalEntityInfoResponse2 .class,
    RewardAccountInformationResponse.class,
    AdditionalAgreementsInquiryResponse2 .class,
    ProductModificationResponse.class,
    CardEmbossingMaintenanceResponse2 .class,
    DebitOrderUpdateResponse2 .class,
    ReissueCardResponse2 .class,
    GetServiceHistoryResponse2 .class,
    FindEntityResponse2 .class
})
public class APIResponse {

    @XmlElement(name = "Header")
    protected Header header;
    @XmlElement(name = "Result")
    protected Result result;

    /**
     * Gets the value of the header property.
     * 
     * @return
     *     possible object is
     *     {@link Header }
     *     
     */
    public Header getHeader() {
        return header;
    }

    /**
     * Sets the value of the header property.
     * 
     * @param value
     *     allowed object is
     *     {@link Header }
     *     
     */
    public void setHeader(Header value) {
        this.header = value;
    }

    /**
     * Gets the value of the result property.
     * 
     * @return
     *     possible object is
     *     {@link Result }
     *     
     */
    public Result getResult() {
        return result;
    }

    /**
     * Sets the value of the result property.
     * 
     * @param value
     *     allowed object is
     *     {@link Result }
     *     
     */
    public void setResult(Result value) {
        this.result = value;
    }

}
