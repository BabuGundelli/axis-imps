
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for HierarchyInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="HierarchyInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="HierachyStructureList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfHierarchy" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HierarchyInquiryResponse", propOrder = {
    "hierachyStructureList"
})
public class HierarchyInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "HierachyStructureList")
    protected ArrayOfHierarchy hierachyStructureList;

    /**
     * Gets the value of the hierachyStructureList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfHierarchy }
     *     
     */
    public ArrayOfHierarchy getHierachyStructureList() {
        return hierachyStructureList;
    }

    /**
     * Sets the value of the hierachyStructureList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfHierarchy }
     *     
     */
    public void setHierachyStructureList(ArrayOfHierarchy value) {
        this.hierachyStructureList = value;
    }

}
