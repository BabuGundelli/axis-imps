
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetMatchedTransactionsSearchMode.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="GetMatchedTransactionsSearchMode">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Issuer"/>
 *     &lt;enumeration value="Acquirer"/>
 *     &lt;enumeration value="OnUs"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "GetMatchedTransactionsSearchMode")
@XmlEnum
public enum GetMatchedTransactionsSearchMode {

    @XmlEnumValue("Issuer")
    ISSUER("Issuer"),
    @XmlEnumValue("Acquirer")
    ACQUIRER("Acquirer"),
    @XmlEnumValue("OnUs")
    ON_US("OnUs");
    public static GetMatchedTransactionsSearchMode fromValue(String v) {
        for (GetMatchedTransactionsSearchMode c: GetMatchedTransactionsSearchMode.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    GetMatchedTransactionsSearchMode(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
