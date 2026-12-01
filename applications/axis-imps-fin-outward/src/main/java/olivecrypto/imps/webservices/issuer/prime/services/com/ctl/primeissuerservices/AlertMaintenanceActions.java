
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AlertMaintenanceActions.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="AlertMaintenanceActions">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="ChangeAlertProfile"/>
 *     &lt;enumeration value="MaintainAlertParameters"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "AlertMaintenanceActions")
@XmlEnum
public enum AlertMaintenanceActions {

    @XmlEnumValue("ChangeAlertProfile")
    CHANGE_ALERT_PROFILE("ChangeAlertProfile"),
    @XmlEnumValue("MaintainAlertParameters")
    MAINTAIN_ALERT_PARAMETERS("MaintainAlertParameters");
    private final String value;

    AlertMaintenanceActions(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static AlertMaintenanceActions fromValue(String v) {
        for (AlertMaintenanceActions c: AlertMaintenanceActions.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
