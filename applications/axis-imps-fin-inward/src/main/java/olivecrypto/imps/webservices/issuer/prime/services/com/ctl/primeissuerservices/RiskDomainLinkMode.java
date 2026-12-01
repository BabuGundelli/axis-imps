
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RiskDomainLinkMode.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RiskDomainLinkMode">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="All"/>
 *     &lt;enumeration value="CurrentAndParent"/>
 *     &lt;enumeration value="CurrentAndChildren"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RiskDomainLinkMode")
@XmlEnum
public enum RiskDomainLinkMode {

    @XmlEnumValue("All")
    ALL("All"),
    @XmlEnumValue("CurrentAndParent")
    CURRENT_AND_PARENT("CurrentAndParent"),
    @XmlEnumValue("CurrentAndChildren")
    CURRENT_AND_CHILDREN("CurrentAndChildren");
    private final String value;

    RiskDomainLinkMode(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RiskDomainLinkMode fromValue(String v) {
        for (RiskDomainLinkMode c: RiskDomainLinkMode.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
