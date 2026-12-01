
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementContentType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="StatementContentType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="LevelToDepth"/>
 *     &lt;enumeration value="Corporate"/>
 *     &lt;enumeration value="Hierarchy"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "StatementContentType")
@XmlEnum
public enum StatementContentType {

    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("LevelToDepth")
    LEVEL_TO_DEPTH("LevelToDepth"),
    @XmlEnumValue("Corporate")
    CORPORATE("Corporate"),
    @XmlEnumValue("Hierarchy")
    HIERARCHY("Hierarchy");
    private final String value;

    StatementContentType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static StatementContentType fromValue(String v) {
        for (StatementContentType c: StatementContentType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
