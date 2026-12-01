
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DetailLevel.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="DetailLevel">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Basic"/>
 *     &lt;enumeration value="FullEntityData"/>
 *     &lt;enumeration value="PeopleAddress"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "DetailLevel")
@XmlEnum
public enum DetailLevel {

    @XmlEnumValue("Basic")
    BASIC("Basic"),
    @XmlEnumValue("FullEntityData")
    FULL_ENTITY_DATA("FullEntityData"),
    @XmlEnumValue("PeopleAddress")
    PEOPLE_ADDRESS("PeopleAddress");
    private final String value;

    DetailLevel(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static DetailLevel fromValue(String v) {
        for (DetailLevel c: DetailLevel.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
