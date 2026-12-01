
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentPlanTransactionType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InstalmentPlanTransactionType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="TelephoneOrder"/>
 *     &lt;enumeration value="MailOrder"/>
 *     &lt;enumeration value="eCommerce"/>
 *     &lt;enumeration value="ATMCash"/>
 *     &lt;enumeration value="QuasiCash"/>
 *     &lt;enumeration value="Cash"/>
 *     &lt;enumeration value="AutomatedDispenseMachine"/>
 *     &lt;enumeration value="Purchase"/>
 *     &lt;enumeration value="PurchaseWithCashBack"/>
 *     &lt;enumeration value="Deposit"/>
 *     &lt;enumeration value="UtilityPayment"/>
 *     &lt;enumeration value="AccountBalance"/>
 *     &lt;enumeration value="ServiceFee"/>
 *     &lt;enumeration value="Transaction"/>
 *     &lt;enumeration value="StatementAuto"/>
 *     &lt;enumeration value="StatementManual"/>
 *     &lt;enumeration value="AccountBalanceForCollection"/>
 *     &lt;enumeration value="InstalmentCredit"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InstalmentPlanTransactionType")
@XmlEnum
public enum InstalmentPlanTransactionType {

    @XmlEnumValue("TelephoneOrder")
    TELEPHONE_ORDER("TelephoneOrder"),
    @XmlEnumValue("MailOrder")
    MAIL_ORDER("MailOrder"),
    @XmlEnumValue("eCommerce")
    E_COMMERCE("eCommerce"),
    @XmlEnumValue("ATMCash")
    ATM_CASH("ATMCash"),
    @XmlEnumValue("QuasiCash")
    QUASI_CASH("QuasiCash"),
    @XmlEnumValue("Cash")
    CASH("Cash"),
    @XmlEnumValue("AutomatedDispenseMachine")
    AUTOMATED_DISPENSE_MACHINE("AutomatedDispenseMachine"),
    @XmlEnumValue("Purchase")
    PURCHASE("Purchase"),
    @XmlEnumValue("PurchaseWithCashBack")
    PURCHASE_WITH_CASH_BACK("PurchaseWithCashBack"),
    @XmlEnumValue("Deposit")
    DEPOSIT("Deposit"),
    @XmlEnumValue("UtilityPayment")
    UTILITY_PAYMENT("UtilityPayment"),
    @XmlEnumValue("AccountBalance")
    ACCOUNT_BALANCE("AccountBalance"),
    @XmlEnumValue("ServiceFee")
    SERVICE_FEE("ServiceFee"),
    @XmlEnumValue("Transaction")
    TRANSACTION("Transaction"),
    @XmlEnumValue("StatementAuto")
    STATEMENT_AUTO("StatementAuto"),
    @XmlEnumValue("StatementManual")
    STATEMENT_MANUAL("StatementManual"),
    @XmlEnumValue("AccountBalanceForCollection")
    ACCOUNT_BALANCE_FOR_COLLECTION("AccountBalanceForCollection"),
    @XmlEnumValue("InstalmentCredit")
    INSTALMENT_CREDIT("InstalmentCredit");
    private final String value;

    InstalmentPlanTransactionType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InstalmentPlanTransactionType fromValue(String v) {
        for (InstalmentPlanTransactionType c: InstalmentPlanTransactionType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
