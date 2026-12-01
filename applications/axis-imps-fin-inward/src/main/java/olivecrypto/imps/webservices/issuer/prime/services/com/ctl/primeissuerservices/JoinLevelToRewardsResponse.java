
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
 *         &lt;element name="JoinLevelToRewardsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}JoinLevelToRewardsResponse" minOccurs="0"/>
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
    "joinLevelToRewardsResult"
})
@XmlRootElement(name = "JoinLevelToRewardsResponse")
public class JoinLevelToRewardsResponse {

    @XmlElement(name = "JoinLevelToRewardsResult")
    protected JoinLevelToRewardsResponse2 joinLevelToRewardsResult;

    /**
     * Gets the value of the joinLevelToRewardsResult property.
     * 
     * @return
     *     possible object is
     *     {@link JoinLevelToRewardsResponse2 }
     *     
     */
    public JoinLevelToRewardsResponse2 getJoinLevelToRewardsResult() {
        return joinLevelToRewardsResult;
    }

    /**
     * Sets the value of the joinLevelToRewardsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link JoinLevelToRewardsResponse2 }
     *     
     */
    public void setJoinLevelToRewardsResult(JoinLevelToRewardsResponse2 value) {
        this.joinLevelToRewardsResult = value;
    }

}
