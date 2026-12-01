
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardTokenMaintenanceReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CardTokenMaintenanceReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="TokenSerno"/>
 *     &lt;enumeration value="TokenNumber"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CardTokenMaintenanceReference")
@XmlEnum
public enum CardTokenMaintenanceReference {

    @XmlEnumValue("TokenSerno")
    TOKEN_SERNO("TokenSerno"),
    @XmlEnumValue("TokenNumber")
    TOKEN_NUMBER("TokenNumber");
    private final String value;

    CardTokenMaintenanceReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CardTokenMaintenanceReference fromValue(String v) {
        for (CardTokenMaintenanceReference c: CardTokenMaintenanceReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
