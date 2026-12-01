
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RewardAccountInformationRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RewardAccountInformationRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RewardAccountReferenceType"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RewardLevel"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RewardAccountInformationRequest", propOrder = {
    "reference",
    "identifier",
    "customerNumber",
    "rewardLevel"
})
public class RewardAccountInformationRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected RewardAccountReferenceType reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "RewardLevel", required = true)
    @XmlSchemaType(name = "string")
    protected RewardLevel rewardLevel;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link RewardAccountReferenceType }
     *     
     */
    public RewardAccountReferenceType getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link RewardAccountReferenceType }
     *     
     */
    public void setReference(RewardAccountReferenceType value) {
        this.reference = value;
    }

    /**
     * Gets the value of the identifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the value of the identifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentifier(String value) {
        this.identifier = value;
    }

    /**
     * Gets the value of the customerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Sets the value of the customerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerNumber(String value) {
        this.customerNumber = value;
    }

    /**
     * Gets the value of the rewardLevel property.
     * 
     * @return
     *     possible object is
     *     {@link RewardLevel }
     *     
     */
    public RewardLevel getRewardLevel() {
        return rewardLevel;
    }

    /**
     * Sets the value of the rewardLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link RewardLevel }
     *     
     */
    public void setRewardLevel(RewardLevel value) {
        this.rewardLevel = value;
    }

}
