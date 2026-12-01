
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import olivecrypto.imps.services.com.ctl.IssuerInstalmentAmortizationData;


/**
 * <p>Java class for ArrayOfIssuerInstalmentAmortizationData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfIssuerInstalmentAmortizationData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IssuerInstalmentAmortizationData" type="{CTL.COM.Services}IssuerInstalmentAmortizationData" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfIssuerInstalmentAmortizationData", propOrder = {
    "issuerInstalmentAmortizationData"
})
public class ArrayOfIssuerInstalmentAmortizationData {

    @XmlElement(name = "IssuerInstalmentAmortizationData", nillable = true)
    protected List<IssuerInstalmentAmortizationData> issuerInstalmentAmortizationData;

    /**
     * Gets the value of the issuerInstalmentAmortizationData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the issuerInstalmentAmortizationData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIssuerInstalmentAmortizationData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link IssuerInstalmentAmortizationData }
     * 
     * 
     */
    public List<IssuerInstalmentAmortizationData> getIssuerInstalmentAmortizationData() {
        if (issuerInstalmentAmortizationData == null) {
            issuerInstalmentAmortizationData = new ArrayList<IssuerInstalmentAmortizationData>();
        }
        return this.issuerInstalmentAmortizationData;
    }

}
