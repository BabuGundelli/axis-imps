
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InquiryType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InquiryType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CurrentStatement"/>
 *     &lt;enumeration value="GeneratedStatement"/>
 *     &lt;enumeration value="SimulateClosure"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InquiryType")
@XmlEnum
public enum InquiryType {

    @XmlEnumValue("CurrentStatement")
    CURRENT_STATEMENT("CurrentStatement"),
    @XmlEnumValue("GeneratedStatement")
    GENERATED_STATEMENT("GeneratedStatement"),
    @XmlEnumValue("SimulateClosure")
    SIMULATE_CLOSURE("SimulateClosure");
    private final String value;

    InquiryType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InquiryType fromValue(String v) {
        for (InquiryType c: InquiryType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
