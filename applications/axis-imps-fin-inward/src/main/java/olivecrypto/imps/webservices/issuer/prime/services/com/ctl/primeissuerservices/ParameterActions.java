
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ParameterActions.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ParameterActions">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="AddModify"/>
 *     &lt;enumeration value="Delete"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ParameterActions")
@XmlEnum
public enum ParameterActions {

    @XmlEnumValue("AddModify")
    ADD_MODIFY("AddModify"),
    @XmlEnumValue("Delete")
    DELETE("Delete");
    private final String value;

    ParameterActions(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ParameterActions fromValue(String v) {
        for (ParameterActions c: ParameterActions.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
