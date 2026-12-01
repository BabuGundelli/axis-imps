
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetProbeDetailsRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetProbeDetailsRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Entity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeEntityReference"/>
 *         &lt;element name="ReferenceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetProbeDetailsRequest", propOrder = {
    "entity",
    "referenceNumber"
})
public class GetProbeDetailsRequest
    extends APIArguments
{

    @XmlElement(name = "Entity", required = true)
    @XmlSchemaType(name = "string")
    protected ProbeEntityReference entity;
    @XmlElement(name = "ReferenceNumber")
    protected String referenceNumber;

    /**
     * Gets the value of the entity property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeEntityReference }
     *     
     */
    public ProbeEntityReference getEntity() {
        return entity;
    }

    /**
     * Sets the value of the entity property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeEntityReference }
     *     
     */
    public void setEntity(ProbeEntityReference value) {
        this.entity = value;
    }

    /**
     * Gets the value of the referenceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReferenceNumber() {
        return referenceNumber;
    }

    /**
     * Sets the value of the referenceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReferenceNumber(String value) {
        this.referenceNumber = value;
    }

}
