
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RewardAccountInformationResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RewardAccountInformationResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="RewardAccountInformation" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRewardAccountInformationData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RewardAccountInformationResponse", propOrder = {
    "rewardAccountInformation"
})
public class RewardAccountInformationResponse
    extends APIResponse
{

    @XmlElement(name = "RewardAccountInformation")
    protected ArrayOfRewardAccountInformationData rewardAccountInformation;

    /**
     * Gets the value of the rewardAccountInformation property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRewardAccountInformationData }
     *     
     */
    public ArrayOfRewardAccountInformationData getRewardAccountInformation() {
        return rewardAccountInformation;
    }

    /**
     * Sets the value of the rewardAccountInformation property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRewardAccountInformationData }
     *     
     */
    public void setRewardAccountInformation(ArrayOfRewardAccountInformationData value) {
        this.rewardAccountInformation = value;
    }

}
