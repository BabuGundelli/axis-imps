
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PersonTypeEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="PersonTypeEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="SSN"/>
 *     &lt;enumeration value="CustID"/>
 *     &lt;enumeration value="Serno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "PersonTypeEnum")
@XmlEnum
public enum PersonTypeEnum {

    SSN("SSN"),
    @XmlEnumValue("CustID")
    CUST_ID("CustID"),
    @XmlEnumValue("Serno")
    SERNO("Serno");
    private final String value;

    PersonTypeEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PersonTypeEnum fromValue(String v) {
        for (PersonTypeEnum c: PersonTypeEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
