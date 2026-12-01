
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerHierarchyRiskDomain complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="IssuerHierarchyRiskDomain">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Serno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Numberx" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MakeAuthGroups" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AuthCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IssuerHierarchyRiskDomain", propOrder = {
    "serno",
    "name",
    "numberx",
    "makeAuthGroups",
    "authCurrency"
})
public class IssuerHierarchyRiskDomain {

    @XmlElement(name = "Serno", required = true)
    protected NullableInt64 serno;
    @XmlElement(name = "Name")
    protected String name;
    @XmlElement(name = "Numberx")
    protected String numberx;
    @XmlElement(name = "MakeAuthGroups")
    protected int makeAuthGroups;
    @XmlElement(name = "AuthCurrency")
    protected String authCurrency;

    /**
     * Gets the value of the serno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSerno() {
        return serno;
    }

    /**
     * Sets the value of the serno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSerno(NullableInt64 value) {
        this.serno = value;
    }

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Gets the value of the numberx property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumberx() {
        return numberx;
    }

    /**
     * Sets the value of the numberx property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumberx(String value) {
        this.numberx = value;
    }

    /**
     * Gets the value of the makeAuthGroups property.
     * 
     */
    public int getMakeAuthGroups() {
        return makeAuthGroups;
    }

    /**
     * Sets the value of the makeAuthGroups property.
     * 
     */
    public void setMakeAuthGroups(int value) {
        this.makeAuthGroups = value;
    }

    /**
     * Gets the value of the authCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthCurrency() {
        return authCurrency;
    }

    /**
     * Sets the value of the authCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthCurrency(String value) {
        this.authCurrency = value;
    }

}
