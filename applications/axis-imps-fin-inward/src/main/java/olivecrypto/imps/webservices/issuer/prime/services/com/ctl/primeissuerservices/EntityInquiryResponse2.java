
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="EntityInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityInquiryResponse" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "entityInquiryResult"
})
@XmlRootElement(name = "EntityInquiryResponse")
public class EntityInquiryResponse2 {

    @XmlElement(name = "EntityInquiryResult")
    protected EntityInquiryResponse entityInquiryResult;

    /**
     * Gets the value of the entityInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link EntityInquiryResponse }
     *     
     */
    public EntityInquiryResponse getEntityInquiryResult() {
        return entityInquiryResult;
    }

    /**
     * Sets the value of the entityInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityInquiryResponse }
     *     
     */
    public void setEntityInquiryResult(EntityInquiryResponse value) {
        this.entityInquiryResult = value;
    }

}
