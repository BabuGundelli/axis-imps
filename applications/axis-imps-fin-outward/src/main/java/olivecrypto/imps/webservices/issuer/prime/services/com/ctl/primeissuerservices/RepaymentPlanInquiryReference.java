
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanInquiryReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="RepaymentPlanInquiryReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="AccountNumber"/>
 *     &lt;enumeration value="AccountSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RepaymentPlanInquiryReference")
@XmlEnum
public enum RepaymentPlanInquiryReference {

    @XmlEnumValue("AccountNumber")
    ACCOUNT_NUMBER("AccountNumber"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno");
    private final String value;

    RepaymentPlanInquiryReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static RepaymentPlanInquiryReference fromValue(String v) {
        for (RepaymentPlanInquiryReference c: RepaymentPlanInquiryReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
