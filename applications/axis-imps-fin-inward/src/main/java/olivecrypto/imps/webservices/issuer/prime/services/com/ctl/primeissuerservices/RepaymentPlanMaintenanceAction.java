
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanMaintenanceAction.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RepaymentPlanMaintenanceAction">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Create"/>
 *     &lt;enumeration value="ManuallyClose"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RepaymentPlanMaintenanceAction")
@XmlEnum
public enum RepaymentPlanMaintenanceAction {

    @XmlEnumValue("Create")
    CREATE("Create"),
    @XmlEnumValue("ManuallyClose")
    MANUALLY_CLOSE("ManuallyClose");
    private final String value;

    RepaymentPlanMaintenanceAction(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RepaymentPlanMaintenanceAction fromValue(String v) {
        for (RepaymentPlanMaintenanceAction c: RepaymentPlanMaintenanceAction.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
