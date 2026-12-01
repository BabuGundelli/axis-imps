
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CycleType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CycleType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Stay"/>
 *     &lt;enumeration value="Skip"/>
 *     &lt;enumeration value="New"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CycleType")
@XmlEnum
public enum CycleType {

    @XmlEnumValue("Stay")
    STAY("Stay"),
    @XmlEnumValue("Skip")
    SKIP("Skip"),
    @XmlEnumValue("New")
    NEW("New");
    private final String value;

    CycleType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CycleType fromValue(String v) {
        for (CycleType c: CycleType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
