
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MaintenanceFeeType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="MaintenanceFeeType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="ServiceFee"/>
 *     &lt;enumeration value="TransactionFee"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "MaintenanceFeeType")
@XmlEnum
public enum MaintenanceFeeType {

    @XmlEnumValue("ServiceFee")
    SERVICE_FEE("ServiceFee"),
    @XmlEnumValue("TransactionFee")
    TRANSACTION_FEE("TransactionFee");
    private final String value;

    MaintenanceFeeType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static MaintenanceFeeType fromValue(String v) {
        for (MaintenanceFeeType c: MaintenanceFeeType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
