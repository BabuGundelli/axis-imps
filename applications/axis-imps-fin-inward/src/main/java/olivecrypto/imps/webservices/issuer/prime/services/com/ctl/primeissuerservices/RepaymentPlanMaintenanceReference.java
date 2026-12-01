
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanMaintenanceReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RepaymentPlanMaintenanceReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="RepaymentPlan"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RepaymentPlanMaintenanceReference")
@XmlEnum
public enum RepaymentPlanMaintenanceReference {

    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("RepaymentPlan")
    REPAYMENT_PLAN("RepaymentPlan");
    private final String value;

    RepaymentPlanMaintenanceReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RepaymentPlanMaintenanceReference fromValue(String v) {
        for (RepaymentPlanMaintenanceReference c: RepaymentPlanMaintenanceReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
