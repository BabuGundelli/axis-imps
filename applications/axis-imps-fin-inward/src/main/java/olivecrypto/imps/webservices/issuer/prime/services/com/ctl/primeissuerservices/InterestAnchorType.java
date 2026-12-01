
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InterestAnchorType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InterestAnchorType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="TransactionDate"/>
 *     &lt;enumeration value="PostingDate"/>
 *     &lt;enumeration value="StatementDate"/>
 *     &lt;enumeration value="DueDate"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InterestAnchorType")
@XmlEnum
public enum InterestAnchorType {

    @XmlEnumValue("TransactionDate")
    TRANSACTION_DATE("TransactionDate"),
    @XmlEnumValue("PostingDate")
    POSTING_DATE("PostingDate"),
    @XmlEnumValue("StatementDate")
    STATEMENT_DATE("StatementDate"),
    @XmlEnumValue("DueDate")
    DUE_DATE("DueDate");
    private final String value;

    InterestAnchorType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InterestAnchorType fromValue(String v) {
        for (InterestAnchorType c: InterestAnchorType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
