
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BankAccInfoReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="BankAccInfoReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="People"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="BankAccount"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "BankAccInfoReference")
@XmlEnum
public enum BankAccInfoReference {

    @XmlEnumValue("People")
    PEOPLE("People"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("BankAccount")
    BANK_ACCOUNT("BankAccount"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    BankAccInfoReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static BankAccInfoReference fromValue(String v) {
        for (BankAccInfoReference c: BankAccInfoReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
