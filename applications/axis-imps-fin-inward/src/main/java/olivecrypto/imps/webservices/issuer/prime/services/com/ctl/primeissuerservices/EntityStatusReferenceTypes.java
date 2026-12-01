
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityStatusReferenceTypes.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="EntityStatusReferenceTypes">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CardNumber"/>
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="CustomerNumber"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="AccountSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "EntityStatusReferenceTypes")
@XmlEnum
public enum EntityStatusReferenceTypes {

    @XmlEnumValue("CardNumber")
    CARD_NUMBER("CardNumber"),
    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("CustomerNumber")
    CUSTOMER_NUMBER("CustomerNumber"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno");
    private final String value;

    EntityStatusReferenceTypes(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static EntityStatusReferenceTypes fromValue(String v) {
        for (EntityStatusReferenceTypes c: EntityStatusReferenceTypes.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
