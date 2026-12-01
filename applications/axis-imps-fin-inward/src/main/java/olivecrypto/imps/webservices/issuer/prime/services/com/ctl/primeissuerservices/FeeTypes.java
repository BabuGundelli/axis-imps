
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeTypes.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="FeeTypes">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="ServiceFees"/>
 *     &lt;enumeration value="TransactionFees"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "FeeTypes")
@XmlEnum
public enum FeeTypes {

    @XmlEnumValue("ServiceFees")
    SERVICE_FEES("ServiceFees"),
    @XmlEnumValue("TransactionFees")
    TRANSACTION_FEES("TransactionFees");
    private final String value;

    FeeTypes(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static FeeTypes fromValue(String v) {
        for (FeeTypes c: FeeTypes.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
