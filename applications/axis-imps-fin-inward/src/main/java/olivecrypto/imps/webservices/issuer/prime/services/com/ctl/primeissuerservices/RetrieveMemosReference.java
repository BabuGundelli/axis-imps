
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RetrieveMemosReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RetrieveMemosReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Customer"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="PersonSSN"/>
 *     &lt;enumeration value="PersonCustID"/>
 *     &lt;enumeration value="MemoSerno"/>
 *     &lt;enumeration value="Transaction"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RetrieveMemosReference")
@XmlEnum
public enum RetrieveMemosReference {

    @XmlEnumValue("Customer")
    CUSTOMER("Customer"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("PersonSSN")
    PERSON_SSN("PersonSSN"),
    @XmlEnumValue("PersonCustID")
    PERSON_CUST_ID("PersonCustID"),
    @XmlEnumValue("MemoSerno")
    MEMO_SERNO("MemoSerno"),
    @XmlEnumValue("Transaction")
    TRANSACTION("Transaction"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    RetrieveMemosReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RetrieveMemosReference fromValue(String v) {
        for (RetrieveMemosReference c: RetrieveMemosReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
