
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="EntityType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Customer"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="CardBasic"/>
 *     &lt;enumeration value="AccountOnly"/>
 *     &lt;enumeration value="CustomerAndAccount"/>
 *     &lt;enumeration value="AccountsLinkedToCard"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "EntityType")
@XmlEnum
public enum EntityType {

    @XmlEnumValue("Customer")
    CUSTOMER("Customer"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("CardBasic")
    CARD_BASIC("CardBasic"),
    @XmlEnumValue("AccountOnly")
    ACCOUNT_ONLY("AccountOnly"),
    @XmlEnumValue("CustomerAndAccount")
    CUSTOMER_AND_ACCOUNT("CustomerAndAccount"),
    @XmlEnumValue("AccountsLinkedToCard")
    ACCOUNTS_LINKED_TO_CARD("AccountsLinkedToCard");
    private final String value;

    EntityType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static EntityType fromValue(String v) {
        for (EntityType c: EntityType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
