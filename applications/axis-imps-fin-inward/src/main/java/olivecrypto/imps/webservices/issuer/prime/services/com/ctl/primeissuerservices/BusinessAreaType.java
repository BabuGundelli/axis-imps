
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BusinessAreaType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="BusinessAreaType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Issuer"/>
 *     &lt;enumeration value="Acquirer"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "BusinessAreaType")
@XmlEnum
public enum BusinessAreaType {

    @XmlEnumValue("Issuer")
    ISSUER("Issuer"),
    @XmlEnumValue("Acquirer")
    ACQUIRER("Acquirer");
    private final String value;

    BusinessAreaType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static BusinessAreaType fromValue(String v) {
        for (BusinessAreaType c: BusinessAreaType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
