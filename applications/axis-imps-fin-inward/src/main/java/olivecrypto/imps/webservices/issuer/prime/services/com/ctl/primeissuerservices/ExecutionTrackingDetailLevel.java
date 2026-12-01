
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExecutionTrackingDetailLevel.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ExecutionTrackingDetailLevel">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="BusinessOperationStatus"/>
 *     &lt;enumeration value="UserActivity"/>
 *     &lt;enumeration value="ApplicationLog"/>
 *     &lt;enumeration value="OnlineAcquirerLog"/>
 *     &lt;enumeration value="All"/>
 *     &lt;enumeration value="OnlineIssuerLog"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ExecutionTrackingDetailLevel")
@XmlEnum
public enum ExecutionTrackingDetailLevel {

    @XmlEnumValue("BusinessOperationStatus")
    BUSINESS_OPERATION_STATUS("BusinessOperationStatus"),
    @XmlEnumValue("UserActivity")
    USER_ACTIVITY("UserActivity"),
    @XmlEnumValue("ApplicationLog")
    APPLICATION_LOG("ApplicationLog"),
    @XmlEnumValue("OnlineAcquirerLog")
    ONLINE_ACQUIRER_LOG("OnlineAcquirerLog"),
    @XmlEnumValue("All")
    ALL("All"),
    @XmlEnumValue("OnlineIssuerLog")
    ONLINE_ISSUER_LOG("OnlineIssuerLog");
    private final String value;

    ExecutionTrackingDetailLevel(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ExecutionTrackingDetailLevel fromValue(String v) {
        for (ExecutionTrackingDetailLevel c: ExecutionTrackingDetailLevel.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
