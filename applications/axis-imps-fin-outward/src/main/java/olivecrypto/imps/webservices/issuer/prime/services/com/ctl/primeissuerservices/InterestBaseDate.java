
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InterestBaseDate.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InterestBaseDate">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="TransactionDate"/>
 *     &lt;enumeration value="StatementDate"/>
 *     &lt;enumeration value="PostDate"/>
 *     &lt;enumeration value="DueDate"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InterestBaseDate")
@XmlEnum
public enum InterestBaseDate {

    @XmlEnumValue("TransactionDate")
    TRANSACTION_DATE("TransactionDate"),
    @XmlEnumValue("StatementDate")
    STATEMENT_DATE("StatementDate"),
    @XmlEnumValue("PostDate")
    POST_DATE("PostDate"),
    @XmlEnumValue("DueDate")
    DUE_DATE("DueDate");
    private final String value;

    InterestBaseDate(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InterestBaseDate fromValue(String v) {
        for (InterestBaseDate c: InterestBaseDate.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
