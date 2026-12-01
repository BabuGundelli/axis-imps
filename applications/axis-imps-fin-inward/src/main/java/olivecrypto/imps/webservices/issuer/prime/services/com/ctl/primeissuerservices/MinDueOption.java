
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MinDueOption.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="MinDueOption">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="NoDirectParticipation"/>
 *     &lt;enumeration value="FullInstallmentAmount"/>
 *     &lt;enumeration value="PrincipalAmountOnly"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "MinDueOption")
@XmlEnum
public enum MinDueOption {

    @XmlEnumValue("NoDirectParticipation")
    NO_DIRECT_PARTICIPATION("NoDirectParticipation"),
    @XmlEnumValue("FullInstallmentAmount")
    FULL_INSTALLMENT_AMOUNT("FullInstallmentAmount"),
    @XmlEnumValue("PrincipalAmountOnly")
    PRINCIPAL_AMOUNT_ONLY("PrincipalAmountOnly");
    private final String value;

    MinDueOption(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static MinDueOption fromValue(String v) {
        for (MinDueOption c: MinDueOption.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
