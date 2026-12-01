
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CustomerAlertReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CustomerAlertReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="AlertProfile"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="RiskDomain"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CustomerAlertReference")
@XmlEnum
public enum CustomerAlertReference {

    @XmlEnumValue("AlertProfile")
    ALERT_PROFILE("AlertProfile"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("RiskDomain")
    RISK_DOMAIN("RiskDomain"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    public static CustomerAlertReference fromValue(String v) {
        for (CustomerAlertReference c: CustomerAlertReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    CustomerAlertReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
