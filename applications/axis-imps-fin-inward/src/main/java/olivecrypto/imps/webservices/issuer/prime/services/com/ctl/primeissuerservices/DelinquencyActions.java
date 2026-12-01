
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DelinquencyActions.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="DelinquencyActions">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="WaiveMinAmountByCycle"/>
 *     &lt;enumeration value="ManualMinAmountUpdate"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "DelinquencyActions")
@XmlEnum
public enum DelinquencyActions {

    @XmlEnumValue("WaiveMinAmountByCycle")
    WAIVE_MIN_AMOUNT_BY_CYCLE("WaiveMinAmountByCycle"),
    @XmlEnumValue("ManualMinAmountUpdate")
    MANUAL_MIN_AMOUNT_UPDATE("ManualMinAmountUpdate");
    private final String value;

    DelinquencyActions(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static DelinquencyActions fromValue(String v) {
        for (DelinquencyActions c: DelinquencyActions.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
