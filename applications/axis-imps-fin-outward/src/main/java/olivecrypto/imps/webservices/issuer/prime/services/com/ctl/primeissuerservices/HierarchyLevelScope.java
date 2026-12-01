
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for HierarchyLevelScope.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="HierarchyLevelScope">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Current"/>
 *     &lt;enumeration value="Parent"/>
 *     &lt;enumeration value="Children"/>
 *     &lt;enumeration value="CurrentAndParent"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "HierarchyLevelScope")
@XmlEnum
public enum HierarchyLevelScope {

    @XmlEnumValue("Current")
    CURRENT("Current"),
    @XmlEnumValue("Parent")
    PARENT("Parent"),
    @XmlEnumValue("Children")
    CHILDREN("Children"),
    @XmlEnumValue("CurrentAndParent")
    CURRENT_AND_PARENT("CurrentAndParent");
    private final String value;

    HierarchyLevelScope(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static HierarchyLevelScope fromValue(String v) {
        for (HierarchyLevelScope c: HierarchyLevelScope.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
