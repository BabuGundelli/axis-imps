
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ApplicationIdentifier.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ApplicationIdentifier">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Acquirer"/>
 *     &lt;enumeration value="Issuer"/>
 *     &lt;enumeration value="License"/>
 *     &lt;enumeration value="Online"/>
 *     &lt;enumeration value="PaymentSchemes"/>
 *     &lt;enumeration value="System"/>
 *     &lt;enumeration value="UIApplications"/>
 *     &lt;enumeration value="WebCustomerServices"/>
 *     &lt;enumeration value="WebManualTransactions"/>
 *     &lt;enumeration value="WebMerchantCustomerServices"/>
 *     &lt;enumeration value="OnlineAcquirer"/>
 *     &lt;enumeration value="ReportManager"/>
 *     &lt;enumeration value="WebApplicationManager"/>
 *     &lt;enumeration value="WebCollector"/>
 *     &lt;enumeration value="WebHierarchies"/>
 *     &lt;enumeration value="WebManualAuthorizations"/>
 *     &lt;enumeration value="WebMerchants"/>
 *     &lt;enumeration value="WebNewMerchants"/>
 *     &lt;enumeration value="WebScorer"/>
 *     &lt;enumeration value="WebTerminals"/>
 *     &lt;enumeration value="WebTransactionManagement"/>
 *     &lt;enumeration value="WebACS"/>
 *     &lt;enumeration value="WebOnlineCS"/>
 *     &lt;enumeration value="WebRootMenu"/>
 *     &lt;enumeration value="WebApplicationConsole"/>
 *     &lt;enumeration value="WebAcquirerTransactionManagement"/>
 *     &lt;enumeration value="WebPerfMon"/>
 *     &lt;enumeration value="Workflows"/>
 *     &lt;enumeration value="BackOffice"/>
 *     &lt;enumeration value="WebCaseMgmt"/>
 *     &lt;enumeration value="WebAcquirerOnlineCustomerServices"/>
 *     &lt;enumeration value="RuleBasedSystem"/>
 *     &lt;enumeration value="FraudGuard"/>
 *     &lt;enumeration value="WebAPI"/>
 *     &lt;enumeration value="DisputeManager"/>
 *     &lt;enumeration value="WebDisputeManagerAcquirer"/>
 *     &lt;enumeration value="WebDisputeManagerIssuer"/>
 *     &lt;enumeration value="WebCashPlanning"/>
 *     &lt;enumeration value="WebConfigurationManager"/>
 *     &lt;enumeration value="SystemMonitoring"/>
 *     &lt;enumeration value="WebSecurity"/>
 *     &lt;enumeration value="WebMerchantPortal"/>
 *     &lt;enumeration value="WebPaymentGateway"/>
 *     &lt;enumeration value="WebACSCustomerServices"/>
 *     &lt;enumeration value="IntegrationLayer"/>
 *     &lt;enumeration value="DirectoryServerSimulator"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ApplicationIdentifier")
@XmlEnum
public enum ApplicationIdentifier {

