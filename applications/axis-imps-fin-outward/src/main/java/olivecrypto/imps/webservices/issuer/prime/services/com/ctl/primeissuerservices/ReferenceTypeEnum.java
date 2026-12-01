
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ReferenceTypeEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ReferenceTypeEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ReferenceTypeEnum")
@XmlEnum
public enum ReferenceTypeEnum {

    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    ReferenceTypeEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ReferenceTypeEnum fromValue(String v) {
        for (ReferenceTypeEnum c: ReferenceTypeEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
