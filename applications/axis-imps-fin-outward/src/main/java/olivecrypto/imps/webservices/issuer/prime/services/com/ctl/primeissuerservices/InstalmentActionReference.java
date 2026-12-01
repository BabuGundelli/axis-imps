
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentActionReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InstalmentActionReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Statement"/>
 *     &lt;enumeration value="Instalment"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="AccountSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InstalmentActionReference")
@XmlEnum
public enum InstalmentActionReference {

    @XmlEnumValue("Statement")
    STATEMENT("Statement"),
    @XmlEnumValue("Instalment")
    INSTALMENT("Instalment"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno");
    private final String value;

    InstalmentActionReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InstalmentActionReference fromValue(String v) {
        for (InstalmentActionReference c: InstalmentActionReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
