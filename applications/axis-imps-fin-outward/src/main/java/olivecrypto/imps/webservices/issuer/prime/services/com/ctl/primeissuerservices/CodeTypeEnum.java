
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CodeTypeEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CodeTypeEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Alpha3"/>
 *     &lt;enumeration value="Alpha2"/>
 *     &lt;enumeration value="Numeric"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CodeTypeEnum")
@XmlEnum
public enum CodeTypeEnum {

    @XmlEnumValue("Alpha3")
    ALPHA_3("Alpha3"),
    @XmlEnumValue("Alpha2")
    ALPHA_2("Alpha2"),
    @XmlEnumValue("Numeric")
    NUMERIC("Numeric");
    public static CodeTypeEnum fromValue(String v) {
        for (CodeTypeEnum c: CodeTypeEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    CodeTypeEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
