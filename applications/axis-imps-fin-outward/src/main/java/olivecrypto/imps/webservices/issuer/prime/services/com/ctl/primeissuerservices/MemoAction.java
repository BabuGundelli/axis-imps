
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MemoAction.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="MemoAction">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="NewMemo"/>
 *     &lt;enumeration value="ModifyMemo"/>
 *     &lt;enumeration value="InactivateMemo"/>
 *     &lt;enumeration value="ActivateMemo"/>
 *     &lt;enumeration value="DeleteMemo"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "MemoAction")
@XmlEnum
public enum MemoAction {

    @XmlEnumValue("NewMemo")
    NEW_MEMO("NewMemo"),
    @XmlEnumValue("ModifyMemo")
    MODIFY_MEMO("ModifyMemo"),
    @XmlEnumValue("InactivateMemo")
    INACTIVATE_MEMO("InactivateMemo"),
    @XmlEnumValue("ActivateMemo")
    ACTIVATE_MEMO("ActivateMemo"),
    @XmlEnumValue("DeleteMemo")
    DELETE_MEMO("DeleteMemo");
    private final String value;

    MemoAction(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static MemoAction fromValue(String v) {
        for (MemoAction c: MemoAction.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
