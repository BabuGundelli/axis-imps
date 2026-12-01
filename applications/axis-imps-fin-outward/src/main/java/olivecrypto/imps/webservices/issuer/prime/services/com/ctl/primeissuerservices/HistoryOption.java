
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for HistoryOption.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="HistoryOption">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CardActivationDate"/>
 *     &lt;enumeration value="AccountStmtDueDate"/>
 *     &lt;enumeration value="AccountCreditLimit"/>
 *     &lt;enumeration value="CardStatus"/>
 *     &lt;enumeration value="AccountStatus"/>
 *     &lt;enumeration value="ExtensionFields"/>
 *     &lt;enumeration value="CardReplace"/>
 *     &lt;enumeration value="CardEmbossingName"/>
 *     &lt;enumeration value="AccountDirectDebit"/>
 *     &lt;enumeration value="ProfileChange"/>
 *     &lt;enumeration value="Address"/>
 *     &lt;enumeration value="Instalment"/>
 *     &lt;enumeration value="Level"/>
 *     &lt;enumeration value="Person"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "HistoryOption")
@XmlEnum
public enum HistoryOption {

    @XmlEnumValue("CardActivationDate")
    CARD_ACTIVATION_DATE("CardActivationDate"),
    @XmlEnumValue("AccountStmtDueDate")
    ACCOUNT_STMT_DUE_DATE("AccountStmtDueDate"),
    @XmlEnumValue("AccountCreditLimit")
    ACCOUNT_CREDIT_LIMIT("AccountCreditLimit"),
    @XmlEnumValue("CardStatus")
    CARD_STATUS("CardStatus"),
    @XmlEnumValue("AccountStatus")
    ACCOUNT_STATUS("AccountStatus"),
    @XmlEnumValue("ExtensionFields")
    EXTENSION_FIELDS("ExtensionFields"),
    @XmlEnumValue("CardReplace")
    CARD_REPLACE("CardReplace"),
    @XmlEnumValue("CardEmbossingName")
    CARD_EMBOSSING_NAME("CardEmbossingName"),
    @XmlEnumValue("AccountDirectDebit")
    ACCOUNT_DIRECT_DEBIT("AccountDirectDebit"),
    @XmlEnumValue("ProfileChange")
    PROFILE_CHANGE("ProfileChange"),
    @XmlEnumValue("Address")
    ADDRESS("Address"),
    @XmlEnumValue("Instalment")
    INSTALMENT("Instalment"),
    @XmlEnumValue("Level")
    LEVEL("Level"),
    @XmlEnumValue("Person")
    PERSON("Person");
    private final String value;

    HistoryOption(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static HistoryOption fromValue(String v) {
        for (HistoryOption c: HistoryOption.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
