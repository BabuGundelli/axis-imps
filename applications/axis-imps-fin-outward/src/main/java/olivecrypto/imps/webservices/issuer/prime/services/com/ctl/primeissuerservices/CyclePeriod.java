
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CyclePeriod.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CyclePeriod">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Day"/>
 *     &lt;enumeration value="Month"/>
 *     &lt;enumeration value="DayInMonth"/>
 *     &lt;enumeration value="DayOfWeek"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CyclePeriod")
@XmlEnum
public enum CyclePeriod {

    @XmlEnumValue("Day")
    DAY("Day"),
    @XmlEnumValue("Month")
    MONTH("Month"),
    @XmlEnumValue("DayInMonth")
    DAY_IN_MONTH("DayInMonth"),
    @XmlEnumValue("DayOfWeek")
    DAY_OF_WEEK("DayOfWeek");
    private final String value;

    CyclePeriod(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CyclePeriod fromValue(String v) {
        for (CyclePeriod c: CyclePeriod.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
