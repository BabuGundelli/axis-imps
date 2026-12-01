
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityTypeHistory.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="EntityTypeHistory">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="AddressSerno"/>
 *     &lt;enumeration value="PersonSerno"/>
 *     &lt;enumeration value="Instalment"/>
 *     &lt;enumeration value="LevelID"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "EntityTypeHistory")
@XmlEnum
public enum EntityTypeHistory {

    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("AddressSerno")
    ADDRESS_SERNO("AddressSerno"),
    @XmlEnumValue("PersonSerno")
    PERSON_SERNO("PersonSerno"),
    @XmlEnumValue("Instalment")
    INSTALMENT("Instalment"),
    @XmlEnumValue("LevelID")
    LEVEL_ID("LevelID");
    private final String value;

    EntityTypeHistory(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static EntityTypeHistory fromValue(String v) {
        for (EntityTypeHistory c: EntityTypeHistory.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
