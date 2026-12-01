
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfRewardAccountInformationData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRewardAccountInformationData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RewardAccountInformationData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RewardAccountInformationData" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRewardAccountInformationData", propOrder = {
    "rewardAccountInformationData"
})
public class ArrayOfRewardAccountInformationData {

    @XmlElement(name = "RewardAccountInformationData", nillable = true)
    protected List<RewardAccountInformationData> rewardAccountInformationData;

    /**
     * Gets the value of the rewardAccountInformationData property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the rewardAccountInformationData property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRewardAccountInformationData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RewardAccountInformationData }
     * 
     * 
     */
    public List<RewardAccountInformationData> getRewardAccountInformationData() {
        if (rewardAccountInformationData == null) {
            rewardAccountInformationData = new ArrayList<RewardAccountInformationData>();
        }
        return this.rewardAccountInformationData;
    }

}
