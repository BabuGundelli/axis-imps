
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceReferenceType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ServiceReferenceType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="C"/>
 *     &lt;enumeration value="A"/>
 *     &lt;enumeration value="M"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="AccRefCardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ServiceReferenceType")
@XmlEnum
public enum ServiceReferenceType {

    C("C"),
    A("A"),
    M("M"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("AccRefCardSerno")
    ACC_REF_CARD_SERNO("AccRefCardSerno");
    private final String value;

    ServiceReferenceType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ServiceReferenceType fromValue(String v) {
        for (ServiceReferenceType c: ServiceReferenceType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
