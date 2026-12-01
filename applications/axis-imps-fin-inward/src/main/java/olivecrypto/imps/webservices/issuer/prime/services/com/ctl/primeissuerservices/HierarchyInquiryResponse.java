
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
 *         &lt;element name="HierarchyInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}HierarchyInquiryResponse" minOccurs="0"/>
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
    "hierarchyInquiryResult"
})
@XmlRootElement(name = "HierarchyInquiryResponse")
public class HierarchyInquiryResponse {

    @XmlElement(name = "HierarchyInquiryResult")
    protected HierarchyInquiryResponse2 hierarchyInquiryResult;

    /**
     * Gets the value of the hierarchyInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link HierarchyInquiryResponse2 }
     *     
     */
    public HierarchyInquiryResponse2 getHierarchyInquiryResult() {
        return hierarchyInquiryResult;
    }

    /**
     * Sets the value of the hierarchyInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link HierarchyInquiryResponse2 }
     *     
     */
    public void setHierarchyInquiryResult(HierarchyInquiryResponse2 value) {
        this.hierarchyInquiryResult = value;
    }

}
