
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="EntityReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="LevelID"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "EntityReference")
@XmlEnum
public enum EntityReference {

    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("LevelID")
    LEVEL_ID("LevelID");
    private final String value;

    EntityReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static EntityReference fromValue(String v) {
        for (EntityReference c: EntityReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
