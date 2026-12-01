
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
 *         &lt;element name="HierarchyRiskDomainInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}HierarchyRiskDomainInquiryResponse" minOccurs="0"/>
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
    "hierarchyRiskDomainInquiryResult"
})
@XmlRootElement(name = "HierarchyRiskDomainInquiryResponse")
public class HierarchyRiskDomainInquiryResponse {

    @XmlElement(name = "HierarchyRiskDomainInquiryResult")
    protected HierarchyRiskDomainInquiryResponse2 hierarchyRiskDomainInquiryResult;

    /**
     * Gets the value of the hierarchyRiskDomainInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link HierarchyRiskDomainInquiryResponse2 }
     *     
     */
    public HierarchyRiskDomainInquiryResponse2 getHierarchyRiskDomainInquiryResult() {
        return hierarchyRiskDomainInquiryResult;
    }

    /**
     * Sets the value of the hierarchyRiskDomainInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link HierarchyRiskDomainInquiryResponse2 }
     *     
     */
    public void setHierarchyRiskDomainInquiryResult(HierarchyRiskDomainInquiryResponse2 value) {
        this.hierarchyRiskDomainInquiryResult = value;
    }

}
