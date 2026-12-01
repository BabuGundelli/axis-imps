
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Activities complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Activities">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ChangeCardStatus" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ChangeCardStatusActivity" minOccurs="0"/>
 *         &lt;element name="GetCardInformation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Activities", propOrder = {
    "changeCardStatus",
    "getCardInformation"
})
public class Activities {

    @XmlElement(name = "ChangeCardStatus")
    protected ChangeCardStatusActivity changeCardStatus;
    @XmlElement(name = "GetCardInformation")
    protected boolean getCardInformation;

    /**
     * Gets the value of the changeCardStatus property.
     * 
     * @return
     *     possible object is
     *     {@link ChangeCardStatusActivity }
     *     
     */
    public ChangeCardStatusActivity getChangeCardStatus() {
        return changeCardStatus;
    }

    /**
     * Sets the value of the changeCardStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link ChangeCardStatusActivity }
     *     
     */
    public void setChangeCardStatus(ChangeCardStatusActivity value) {
        this.changeCardStatus = value;
    }

    /**
     * Gets the value of the getCardInformation property.
     * 
     */
    public boolean isGetCardInformation() {
        return getCardInformation;
    }

    /**
     * Sets the value of the getCardInformation property.
     * 
     */
    public void setGetCardInformation(boolean value) {
        this.getCardInformation = value;
    }

}
