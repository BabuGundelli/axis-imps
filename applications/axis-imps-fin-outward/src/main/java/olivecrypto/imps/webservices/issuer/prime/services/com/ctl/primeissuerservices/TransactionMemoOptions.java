
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TransactionMemoOptions.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="TransactionMemoOptions">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="None"/>
 *     &lt;enumeration value="LastMemos"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "TransactionMemoOptions")
@XmlEnum
public enum TransactionMemoOptions {

    @XmlEnumValue("None")
    NONE("None"),
    @XmlEnumValue("LastMemos")
    LAST_MEMOS("LastMemos");
    private final String value;

    TransactionMemoOptions(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static TransactionMemoOptions fromValue(String v) {
        for (TransactionMemoOptions c: TransactionMemoOptions.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
