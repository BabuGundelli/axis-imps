
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeOverrideMaintenanceEntityType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="FeeOverrideMaintenanceEntityType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="CardNumber"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "FeeOverrideMaintenanceEntityType")
@XmlEnum
public enum FeeOverrideMaintenanceEntityType {

    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("CardNumber")
    CARD_NUMBER("CardNumber"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    FeeOverrideMaintenanceEntityType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static FeeOverrideMaintenanceEntityType fromValue(String v) {
        for (FeeOverrideMaintenanceEntityType c: FeeOverrideMaintenanceEntityType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
