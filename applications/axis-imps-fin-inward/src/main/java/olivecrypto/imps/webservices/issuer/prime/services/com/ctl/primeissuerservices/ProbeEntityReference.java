
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeEntityReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ProbeEntityReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CustomerNumber"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ProbeEntityReference")
@XmlEnum
public enum ProbeEntityReference {

    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CustomerNumber")
    CUSTOMER_NUMBER("CustomerNumber");
    private final String value;

    ProbeEntityReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ProbeEntityReference fromValue(String v) {
        for (ProbeEntityReference c: ProbeEntityReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
