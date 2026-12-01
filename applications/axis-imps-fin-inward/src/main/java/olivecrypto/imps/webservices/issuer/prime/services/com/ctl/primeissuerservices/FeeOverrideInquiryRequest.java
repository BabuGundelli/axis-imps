
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeOverrideInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="FeeOverrideInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="EntityType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FeeOverrideInquiryEntityType"/>
 *         &lt;element name="EntityReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FeeType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FeeTypes"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FeeOverrideInquiryRequest", propOrder = {
    "entityType",
    "entityReference",
    "feeType"
})
public class FeeOverrideInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "EntityType", required = true)
    @XmlSchemaType(name = "string")
    protected FeeOverrideInquiryEntityType entityType;
    @XmlElement(name = "EntityReference")
    protected String entityReference;
    @XmlElement(name = "FeeType", required = true)
    @XmlSchemaType(name = "string")
    protected FeeTypes feeType;

    /**
     * Gets the value of the entityType property.
     * 
     * @return
     *     possible object is
     *     {@link FeeOverrideInquiryEntityType }
     *     
     */
    public FeeOverrideInquiryEntityType getEntityType() {
        return entityType;
    }

    /**
     * Sets the value of the entityType property.
     * 
     * @param value
     *     allowed object is
     *     {@link FeeOverrideInquiryEntityType }
     *     
     */
    public void setEntityType(FeeOverrideInquiryEntityType value) {
        this.entityType = value;
    }

    /**
     * Gets the value of the entityReference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityReference() {
        return entityReference;
    }

    /**
     * Sets the value of the entityReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityReference(String value) {
        this.entityReference = value;
    }

    /**
     * Gets the value of the feeType property.
     * 
     * @return
     *     possible object is
     *     {@link FeeTypes }
     *     
     */
    public FeeTypes getFeeType() {
        return feeType;
    }

    /**
     * Sets the value of the feeType property.
     * 
     * @param value
     *     allowed object is
     *     {@link FeeTypes }
     *     
     */
    public void setFeeType(FeeTypes value) {
        this.feeType = value;
    }

}
