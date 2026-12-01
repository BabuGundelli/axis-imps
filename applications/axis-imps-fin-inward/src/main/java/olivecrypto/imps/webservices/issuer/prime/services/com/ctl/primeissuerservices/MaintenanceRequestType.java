
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MaintenanceRequestType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="MaintenanceRequestType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CardName"/>
 *     &lt;enumeration value="CardLanguage"/>
 *     &lt;enumeration value="CardStatus"/>
 *     &lt;enumeration value="AccountStatus"/>
 *     &lt;enumeration value="PaymentFreeMonth"/>
 *     &lt;enumeration value="LockEmbossing"/>
 *     &lt;enumeration value="CustomerStatus"/>
 *     &lt;enumeration value="SetPrimary"/>
 *     &lt;enumeration value="UpdateStatementDestination"/>
 *     &lt;enumeration value="ChangeAccountNumber"/>
 *     &lt;enumeration value="ChangeDefaultAuthAccount"/>
 *     &lt;enumeration value="ExcludeFromProbe"/>
 *     &lt;enumeration value="LevelStatus"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "MaintenanceRequestType")
@XmlEnum
public enum MaintenanceRequestType {

    @XmlEnumValue("CardName")
    CARD_NAME("CardName"),
    @XmlEnumValue("CardLanguage")
    CARD_LANGUAGE("CardLanguage"),
    @XmlEnumValue("CardStatus")
    CARD_STATUS("CardStatus"),
    @XmlEnumValue("AccountStatus")
    ACCOUNT_STATUS("AccountStatus"),
    @XmlEnumValue("PaymentFreeMonth")
    PAYMENT_FREE_MONTH("PaymentFreeMonth"),
    @XmlEnumValue("LockEmbossing")
    LOCK_EMBOSSING("LockEmbossing"),
    @XmlEnumValue("CustomerStatus")
    CUSTOMER_STATUS("CustomerStatus"),
    @XmlEnumValue("SetPrimary")
    SET_PRIMARY("SetPrimary"),
    @XmlEnumValue("UpdateStatementDestination")
    UPDATE_STATEMENT_DESTINATION("UpdateStatementDestination"),
    @XmlEnumValue("ChangeAccountNumber")
    CHANGE_ACCOUNT_NUMBER("ChangeAccountNumber"),
    @XmlEnumValue("ChangeDefaultAuthAccount")
    CHANGE_DEFAULT_AUTH_ACCOUNT("ChangeDefaultAuthAccount"),
    @XmlEnumValue("ExcludeFromProbe")
    EXCLUDE_FROM_PROBE("ExcludeFromProbe"),
    @XmlEnumValue("LevelStatus")
    LEVEL_STATUS("LevelStatus");
    private final String value;

    MaintenanceRequestType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static MaintenanceRequestType fromValue(String v) {
        for (MaintenanceRequestType c: MaintenanceRequestType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
