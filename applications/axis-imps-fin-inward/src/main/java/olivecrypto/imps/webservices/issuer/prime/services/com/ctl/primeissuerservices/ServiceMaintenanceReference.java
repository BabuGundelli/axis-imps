
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceMaintenanceReference.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ServiceMaintenanceReference">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Customer"/>
 *     &lt;enumeration value="Account"/>
 *     &lt;enumeration value="Card"/>
 *     &lt;enumeration value="PersonSSN"/>
 *     &lt;enumeration value="PersonCustId"/>
 *     &lt;enumeration value="AccountSerno"/>
 *     &lt;enumeration value="CardSerno"/>
 *     &lt;enumeration value="StatementSerno"/>
 *     &lt;enumeration value="LevelId"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ServiceMaintenanceReference")
@XmlEnum
public enum ServiceMaintenanceReference {

    @XmlEnumValue("Customer")
    CUSTOMER("Customer"),
    @XmlEnumValue("Account")
    ACCOUNT("Account"),
    @XmlEnumValue("Card")
    CARD("Card"),
    @XmlEnumValue("PersonSSN")
    PERSON_SSN("PersonSSN"),
    @XmlEnumValue("PersonCustId")
    PERSON_CUST_ID("PersonCustId"),
    @XmlEnumValue("AccountSerno")
    ACCOUNT_SERNO("AccountSerno"),
    @XmlEnumValue("CardSerno")
    CARD_SERNO("CardSerno"),
    @XmlEnumValue("StatementSerno")
    STATEMENT_SERNO("StatementSerno"),
    @XmlEnumValue("LevelId")
    LEVEL_ID("LevelId");
    private final String value;

    ServiceMaintenanceReference(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ServiceMaintenanceReference fromValue(String v) {
        for (ServiceMaintenanceReference c: ServiceMaintenanceReference.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
