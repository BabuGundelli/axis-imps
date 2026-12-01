
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GiftRedemptionMode.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="GiftRedemptionMode">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Regular"/>
 *     &lt;enumeration value="Alternative"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "GiftRedemptionMode")
@XmlEnum
public enum GiftRedemptionMode {

    @XmlEnumValue("Regular")
    REGULAR("Regular"),
    @XmlEnumValue("Alternative")
    ALTERNATIVE("Alternative");
    private final String value;

    GiftRedemptionMode(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static GiftRedemptionMode fromValue(String v) {
        for (GiftRedemptionMode c: GiftRedemptionMode.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
