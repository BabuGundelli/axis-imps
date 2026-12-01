
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanCombination.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RepaymentPlanCombination">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Add"/>
 *     &lt;enumeration value="Greater"/>
 *     &lt;enumeration value="Smaller"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RepaymentPlanCombination")
@XmlEnum
public enum RepaymentPlanCombination {

    @XmlEnumValue("Add")
    ADD("Add"),
    @XmlEnumValue("Greater")
    GREATER("Greater"),
    @XmlEnumValue("Smaller")
    SMALLER("Smaller");
    private final String value;

    RepaymentPlanCombination(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RepaymentPlanCombination fromValue(String v) {
        for (RepaymentPlanCombination c: RepaymentPlanCombination.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
