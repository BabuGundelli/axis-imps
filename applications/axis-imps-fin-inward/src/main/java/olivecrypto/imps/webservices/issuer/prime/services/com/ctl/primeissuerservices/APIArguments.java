
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for APIArguments complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="APIArguments">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Header" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Header" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "APIArguments", propOrder = {
    "header"
})
@XmlSeeAlso({
    DelinquencyActionsRequest.class,
    GetCountryDetailsRequest.class,
    CustomerAlertsInquiryRequest.class,
    AccountDelinquencyRequest.class,
    AdditionalAgreementsInquiryRequest.class,
    InstalmentPlanMaintenanceRequest.class,
    ExtensionFieldMaintenanceRequest.class,
    MergeCustomersRequest.class,
    AddressRoleMaintenanceRequest.class,
    ProductInquiryRequest.class,
    EntityListRequest.class,
    CardTokenInquiryRequest.class,
    ServiceRequest2 .class,
    CardEmbossingMaintenanceRequest.class,
    PostponeTransactionRequest.class,
    InvoiceInquiryRequest.class,
    GetMatchedTransactionsRequest.class,
    StatementsListRequest.class,
    ServiceMaintenanceRequest.class,
    OTPActivitiesRequest.class,
    ConvertTrxnToInstalmentRequest.class,
    RetrieveMemosRequest.class,
    ExecutionTrackingRequest.class,
    GetEntityHistoryRequest.class,
    RewardAccountInformationRequest.class,
    GetGlobalParametersRequest.class,
    BankAccountInformationRequest.class,
    SendRecordToOnlineRequest.class,
    HierarchyRiskDomainInquiryRequest.class,
    GetCardSecurityDataRequest.class,
    MaintenanceUpdateRequest.class,
    ConvertBalanceToInstalmentRequest.class,
    DebitOrderUpdateRequest.class,
    LoadBridgeXmlRequest.class,
    BalanceBreakdownInquiryRequest.class,
    JoinAccountToRewardsRequest.class,
    EntityStatusMaintenanceRequest.class,
    JoinCardToRewardsRequest.class,
    HierarchyInquiryRequest.class,
    InstalmentInquiryRequest.class,
    PeopleLinksMaintenanceRequest.class,
    InstalmentActionsRequest.class,
    ProductModification.class,
    FeeOverrideInquiryRequest.class,
    ProfileInquiryRequest.class,
    JoinLevelToRewardsRequest.class,
    AcquireTicketRequest.class,
    ReissueCardRequest.class,
    InstalmentAmortizationInquiryRequest.class,
    GetTranslatedPinBlockRequest.class,
    RenewCardRequest.class,
    APIPingRequest.class,
    StatementInquiryRequest.class,
    CISRequest.class,
    InstalmentPlanRequest.class,
    AdditionalAgreementsMaintenanceRequest.class,
    CustomerAlertsMaintenanceRequest.class,
    CorporateEntityInquiryRequest.class,
    FeeOverrideMaintenanceRequest.class,
    PostponedTransactionsInquiryRequest.class,
    GetCardTokenAuthentValueRequest.class,
    GiftRedemptionRequest.class,
    GetProbeDetailsRequest.class,
    ReplaceCardRequest.class,
    FindEntityRequest.class,
    GetStatisticsRequest.class,
    AcquireOTPRequest.class,
    SetTermsInformationRequest.class,
    BankAccountMaintenanceRequest.class,
    CureAccountFromCollectionRequest.class,
    RepaymentPlanInquiryRequest.class,
    GiftRedemptionInquiryRequest.class,
    PostTransactionRequest.class,
    GetPostCodesRequest.class,
    GetDirectDebitInformationRequest.class,
    StartDisputeCaseRequest.class,
    DisputeCaseRequest.class,
    CardTokenMaintenanceRequest.class,
    GetAdditionalEntityInfoRequest.class,
    GetRiskDomainsForEntityRequest.class,
    CreditInformationMaintenanceRequest.class,
    GetServiceHistoryRequest.class,
    MemoMaintenanceRequest.class,
    MoveAccountToCustomerRequest.class,
    RepaymentPlanMaintenanceRequest.class,
    EntityInquiryRequestBase.class
})
public class APIArguments {

    @XmlElement(name = "Header")
    protected Header header;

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

}
