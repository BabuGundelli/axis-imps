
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
 *         &lt;element name="EntityInquiryByExtensionFieldsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityInquiryResponse" minOccurs="0"/>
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
    "entityInquiryByExtensionFieldsResult"
})
@XmlRootElement(name = "EntityInquiryByExtensionFieldsResponse")
public class EntityInquiryByExtensionFieldsResponse {

    @XmlElement(name = "EntityInquiryByExtensionFieldsResult")
    protected EntityInquiryResponse entityInquiryByExtensionFieldsResult;

    /**
     * Gets the value of the entityInquiryByExtensionFieldsResult property.
     * 
     * @return
     *     possible object is
     *     {@link EntityInquiryResponse }
     *     
     */
    public EntityInquiryResponse getEntityInquiryByExtensionFieldsResult() {
        return entityInquiryByExtensionFieldsResult;
    }

    /**
     * Sets the value of the entityInquiryByExtensionFieldsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityInquiryResponse }
     *     
     */
    public void setEntityInquiryByExtensionFieldsResult(EntityInquiryResponse value) {
        this.entityInquiryByExtensionFieldsResult = value;
    }

}
