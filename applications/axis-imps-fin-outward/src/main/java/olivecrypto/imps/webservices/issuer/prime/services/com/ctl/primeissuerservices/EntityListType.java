
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityListType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="EntityListType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Level"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="AccountLinkedCard"/>
 *     &lt;enumeration value="Card"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "EntityListType")
@XmlEnum
public enum EntityListType {

    @XmlEnumValue("Level")
    LEVEL("Level"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("AccountLinkedCard")
    ACCOUNT_LINKED_CARD("AccountLinkedCard"),
    @XmlEnumValue("Card")
    CARD("Card");
    public static EntityListType fromValue(String v) {
        for (EntityListType c: EntityListType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    EntityListType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
