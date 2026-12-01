
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceTypeHistory.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ServiceTypeHistory">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="Statement"/>
 *     &lt;enumeration value="Person"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="LevelID"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ServiceTypeHistory")
@XmlEnum
public enum ServiceTypeHistory {

    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("Statement")
    STATEMENT("Statement"),
    @XmlEnumValue("Person")
    PERSON("Person"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("LevelID")
    LEVEL_ID("LevelID");
    private final String value;

    ServiceTypeHistory(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ServiceTypeHistory fromValue(String v) {
        for (ServiceTypeHistory c: ServiceTypeHistory.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
