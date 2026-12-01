
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RefundInterestOnAcceleration.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RefundInterestOnAcceleration">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="UseInstalmentPlanSettings"/>
 *     &lt;enumeration value="ProRatedRefund"/>
 *     &lt;enumeration value="FullRefund"/>
 *     &lt;enumeration value="NoRefund"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RefundInterestOnAcceleration")
@XmlEnum
public enum RefundInterestOnAcceleration {

    @XmlEnumValue("UseInstalmentPlanSettings")
    USE_INSTALMENT_PLAN_SETTINGS("UseInstalmentPlanSettings"),
    @XmlEnumValue("ProRatedRefund")
    PRO_RATED_REFUND("ProRatedRefund"),
    @XmlEnumValue("FullRefund")
    FULL_REFUND("FullRefund"),
    @XmlEnumValue("NoRefund")
    NO_REFUND("NoRefund");
    private final String value;

    RefundInterestOnAcceleration(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RefundInterestOnAcceleration fromValue(String v) {
        for (RefundInterestOnAcceleration c: RefundInterestOnAcceleration.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
