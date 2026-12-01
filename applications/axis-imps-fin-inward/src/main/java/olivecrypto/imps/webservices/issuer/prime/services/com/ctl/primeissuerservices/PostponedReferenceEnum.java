
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostponedReferenceEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="PostponedReferenceEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="Statement"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "PostponedReferenceEnum")
@XmlEnum
public enum PostponedReferenceEnum {

    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("Statement")
    STATEMENT("Statement"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    PostponedReferenceEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PostponedReferenceEnum fromValue(String v) {
        for (PostponedReferenceEnum c: PostponedReferenceEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
