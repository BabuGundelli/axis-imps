
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeRepricingStrategyEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeRepricingStrategyEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Eligibleforrepricing" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Repricingprofile1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Repricingprofile2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Repricingprofile3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Repricingprofile4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Repricingprofile5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Repricinglettercode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeRepricingStrategyEntity", propOrder = {
    "eligibleforrepricing",
    "repricingprofile1",
    "repricingprofile2",
    "repricingprofile3",
    "repricingprofile4",
    "repricingprofile5",
    "repricinglettercode"
})
public class ProbeRepricingStrategyEntity {

    @XmlElement(name = "Eligibleforrepricing", required = true)
    protected NullableInt16 eligibleforrepricing;
    @XmlElement(name = "Repricingprofile1")
    protected String repricingprofile1;
    @XmlElement(name = "Repricingprofile2")
    protected String repricingprofile2;
    @XmlElement(name = "Repricingprofile3")
    protected String repricingprofile3;
    @XmlElement(name = "Repricingprofile4")
    protected String repricingprofile4;
    @XmlElement(name = "Repricingprofile5")
    protected String repricingprofile5;
    @XmlElement(name = "Repricinglettercode")
    protected String repricinglettercode;

    /**
     * Gets the value of the eligibleforrepricing property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getEligibleforrepricing() {
        return eligibleforrepricing;
    }

    /**
     * Sets the value of the eligibleforrepricing property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setEligibleforrepricing(NullableInt16 value) {
        this.eligibleforrepricing = value;
    }

    /**
     * Gets the value of the repricingprofile1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRepricingprofile1() {
        return repricingprofile1;
    }

    /**
     * Sets the value of the repricingprofile1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRepricingprofile1(String value) {
        this.repricingprofile1 = value;
    }

    /**
     * Gets the value of the repricingprofile2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRepricingprofile2() {
        return repricingprofile2;
    }

    /**
     * Sets the value of the repricingprofile2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRepricingprofile2(String value) {
        this.repricingprofile2 = value;
    }

    /**
     * Gets the value of the repricingprofile3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRepricingprofile3() {
        return repricingprofile3;
    }

    /**
     * Sets the value of the repricingprofile3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRepricingprofile3(String value) {
        this.repricingprofile3 = value;
    }

    /**
     * Gets the value of the repricingprofile4 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRepricingprofile4() {
        return repricingprofile4;
    }

    /**
     * Sets the value of the repricingprofile4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRepricingprofile4(String value) {
        this.repricingprofile4 = value;
    }

    /**
     * Gets the value of the repricingprofile5 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRepricingprofile5() {
        return repricingprofile5;
    }

    /**
     * Sets the value of the repricingprofile5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRepricingprofile5(String value) {
        this.repricingprofile5 = value;
    }

    /**
     * Gets the value of the repricinglettercode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRepricinglettercode() {
        return repricinglettercode;
    }

    /**
     * Sets the value of the repricinglettercode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRepricinglettercode(String value) {
        this.repricinglettercode = value;
    }

}
