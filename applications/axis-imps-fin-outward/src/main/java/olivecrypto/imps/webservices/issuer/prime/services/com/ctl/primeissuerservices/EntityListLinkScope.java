
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityListLinkScope.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="EntityListLinkScope">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Entity"/>
 *     &lt;enumeration value="Corporate"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "EntityListLinkScope")
@XmlEnum
public enum EntityListLinkScope {

    @XmlEnumValue("Entity")
    ENTITY("Entity"),
    @XmlEnumValue("Corporate")
    CORPORATE("Corporate");
    public static EntityListLinkScope fromValue(String v) {
        for (EntityListLinkScope c: EntityListLinkScope.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    EntityListLinkScope(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
