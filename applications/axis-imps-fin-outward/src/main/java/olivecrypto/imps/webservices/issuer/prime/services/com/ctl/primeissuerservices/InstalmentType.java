
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InstalmentType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Issuer"/>
 *     &lt;enumeration value="Acquirer"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InstalmentType")
@XmlEnum
public enum InstalmentType {

    @XmlEnumValue("Issuer")
    ISSUER("Issuer"),
    @XmlEnumValue("Acquirer")
    ACQUIRER("Acquirer");
    private final String value;

    InstalmentType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InstalmentType fromValue(String v) {
        for (InstalmentType c: InstalmentType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
