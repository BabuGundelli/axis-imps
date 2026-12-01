
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostTo.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="PostTo">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="Reward"/>
 *     &lt;enumeration value="Invoice"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "PostTo")
@XmlEnum
public enum PostTo {

    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("Reward")
    REWARD("Reward"),
    @XmlEnumValue("Invoice")
    INVOICE("Invoice");
    private final String value;

    PostTo(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PostTo fromValue(String v) {
        for (PostTo c: PostTo.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
