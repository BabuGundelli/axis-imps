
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
 *         &lt;element name="JoinCardToRewardsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}JoinCardToRewardsResponse" minOccurs="0"/>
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
    "joinCardToRewardsResult"
})
@XmlRootElement(name = "JoinCardToRewardsResponse")
public class JoinCardToRewardsResponse {

    @XmlElement(name = "JoinCardToRewardsResult")
    protected JoinCardToRewardsResponse2 joinCardToRewardsResult;

    /**
     * Gets the value of the joinCardToRewardsResult property.
     * 
     * @return
     *     possible object is
     *     {@link JoinCardToRewardsResponse2 }
     *     
     */
    public JoinCardToRewardsResponse2 getJoinCardToRewardsResult() {
        return joinCardToRewardsResult;
    }

    /**
     * Sets the value of the joinCardToRewardsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link JoinCardToRewardsResponse2 }
     *     
     */
    public void setJoinCardToRewardsResult(JoinCardToRewardsResponse2 value) {
        this.joinCardToRewardsResult = value;
    }

}
