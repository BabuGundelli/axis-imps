
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DisputeCaseReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="DisputeCaseReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Account"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "DisputeCaseReference")
@XmlEnum
public enum DisputeCaseReference {

    @XmlEnumValue("Account")
    ACCOUNT("Account");
    private final String value;

    DisputeCaseReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static DisputeCaseReference fromValue(String v) {
        for (DisputeCaseReference c: DisputeCaseReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
