
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeOverrideMaintenanceActionType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="FeeOverrideMaintenanceActionType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Save"/>
 *     &lt;enumeration value="Delete"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "FeeOverrideMaintenanceActionType")
@XmlEnum
public enum FeeOverrideMaintenanceActionType {

    @XmlEnumValue("Save")
    SAVE("Save"),
    @XmlEnumValue("Delete")
    DELETE("Delete");
    private final String value;

    FeeOverrideMaintenanceActionType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static FeeOverrideMaintenanceActionType fromValue(String v) {
        for (FeeOverrideMaintenanceActionType c: FeeOverrideMaintenanceActionType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
