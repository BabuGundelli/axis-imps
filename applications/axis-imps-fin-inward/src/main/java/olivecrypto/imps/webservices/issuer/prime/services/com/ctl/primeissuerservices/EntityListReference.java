
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityListReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="EntityListReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Level"/>
 *     &lt;enumeration value="Customer"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="AccountSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "EntityListReference")
@XmlEnum
public enum EntityListReference {

    @XmlEnumValue("Level")
    LEVEL("Level"),
    @XmlEnumValue("Customer")
    CUSTOMER("Customer"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno");
    private final String value;

    EntityListReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static EntityListReference fromValue(String v) {
        for (EntityListReference c: EntityListReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
