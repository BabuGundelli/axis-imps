
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RecalculationScope.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RecalculationScope">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="All"/>
 *     &lt;enumeration value="Specified"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RecalculationScope")
@XmlEnum
public enum RecalculationScope {

    @XmlEnumValue("All")
    ALL("All"),
    @XmlEnumValue("Specified")
    SPECIFIED("Specified");
    private final String value;

    RecalculationScope(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RecalculationScope fromValue(String v) {
        for (RecalculationScope c: RecalculationScope.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
