
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentActionType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InstalmentActionType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Simulate"/>
 *     &lt;enumeration value="Activate"/>
 *     &lt;enumeration value="ReverseInstalment"/>
 *     &lt;enumeration value="AccelerateInstalment"/>
 *     &lt;enumeration value="SimulateAcceleration"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InstalmentActionType")
@XmlEnum
public enum InstalmentActionType {

    @XmlEnumValue("Simulate")
    SIMULATE("Simulate"),
    @XmlEnumValue("Activate")
    ACTIVATE("Activate"),
    @XmlEnumValue("ReverseInstalment")
    REVERSE_INSTALMENT("ReverseInstalment"),
    @XmlEnumValue("AccelerateInstalment")
    ACCELERATE_INSTALMENT("AccelerateInstalment"),
    @XmlEnumValue("SimulateAcceleration")
    SIMULATE_ACCELERATION("SimulateAcceleration");
    private final String value;

    InstalmentActionType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InstalmentActionType fromValue(String v) {
        for (InstalmentActionType c: InstalmentActionType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
