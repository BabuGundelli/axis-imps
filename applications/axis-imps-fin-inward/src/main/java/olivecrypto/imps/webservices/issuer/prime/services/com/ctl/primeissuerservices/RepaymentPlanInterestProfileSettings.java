
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanInterestProfileSettings.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RepaymentPlanInterestProfileSettings">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="KeepExisting"/>
 *     &lt;enumeration value="NoInterest"/>
 *     &lt;enumeration value="Specified"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RepaymentPlanInterestProfileSettings")
@XmlEnum
public enum RepaymentPlanInterestProfileSettings {

    @XmlEnumValue("KeepExisting")
    KEEP_EXISTING("KeepExisting"),
    @XmlEnumValue("NoInterest")
    NO_INTEREST("NoInterest"),
    @XmlEnumValue("Specified")
    SPECIFIED("Specified");
    private final String value;

    RepaymentPlanInterestProfileSettings(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RepaymentPlanInterestProfileSettings fromValue(String v) {
        for (RepaymentPlanInterestProfileSettings c: RepaymentPlanInterestProfileSettings.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
