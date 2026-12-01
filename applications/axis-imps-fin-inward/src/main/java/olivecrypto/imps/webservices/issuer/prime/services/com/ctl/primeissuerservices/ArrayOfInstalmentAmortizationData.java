
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfInstalmentAmortizationData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfInstalmentAmortizationData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InstalmentAmortizationData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentAmortizationData" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfInstalmentAmortizationData", propOrder = {
    "instalmentAmortizationData"
})
public class ArrayOfInstalmentAmortizationData {

    @XmlElement(name = "InstalmentAmortizationData", nillable = true)
    protected List<InstalmentAmortizationData> instalmentAmortizationData;

    /**
     * Gets the value of the instalmentAmortizationData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the instalmentAmortizationData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInstalmentAmortizationData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link InstalmentAmortizationData }
     * 
     * 
     */
    public List<InstalmentAmortizationData> getInstalmentAmortizationData() {
        if (instalmentAmortizationData == null) {
            instalmentAmortizationData = new ArrayList<InstalmentAmortizationData>();
        }
        return this.instalmentAmortizationData;
    }

}
