
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PeriodType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="PeriodType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Last"/>
 *     &lt;enumeration value="Current"/>
 *     &lt;enumeration value="FromTo"/>
 *     &lt;enumeration value="Mini"/>
 *     &lt;enumeration value="GeneratedOn"/>
 *     &lt;enumeration value="Closing"/>
 *     &lt;enumeration value="FromToTrxnDate"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "PeriodType")
@XmlEnum
public enum PeriodType {

    @XmlEnumValue("Last")
    LAST("Last"),
    @XmlEnumValue("Current")
    CURRENT("Current"),
    @XmlEnumValue("FromTo")
    FROM_TO("FromTo"),
    @XmlEnumValue("Mini")
    MINI("Mini"),
    @XmlEnumValue("GeneratedOn")
    GENERATED_ON("GeneratedOn"),
    @XmlEnumValue("Closing")
    CLOSING("Closing"),
    @XmlEnumValue("FromToTrxnDate")
    FROM_TO_TRXN_DATE("FromToTrxnDate");
    private final String value;

    PeriodType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PeriodType fromValue(String v) {
        for (PeriodType c: PeriodType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
