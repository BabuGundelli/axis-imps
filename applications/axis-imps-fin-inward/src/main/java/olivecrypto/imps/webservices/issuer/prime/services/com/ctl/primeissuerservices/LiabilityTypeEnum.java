
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LiabilityTypeEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LiabilityTypeEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="FullLiability"/>
 *     &lt;enumeration value="OwnershipOnly"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LiabilityTypeEnum")
@XmlEnum
public enum LiabilityTypeEnum {

    @XmlEnumValue("FullLiability")
    FULL_LIABILITY("FullLiability"),
    @XmlEnumValue("OwnershipOnly")
    OWNERSHIP_ONLY("OwnershipOnly");
    private final String value;

    LiabilityTypeEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static LiabilityTypeEnum fromValue(String v) {
        for (LiabilityTypeEnum c: LiabilityTypeEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
