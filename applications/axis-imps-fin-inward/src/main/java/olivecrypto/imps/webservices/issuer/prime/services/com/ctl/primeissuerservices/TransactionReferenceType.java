
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TransactionReferenceType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="TransactionReferenceType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="C"/>
 *     &lt;enumeration value="A"/>
 *     &lt;enumeration value="AS"/>
 *     &lt;enumeration value="CS"/>
 *     &lt;enumeration value="I"/>
 *     &lt;enumeration value="L"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "TransactionReferenceType")
@XmlEnum
public enum TransactionReferenceType {

    C,
    A,
    AS,
    CS,
    I,
    L;

    public String value() {
        return name();
    }

    public static TransactionReferenceType fromValue(String v) {
        return valueOf(v);
    }

}
