
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetRiskDomainsForEntityReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="GetRiskDomainsForEntityReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CustomerNumber"/>
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardNumber"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "GetRiskDomainsForEntityReference")
@XmlEnum
public enum GetRiskDomainsForEntityReference {

    @XmlEnumValue("CustomerNumber")
    CUSTOMER_NUMBER("CustomerNumber"),
    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardNumber")
    CARD_NUMBER("CardNumber"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    GetRiskDomainsForEntityReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static GetRiskDomainsForEntityReference fromValue(String v) {
        for (GetRiskDomainsForEntityReference c: GetRiskDomainsForEntityReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
