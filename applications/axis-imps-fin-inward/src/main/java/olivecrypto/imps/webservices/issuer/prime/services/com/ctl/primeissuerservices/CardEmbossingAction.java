
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardEmbossingAction.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="CardEmbossingAction">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="IssueInstant"/>
 *     &lt;enumeration value="IssueInstantSuccess"/>
 *     &lt;enumeration value="IssueInstantFailure"/>
 *     &lt;enumeration value="IssueNormal"/>
 *     &lt;enumeration value="IssueVirtual"/>
 *     &lt;enumeration value="MarkIssueInstant"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "CardEmbossingAction")
@XmlEnum
public enum CardEmbossingAction {

    @XmlEnumValue("IssueInstant")
    ISSUE_INSTANT("IssueInstant"),
    @XmlEnumValue("IssueInstantSuccess")
    ISSUE_INSTANT_SUCCESS("IssueInstantSuccess"),
    @XmlEnumValue("IssueInstantFailure")
    ISSUE_INSTANT_FAILURE("IssueInstantFailure"),
    @XmlEnumValue("IssueNormal")
    ISSUE_NORMAL("IssueNormal"),
    @XmlEnumValue("IssueVirtual")
    ISSUE_VIRTUAL("IssueVirtual"),
    @XmlEnumValue("MarkIssueInstant")
    MARK_ISSUE_INSTANT("MarkIssueInstant");
    private final String value;

    CardEmbossingAction(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CardEmbossingAction fromValue(String v) {
        for (CardEmbossingAction c: CardEmbossingAction.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
