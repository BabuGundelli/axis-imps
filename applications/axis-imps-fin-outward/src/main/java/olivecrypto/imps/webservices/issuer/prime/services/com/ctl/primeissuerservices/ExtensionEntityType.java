
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExtensionEntityType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ExtensionEntityType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="U"/>
 *     &lt;enumeration value="A"/>
 *     &lt;enumeration value="C"/>
 *     &lt;enumeration value="P"/>
 *     &lt;enumeration value="D"/>
 *     &lt;enumeration value="S"/>
 *     &lt;enumeration value="I"/>
 *     &lt;enumeration value="AS"/>
 *     &lt;enumeration value="CS"/>
 *     &lt;enumeration value="L"/>
 *     &lt;enumeration value="INST"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ExtensionEntityType")
@XmlEnum
public enum ExtensionEntityType {

    U,
    A,
    C,
    P,
    D,
    S,
    I,
    AS,
    CS,
    L,
    INST;

    public static ExtensionEntityType fromValue(String v) {
        return valueOf(v);
    }

    public String value() {
        return name();
    }

}
