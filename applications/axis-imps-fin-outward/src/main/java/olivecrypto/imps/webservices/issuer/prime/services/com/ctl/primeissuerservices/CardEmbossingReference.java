
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardEmbossingReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CardEmbossingReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CardNumber"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CardEmbossingReference")
@XmlEnum
public enum CardEmbossingReference {

    @XmlEnumValue("CardNumber")
    CARD_NUMBER("CardNumber"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    CardEmbossingReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CardEmbossingReference fromValue(String v) {
        for (CardEmbossingReference c: CardEmbossingReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
