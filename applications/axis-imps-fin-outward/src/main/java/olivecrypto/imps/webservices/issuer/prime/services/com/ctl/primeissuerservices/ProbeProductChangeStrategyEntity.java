
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeProductChangeStrategyEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeProductChangeStrategyEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Produpgradedowngrade" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Newproducttype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Newproductdescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Produpgradesparenum1" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Produpgradesparenum2" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Produpgradesparetext1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Produpgradesparetext2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeProductChangeStrategyEntity", propOrder = {
    "produpgradedowngrade",
    "newproducttype",
    "newproductdescription",
    "produpgradesparenum1",
    "produpgradesparenum2",
    "produpgradesparetext1",
    "produpgradesparetext2"
})
public class ProbeProductChangeStrategyEntity {

    @XmlElement(name = "Produpgradedowngrade")
    protected String produpgradedowngrade;
    @XmlElement(name = "Newproducttype")
    protected String newproducttype;
    @XmlElement(name = "Newproductdescription")
    protected String newproductdescription;
    @XmlElement(name = "Produpgradesparenum1", required = true)
    protected NullableInt64 produpgradesparenum1;
    @XmlElement(name = "Produpgradesparenum2", required = true)
    protected NullableInt64 produpgradesparenum2;
    @XmlElement(name = "Produpgradesparetext1")
    protected String produpgradesparetext1;
    @XmlElement(name = "Produpgradesparetext2")
    protected String produpgradesparetext2;

    /**
     * Gets the value of the newproductdescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewproductdescription() {
        return newproductdescription;
    }

    /**
     * Gets the value of the newproducttype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewproducttype() {
        return newproducttype;
    }

    /**
     * Gets the value of the produpgradedowngrade property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProdupgradedowngrade() {
        return produpgradedowngrade;
    }

    /**
     * Gets the value of the produpgradesparenum1 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getProdupgradesparenum1() {
        return produpgradesparenum1;
    }

    /**
     * Gets the value of the produpgradesparenum2 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getProdupgradesparenum2() {
        return produpgradesparenum2;
    }

    /**
     * Gets the value of the produpgradesparetext1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProdupgradesparetext1() {
        return produpgradesparetext1;
    }

    /**
     * Gets the value of the produpgradesparetext2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProdupgradesparetext2() {
        return produpgradesparetext2;
    }

    /**
     * Sets the value of the newproductdescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewproductdescription(String value) {
        this.newproductdescription = value;
    }

    /**
     * Sets the value of the newproducttype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewproducttype(String value) {
        this.newproducttype = value;
    }

    /**
     * Sets the value of the produpgradedowngrade property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProdupgradedowngrade(String value) {
        this.produpgradedowngrade = value;
    }

    /**
     * Sets the value of the produpgradesparenum1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setProdupgradesparenum1(NullableInt64 value) {
        this.produpgradesparenum1 = value;
    }

    /**
     * Sets the value of the produpgradesparenum2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setProdupgradesparenum2(NullableInt64 value) {
        this.produpgradesparenum2 = value;
    }

    /**
     * Sets the value of the produpgradesparetext1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProdupgradesparetext1(String value) {
        this.produpgradesparetext1 = value;
    }

    /**
     * Sets the value of the produpgradesparetext2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProdupgradesparetext2(String value) {
        this.produpgradesparetext2 = value;
    }

}
