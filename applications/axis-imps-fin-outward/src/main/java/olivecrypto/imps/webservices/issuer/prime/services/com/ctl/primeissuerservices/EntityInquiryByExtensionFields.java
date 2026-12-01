
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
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
 *         &lt;element name="xmlRequest" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityInquiryByExtensionFieldsRequest" minOccurs="0"/>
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
    "xmlRequest"
})
@XmlRootElement(name = "EntityInquiryByExtensionFields")
public class EntityInquiryByExtensionFields {

    protected EntityInquiryByExtensionFieldsRequest xmlRequest;

    /**
     * Gets the value of the xmlRequest property.
     * 
     * @return
     *     possible object is
     *     {@link EntityInquiryByExtensionFieldsRequest }
     *     
     */
    public EntityInquiryByExtensionFieldsRequest getXmlRequest() {
        return xmlRequest;
    }

    /**
     * Sets the value of the xmlRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityInquiryByExtensionFieldsRequest }
     *     
     */
    public void setXmlRequest(EntityInquiryByExtensionFieldsRequest value) {
        this.xmlRequest = value;
    }

}
