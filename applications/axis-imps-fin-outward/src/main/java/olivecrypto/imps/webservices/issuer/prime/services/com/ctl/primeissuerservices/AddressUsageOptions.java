
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AddressUsageOptions.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="AddressUsageOptions">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="NotUsed"/>
 *     &lt;enumeration value="Used"/>
 *     &lt;enumeration value="InheritedUse"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "AddressUsageOptions")
@XmlEnum
public enum AddressUsageOptions {

    @XmlEnumValue("NotUsed")
    NOT_USED("NotUsed"),
    @XmlEnumValue("Used")
    USED("Used"),
    @XmlEnumValue("InheritedUse")
    INHERITED_USE("InheritedUse");
    private final String value;

    AddressUsageOptions(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static AddressUsageOptions fromValue(String v) {
        for (AddressUsageOptions c: AddressUsageOptions.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
