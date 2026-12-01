
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MinimumPayCombination.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="MinimumPayCombination">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Smaller"/>
 *     &lt;enumeration value="Add"/>
 *     &lt;enumeration value="Greater"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "MinimumPayCombination")
@XmlEnum
public enum MinimumPayCombination {

    @XmlEnumValue("Smaller")
    SMALLER("Smaller"),
    @XmlEnumValue("Add")
    ADD("Add"),
    @XmlEnumValue("Greater")
    GREATER("Greater");
    private final String value;

    MinimumPayCombination(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static MinimumPayCombination fromValue(String v) {
        for (MinimumPayCombination c: MinimumPayCombination.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
