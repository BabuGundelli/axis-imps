
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DataRetrievalDomain.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="DataRetrievalDomain">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Live"/>
 *     &lt;enumeration value="Archive"/>
 *     &lt;enumeration value="Global"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "DataRetrievalDomain")
@XmlEnum
public enum DataRetrievalDomain {

    @XmlEnumValue("Live")
    LIVE("Live"),
    @XmlEnumValue("Archive")
    ARCHIVE("Archive"),
    @XmlEnumValue("Global")
    GLOBAL("Global");
    public static DataRetrievalDomain fromValue(String v) {
        for (DataRetrievalDomain c: DataRetrievalDomain.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

    private final String value;

    DataRetrievalDomain(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

}
