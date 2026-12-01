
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
 *         &lt;element name="GetRewardInformationResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RewardAccountInformationResponse" minOccurs="0"/>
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
    "getRewardInformationResult"
})
@XmlRootElement(name = "GetRewardInformationResponse")
public class GetRewardInformationResponse {

    @XmlElement(name = "GetRewardInformationResult")
    protected RewardAccountInformationResponse getRewardInformationResult;

    /**
     * Gets the value of the getRewardInformationResult property.
     * 
     * @return
     *     possible object is
     *     {@link RewardAccountInformationResponse }
     *     
     */
    public RewardAccountInformationResponse getGetRewardInformationResult() {
        return getRewardInformationResult;
    }

    /**
     * Sets the value of the getRewardInformationResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link RewardAccountInformationResponse }
     *     
     */
    public void setGetRewardInformationResult(RewardAccountInformationResponse value) {
        this.getRewardInformationResult = value;
    }

}
