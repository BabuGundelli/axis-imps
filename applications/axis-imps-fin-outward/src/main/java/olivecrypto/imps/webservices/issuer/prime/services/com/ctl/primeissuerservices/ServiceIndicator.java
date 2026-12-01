
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceIndicator.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ServiceIndicator">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CustomerServices"/>
 *     &lt;enumeration value="AccountServices"/>
 *     &lt;enumeration value="CardServices"/>
 *     &lt;enumeration value="PersonServices"/>
 *     &lt;enumeration value="StatementServices"/>
 *     &lt;enumeration value="LevelServices"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ServiceIndicator")
@XmlEnum
public enum ServiceIndicator {

    @XmlEnumValue("CustomerServices")
    CUSTOMER_SERVICES("CustomerServices"),
    @XmlEnumValue("AccountServices")
    ACCOUNT_SERVICES("AccountServices"),
    @XmlEnumValue("CardServices")
    CARD_SERVICES("CardServices"),
    @XmlEnumValue("PersonServices")
    PERSON_SERVICES("PersonServices"),
    @XmlEnumValue("StatementServices")
    STATEMENT_SERVICES("StatementServices"),
    @XmlEnumValue("LevelServices")
    LEVEL_SERVICES("LevelServices");
    private final String value;

    ServiceIndicator(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ServiceIndicator fromValue(String v) {
        for (ServiceIndicator c: ServiceIndicator.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
