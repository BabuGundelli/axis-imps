
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetCardTokenAuthentValueResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetCardTokenAuthentValueResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="Fcardnumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Fexpirydate" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDateTime"/>
 *         &lt;element name="Atokenreferenceid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Ftav" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetCardTokenAuthentValueResponse", propOrder = {
    "fcardnumber",
    "fexpirydate",
    "atokenreferenceid",
    "ftav"
})
public class GetCardTokenAuthentValueResponse
    extends APIResponse
{

    @XmlElement(name = "Fcardnumber")
    protected String fcardnumber;
    @XmlElement(name = "Fexpirydate", required = true)
    protected NullableDateTime fexpirydate;
    @XmlElement(name = "Atokenreferenceid")
    protected String atokenreferenceid;
    @XmlElement(name = "Ftav")
    protected String ftav;

    /**
     * Gets the value of the atokenreferenceid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAtokenreferenceid() {
        return atokenreferenceid;
    }

    /**
     * Gets the value of the fcardnumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFcardnumber() {
        return fcardnumber;
    }

    /**
     * Gets the value of the fexpirydate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getFexpirydate() {
        return fexpirydate;
    }

    /**
     * Gets the value of the ftav property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFtav() {
        return ftav;
    }

    /**
     * Sets the value of the atokenreferenceid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAtokenreferenceid(String value) {
        this.atokenreferenceid = value;
    }

    /**
     * Sets the value of the fcardnumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFcardnumber(String value) {
        this.fcardnumber = value;
    }

    /**
     * Sets the value of the fexpirydate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setFexpirydate(NullableDateTime value) {
        this.fexpirydate = value;
    }

    /**
     * Sets the value of the ftav property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFtav(String value) {
        this.ftav = value;
    }

}
