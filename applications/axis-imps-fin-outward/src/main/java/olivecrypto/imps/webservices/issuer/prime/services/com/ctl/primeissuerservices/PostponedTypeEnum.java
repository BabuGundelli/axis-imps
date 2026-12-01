
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostponedTypeEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="PostponedTypeEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Postponed"/>
 *     &lt;enumeration value="AllowedToBePostponed"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "PostponedTypeEnum")
@XmlEnum
public enum PostponedTypeEnum {

    @XmlEnumValue("Postponed")
    POSTPONED("Postponed"),
    @XmlEnumValue("AllowedToBePostponed")
    ALLOWED_TO_BE_POSTPONED("AllowedToBePostponed");
    private final String value;

    PostponedTypeEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PostponedTypeEnum fromValue(String v) {
        for (PostponedTypeEnum c: PostponedTypeEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