    @XmlEnumValue("Acquirer")
    ACQUIRER("Acquirer"),
    @XmlEnumValue("Issuer")
    ISSUER("Issuer"),
    @XmlEnumValue("License")
    LICENSE("License"),
    @XmlEnumValue("Online")
    ONLINE("Online"),
    @XmlEnumValue("PaymentSchemes")
    PAYMENT_SCHEMES("PaymentSchemes"),
    @XmlEnumValue("System")
    SYSTEM("System"),
    @XmlEnumValue("UIApplications")
    UI_APPLICATIONS("UIApplications"),
    @XmlEnumValue("WebCustomerServices")
    WEB_CUSTOMER_SERVICES("WebCustomerServices"),
    @XmlEnumValue("WebManualTransactions")
    WEB_MANUAL_TRANSACTIONS("WebManualTransactions"),
    @XmlEnumValue("WebMerchantCustomerServices")
    WEB_MERCHANT_CUSTOMER_SERVICES("WebMerchantCustomerServices"),
    @XmlEnumValue("OnlineAcquirer")
    ONLINE_ACQUIRER("OnlineAcquirer"),
    @XmlEnumValue("ReportManager")
    REPORT_MANAGER("ReportManager"),
    @XmlEnumValue("WebApplicationManager")
    WEB_APPLICATION_MANAGER("WebApplicationManager"),
    @XmlEnumValue("WebCollector")
    WEB_COLLECTOR("WebCollector"),
    @XmlEnumValue("WebHierarchies")
    WEB_HIERARCHIES("WebHierarchies"),
    @XmlEnumValue("WebManualAuthorizations")
    WEB_MANUAL_AUTHORIZATIONS("WebManualAuthorizations"),
    @XmlEnumValue("WebMerchants")
    WEB_MERCHANTS("WebMerchants"),
    @XmlEnumValue("WebNewMerchants")
    WEB_NEW_MERCHANTS("WebNewMerchants"),
    @XmlEnumValue("WebScorer")
    WEB_SCORER("WebScorer"),
    @XmlEnumValue("WebTerminals")
    WEB_TERMINALS("WebTerminals"),
    @XmlEnumValue("WebTransactionManagement")
    WEB_TRANSACTION_MANAGEMENT("WebTransactionManagement"),
    @XmlEnumValue("WebACS")
    WEB_ACS("WebACS"),
    @XmlEnumValue("WebOnlineCS")
    WEB_ONLINE_CS("WebOnlineCS"),
    @XmlEnumValue("WebRootMenu")
    WEB_ROOT_MENU("WebRootMenu"),
    @XmlEnumValue("WebApplicationConsole")
    WEB_APPLICATION_CONSOLE("WebApplicationConsole"),
    @XmlEnumValue("WebAcquirerTransactionManagement")
    WEB_ACQUIRER_TRANSACTION_MANAGEMENT("WebAcquirerTransactionManagement"),
    @XmlEnumValue("WebPerfMon")
    WEB_PERF_MON("WebPerfMon"),
    @XmlEnumValue("Workflows")
    WORKFLOWS("Workflows"),
    @XmlEnumValue("BackOffice")
    BACK_OFFICE("BackOffice"),
    @XmlEnumValue("WebCaseMgmt")
    WEB_CASE_MGMT("WebCaseMgmt"),
    @XmlEnumValue("WebAcquirerOnlineCustomerServices")
    WEB_ACQUIRER_ONLINE_CUSTOMER_SERVICES("WebAcquirerOnlineCustomerServices"),
    @XmlEnumValue("RuleBasedSystem")
    RULE_BASED_SYSTEM("RuleBasedSystem"),
    @XmlEnumValue("FraudGuard")
    FRAUD_GUARD("FraudGuard"),
    @XmlEnumValue("WebAPI")
    WEB_API("WebAPI"),
    @XmlEnumValue("DisputeManager")
    DISPUTE_MANAGER("DisputeManager"),
    @XmlEnumValue("WebDisputeManagerAcquirer")
    WEB_DISPUTE_MANAGER_ACQUIRER("WebDisputeManagerAcquirer"),
    @XmlEnumValue("WebDisputeManagerIssuer")
    WEB_DISPUTE_MANAGER_ISSUER("WebDisputeManagerIssuer"),
    @XmlEnumValue("WebCashPlanning")
    WEB_CASH_PLANNING("WebCashPlanning"),
    @XmlEnumValue("WebConfigurationManager")
    WEB_CONFIGURATION_MANAGER("WebConfigurationManager"),
    @XmlEnumValue("SystemMonitoring")
    SYSTEM_MONITORING("SystemMonitoring"),
    @XmlEnumValue("WebSecurity")
    WEB_SECURITY("WebSecurity"),
    @XmlEnumValue("WebMerchantPortal")
    WEB_MERCHANT_PORTAL("WebMerchantPortal"),
    @XmlEnumValue("WebPaymentGateway")
    WEB_PAYMENT_GATEWAY("WebPaymentGateway"),
    @XmlEnumValue("WebACSCustomerServices")
    WEB_ACS_CUSTOMER_SERVICES("WebACSCustomerServices"),
    @XmlEnumValue("IntegrationLayer")
    INTEGRATION_LAYER("IntegrationLayer"),
    @XmlEnumValue("DirectoryServerSimulator")
    DIRECTORY_SERVER_SIMULATOR("DirectoryServerSimulator");
    private final String value;

    ApplicationIdentifier(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ApplicationIdentifier fromValue(String v) {
        for (ApplicationIdentifier c: ApplicationIdentifier.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
