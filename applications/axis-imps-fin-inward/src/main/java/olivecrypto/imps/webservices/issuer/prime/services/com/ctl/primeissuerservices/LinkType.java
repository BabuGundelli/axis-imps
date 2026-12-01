
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LinkType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LinkType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CardProfile"/>
 *     &lt;enumeration value="MerchantProfile"/>
 *     &lt;enumeration value="MerchantProduct"/>
 *     &lt;enumeration value="MerchantNumber"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LinkType")
@XmlEnum
public enum LinkType {

    @XmlEnumValue("CardProfile")
    CARD_PROFILE("CardProfile"),
    @XmlEnumValue("MerchantProfile")
    MERCHANT_PROFILE("MerchantProfile"),
    @XmlEnumValue("MerchantProduct")
    MERCHANT_PRODUCT("MerchantProduct"),
    @XmlEnumValue("MerchantNumber")
    MERCHANT_NUMBER("MerchantNumber");
    private final String value;

    LinkType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static LinkType fromValue(String v) {
        for (LinkType c: LinkType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
