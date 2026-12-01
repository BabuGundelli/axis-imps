
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for HierarchyLevelContent.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="HierarchyLevelContent">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="All"/>
 *     &lt;enumeration value="People"/>
 *     &lt;enumeration value="Cards"/>
 *     &lt;enumeration value="Accounts"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "HierarchyLevelContent")
@XmlEnum
public enum HierarchyLevelContent {

    @XmlEnumValue("All")
    ALL("All"),
    @XmlEnumValue("People")
    PEOPLE("People"),
    @XmlEnumValue("Cards")
    CARDS("Cards"),
    @XmlEnumValue("Accounts")
    ACCOUNTS("Accounts");
    private final String value;

    HierarchyLevelContent(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static HierarchyLevelContent fromValue(String v) {
        for (HierarchyLevelContent c: HierarchyLevelContent.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
