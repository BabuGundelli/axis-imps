
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BankAccountAction.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="BankAccountAction">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Add"/>
 *     &lt;enumeration value="Link"/>
 *     &lt;enumeration value="Delink"/>
 *     &lt;enumeration value="Modify"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "BankAccountAction")
@XmlEnum
public enum BankAccountAction {

    @XmlEnumValue("Add")
    ADD("Add"),
    @XmlEnumValue("Link")
    LINK("Link"),
    @XmlEnumValue("Delink")
    DELINK("Delink"),
    @XmlEnumValue("Modify")
    MODIFY("Modify");
    private final String value;

    BankAccountAction(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static BankAccountAction fromValue(String v) {
        for (BankAccountAction c: BankAccountAction.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
