
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceRequestType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ServiceRequestType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Reissue"/>
 *     &lt;enumeration value="ReprintPIN"/>
 *     &lt;enumeration value="GeneratePIN"/>
 *     &lt;enumeration value="CloseCard"/>
 *     &lt;enumeration value="CloseAccount"/>
 *     &lt;enumeration value="SimulateCloseAccount"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ServiceRequestType")
@XmlEnum
public enum ServiceRequestType {

    @XmlEnumValue("Reissue")
    REISSUE("Reissue"),
    @XmlEnumValue("ReprintPIN")
    REPRINT_PIN("ReprintPIN"),
    @XmlEnumValue("GeneratePIN")
    GENERATE_PIN("GeneratePIN"),
    @XmlEnumValue("CloseCard")
    CLOSE_CARD("CloseCard"),
    @XmlEnumValue("CloseAccount")
    CLOSE_ACCOUNT("CloseAccount"),
    @XmlEnumValue("SimulateCloseAccount")
    SIMULATE_CLOSE_ACCOUNT("SimulateCloseAccount");
    private final String value;

    ServiceRequestType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ServiceRequestType fromValue(String v) {
        for (ServiceRequestType c: ServiceRequestType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
