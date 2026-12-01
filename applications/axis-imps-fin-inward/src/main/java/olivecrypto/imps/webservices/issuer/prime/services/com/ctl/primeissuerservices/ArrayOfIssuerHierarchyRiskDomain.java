
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfIssuerHierarchyRiskDomain complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfIssuerHierarchyRiskDomain">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IssuerHierarchyRiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyRiskDomain" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfIssuerHierarchyRiskDomain", propOrder = {
    "issuerHierarchyRiskDomain"
})
public class ArrayOfIssuerHierarchyRiskDomain {

    @XmlElement(name = "IssuerHierarchyRiskDomain", nillable = true)
    protected List<IssuerHierarchyRiskDomain> issuerHierarchyRiskDomain;

    /**
     * Gets the value of the issuerHierarchyRiskDomain property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the issuerHierarchyRiskDomain property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIssuerHierarchyRiskDomain().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link IssuerHierarchyRiskDomain }
     * 
     * 
     */
    public List<IssuerHierarchyRiskDomain> getIssuerHierarchyRiskDomain() {
        if (issuerHierarchyRiskDomain == null) {
            issuerHierarchyRiskDomain = new ArrayList<IssuerHierarchyRiskDomain>();
        }
        return this.issuerHierarchyRiskDomain;
    }

}
