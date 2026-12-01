
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AddressActionEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="AddressActionEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Link"/>
 *     &lt;enumeration value="Unlink"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "AddressActionEnum")
@XmlEnum
public enum AddressActionEnum {

    @XmlEnumValue("Link")
    LINK("Link"),
    @XmlEnumValue("Unlink")
    UNLINK("Unlink");
    private final String value;

    AddressActionEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static AddressActionEnum fromValue(String v) {
        for (AddressActionEnum c: AddressActionEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
