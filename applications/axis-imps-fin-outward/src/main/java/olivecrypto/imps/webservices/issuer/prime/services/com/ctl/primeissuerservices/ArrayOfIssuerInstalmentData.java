
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfIssuerInstalmentData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfIssuerInstalmentData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IssuerInstalmentData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerInstalmentData" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfIssuerInstalmentData", propOrder = {
    "issuerInstalmentData"
})
public class ArrayOfIssuerInstalmentData {

    @XmlElement(name = "IssuerInstalmentData", nillable = true)
    protected List<IssuerInstalmentData> issuerInstalmentData;

    /**
     * Gets the value of the issuerInstalmentData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the issuerInstalmentData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIssuerInstalmentData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link IssuerInstalmentData }
     * 
     * 
     */
    public List<IssuerInstalmentData> getIssuerInstalmentData() {
        if (issuerInstalmentData == null) {
            issuerInstalmentData = new ArrayList<IssuerInstalmentData>();
        }
        return this.issuerInstalmentData;
    }

}
