
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerTransactionTypes.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="IssuerTransactionTypes">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Purchase"/>
 *     &lt;enumeration value="Cash"/>
 *     &lt;enumeration value="QuasiCash"/>
 *     &lt;enumeration value="AccountBalance"/>
 *     &lt;enumeration value="AccountBalanceForCollection"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "IssuerTransactionTypes")
@XmlEnum
public enum IssuerTransactionTypes {

    @XmlEnumValue("Purchase")
    PURCHASE("Purchase"),
    @XmlEnumValue("Cash")
    CASH("Cash"),
    @XmlEnumValue("QuasiCash")
    QUASI_CASH("QuasiCash"),
    @XmlEnumValue("AccountBalance")
    ACCOUNT_BALANCE("AccountBalance"),
    @XmlEnumValue("AccountBalanceForCollection")
    ACCOUNT_BALANCE_FOR_COLLECTION("AccountBalanceForCollection");
    private final String value;

    IssuerTransactionTypes(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static IssuerTransactionTypes fromValue(String v) {
        for (IssuerTransactionTypes c: IssuerTransactionTypes.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
