
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AddressOption.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="AddressOption">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="None"/>
 *     &lt;enumeration value="MainEntities"/>
 *     &lt;enumeration value="PeopleOnly"/>
 *     &lt;enumeration value="All"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "AddressOption")
@XmlEnum
public enum AddressOption {

    @XmlEnumValue("None")
    NONE("None"),
    @XmlEnumValue("MainEntities")
    MAIN_ENTITIES("MainEntities"),
    @XmlEnumValue("PeopleOnly")
    PEOPLE_ONLY("PeopleOnly"),
    @XmlEnumValue("All")
    ALL("All");
    private final String value;

    AddressOption(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static AddressOption fromValue(String v) {
        for (AddressOption c: AddressOption.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
