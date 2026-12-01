
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentActionAccelerationRepaymentMode.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="InstalmentActionAccelerationRepaymentMode">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="UseInstalmentPlanSettings"/>
 *     &lt;enumeration value="PostAllRepaymentsInSequence"/>
 *     &lt;enumeration value="PostAllRepaymentsGroupedByMessageTypeAndReasonCode"/>
 *     &lt;enumeration value="PostOneTrxnForRemainingPrincipalAndCurrentCycleInt"/>
 *     &lt;enumeration value="PostOneTrxnForRemainingPrincipalOnly"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "InstalmentActionAccelerationRepaymentMode")
@XmlEnum
public enum InstalmentActionAccelerationRepaymentMode {

    @XmlEnumValue("UseInstalmentPlanSettings")
    USE_INSTALMENT_PLAN_SETTINGS("UseInstalmentPlanSettings"),
    @XmlEnumValue("PostAllRepaymentsInSequence")
    POST_ALL_REPAYMENTS_IN_SEQUENCE("PostAllRepaymentsInSequence"),
    @XmlEnumValue("PostAllRepaymentsGroupedByMessageTypeAndReasonCode")
    POST_ALL_REPAYMENTS_GROUPED_BY_MESSAGE_TYPE_AND_REASON_CODE("PostAllRepaymentsGroupedByMessageTypeAndReasonCode"),
    @XmlEnumValue("PostOneTrxnForRemainingPrincipalAndCurrentCycleInt")
    POST_ONE_TRXN_FOR_REMAINING_PRINCIPAL_AND_CURRENT_CYCLE_INT("PostOneTrxnForRemainingPrincipalAndCurrentCycleInt"),
    @XmlEnumValue("PostOneTrxnForRemainingPrincipalOnly")
    POST_ONE_TRXN_FOR_REMAINING_PRINCIPAL_ONLY("PostOneTrxnForRemainingPrincipalOnly");
    private final String value;

    InstalmentActionAccelerationRepaymentMode(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static InstalmentActionAccelerationRepaymentMode fromValue(String v) {
        for (InstalmentActionAccelerationRepaymentMode c: InstalmentActionAccelerationRepaymentMode.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
