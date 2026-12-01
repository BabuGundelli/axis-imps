
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfProfileTrxnFeeDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfProfileTrxnFeeDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ProfileTrxnFeeDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProfileTrxnFeeDetails" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfProfileTrxnFeeDetails", propOrder = {
    "profileTrxnFeeDetails"
})
public class ArrayOfProfileTrxnFeeDetails {

    @XmlElement(name = "ProfileTrxnFeeDetails", nillable = true)
    protected List<ProfileTrxnFeeDetails> profileTrxnFeeDetails;

    /**
     * Gets the value of the profileTrxnFeeDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the profileTrxnFeeDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProfileTrxnFeeDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProfileTrxnFeeDetails }
     * 
     * 
     */
    public List<ProfileTrxnFeeDetails> getProfileTrxnFeeDetails() {
        if (profileTrxnFeeDetails == null) {
            profileTrxnFeeDetails = new ArrayList<ProfileTrxnFeeDetails>();
        }
        return this.profileTrxnFeeDetails;
    }

}
