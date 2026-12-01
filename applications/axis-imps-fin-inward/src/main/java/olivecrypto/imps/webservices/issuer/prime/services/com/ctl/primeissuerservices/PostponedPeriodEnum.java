
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostponedPeriodEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="PostponedPeriodEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="GeneratedOn"/>
 *     &lt;enumeration value="FromTo"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "PostponedPeriodEnum")
@XmlEnum
public enum PostponedPeriodEnum {

    @XmlEnumValue("GeneratedOn")
    GENERATED_ON("GeneratedOn"),
    @XmlEnumValue("FromTo")
    FROM_TO("FromTo");
    private final String value;

    PostponedPeriodEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PostponedPeriodEnum fromValue(String v) {
        for (PostponedPeriodEnum c: PostponedPeriodEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
