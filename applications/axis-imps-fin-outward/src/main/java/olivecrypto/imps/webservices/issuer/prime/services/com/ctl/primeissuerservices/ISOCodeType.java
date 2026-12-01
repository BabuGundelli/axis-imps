
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ISOCodeType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ISOCodeType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Default"/>
 *     &lt;enumeration value="NumCode"/>
 *     &lt;enumeration value="AlphaCode"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ISOCodeType")
@XmlEnum
public enum ISOCodeType {

    @XmlEnumValue("Default")
    DEFAULT("Default"),
    @XmlEnumValue("NumCode")
    NUM_CODE("NumCode"),
    @XmlEnumValue("AlphaCode")
    ALPHA_CODE("AlphaCode");
    private final String value;

    ISOCodeType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ISOCodeType fromValue(String v) {
        for (ISOCodeType c: ISOCodeType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
