
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardReferenceType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CardReferenceType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Serno"/>
 *     &lt;enumeration value="Number"/>
 *     &lt;enumeration value="ExternalReference"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CardReferenceType")
@XmlEnum
public enum CardReferenceType {

    @XmlEnumValue("Serno")
    SERNO("Serno"),
    @XmlEnumValue("Number")
    NUMBER("Number"),
    @XmlEnumValue("ExternalReference")
    EXTERNAL_REFERENCE("ExternalReference");
    public static CardReferenceType fromValue(String v) {
        for (CardReferenceType c: CardReferenceType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    CardReferenceType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
