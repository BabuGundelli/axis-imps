
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RewardAccountReferenceType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RewardAccountReferenceType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CustomerNumber"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="CardNumber"/>
 *     &lt;enumeration value="LevelID"/>
 *     &lt;enumeration value="RewardAccountNumber"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RewardAccountReferenceType")
@XmlEnum
public enum RewardAccountReferenceType {

    @XmlEnumValue("CustomerNumber")
    CUSTOMER_NUMBER("CustomerNumber"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("CardNumber")
    CARD_NUMBER("CardNumber"),
    @XmlEnumValue("LevelID")
    LEVEL_ID("LevelID"),
    @XmlEnumValue("RewardAccountNumber")
    REWARD_ACCOUNT_NUMBER("RewardAccountNumber");
    public static RewardAccountReferenceType fromValue(String v) {
        for (RewardAccountReferenceType c: RewardAccountReferenceType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    RewardAccountReferenceType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
