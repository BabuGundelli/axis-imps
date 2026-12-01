
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InvoiceInfo.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InvoiceInfo">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="DueNotPaid"/>
 *     &lt;enumeration value="All"/>
 *     &lt;enumeration value="ClosePaid"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InvoiceInfo")
@XmlEnum
public enum InvoiceInfo {

    @XmlEnumValue("DueNotPaid")
    DUE_NOT_PAID("DueNotPaid"),
    @XmlEnumValue("All")
    ALL("All"),
    @XmlEnumValue("ClosePaid")
    CLOSE_PAID("ClosePaid");
    private final String value;

    InvoiceInfo(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InvoiceInfo fromValue(String v) {
        for (InvoiceInfo c: InvoiceInfo.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
