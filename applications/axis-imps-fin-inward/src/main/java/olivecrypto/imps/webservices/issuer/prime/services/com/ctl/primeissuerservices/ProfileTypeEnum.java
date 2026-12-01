
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileTypeEnum.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ProfileTypeEnum">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Allocation"/>
 *     &lt;enumeration value="Fee"/>
 *     &lt;enumeration value="TrxnFee"/>
 *     &lt;enumeration value="Reward"/>
 *     &lt;enumeration value="StatementSettings"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ProfileTypeEnum")
@XmlEnum
public enum ProfileTypeEnum {

    @XmlEnumValue("Allocation")
    ALLOCATION("Allocation"),
    @XmlEnumValue("Fee")
    FEE("Fee"),
    @XmlEnumValue("TrxnFee")
    TRXN_FEE("TrxnFee"),
    @XmlEnumValue("Reward")
    REWARD("Reward"),
    @XmlEnumValue("StatementSettings")
    STATEMENT_SETTINGS("StatementSettings");
    private final String value;

    ProfileTypeEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ProfileTypeEnum fromValue(String v) {
        for (ProfileTypeEnum c: ProfileTypeEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
