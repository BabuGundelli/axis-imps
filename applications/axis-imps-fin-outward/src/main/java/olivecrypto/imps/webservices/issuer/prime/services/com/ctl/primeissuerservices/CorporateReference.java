
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CorporateReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CorporateReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Company"/>
 *     &lt;enumeration value="Agreement"/>
 *     &lt;enumeration value="Department"/>
 *     &lt;enumeration value="CardLevel"/>
 *     &lt;enumeration value="CardNumber"/>
 *     &lt;enumeration value="CardSerno"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CorporateReference")
@XmlEnum
public enum CorporateReference {

    @XmlEnumValue("Company")
    COMPANY("Company"),
    @XmlEnumValue("Agreement")
    AGREEMENT("Agreement"),
    @XmlEnumValue("Department")
    DEPARTMENT("Department"),
    @XmlEnumValue("CardLevel")
    CARD_LEVEL("CardLevel"),
    @XmlEnumValue("CardNumber")
    CARD_NUMBER("CardNumber"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno");
    private final String value;

    CorporateReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CorporateReference fromValue(String v) {
        for (CorporateReference c: CorporateReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
