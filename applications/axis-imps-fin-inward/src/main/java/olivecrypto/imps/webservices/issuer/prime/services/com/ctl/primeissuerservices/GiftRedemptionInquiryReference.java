
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GiftRedemptionInquiryReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="GiftRedemptionInquiryReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="RewardAccountNumber"/>
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardNumber"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "GiftRedemptionInquiryReference")
@XmlEnum
public enum GiftRedemptionInquiryReference {

    @XmlEnumValue("RewardAccountNumber")
    REWARD_ACCOUNT_NUMBER("RewardAccountNumber"),
    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardNumber")
    CARD_NUMBER("CardNumber"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    GiftRedemptionInquiryReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static GiftRedemptionInquiryReference fromValue(String v) {
        for (GiftRedemptionInquiryReference c: GiftRedemptionInquiryReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
