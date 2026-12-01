
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PendingToClose complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PendingToClose">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="MTPAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MTPPercentage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MTPCombination" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PendingToCloseStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CloseStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OnMainCardExpiration" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="AccountStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DirectDebitEnabled" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="WishToPayAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="WishToPayPercentage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="WishToPayCombination" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PendingToClose", propOrder = {
    "mtpAmount",
    "mtpPercentage",
    "mtpCombination",
    "pendingToCloseStatus",
    "closeStatus",
    "onMainCardExpiration",
    "accountStatus",
    "directDebitEnabled",
    "wishToPayAmount",
    "wishToPayPercentage",
    "wishToPayCombination"
})
public class PendingToClose {

    @XmlElement(name = "MTPAmount")
    protected String mtpAmount;
    @XmlElement(name = "MTPPercentage")
    protected String mtpPercentage;
    @XmlElement(name = "MTPCombination")
    protected String mtpCombination;
    @XmlElement(name = "PendingToCloseStatus")
    protected String pendingToCloseStatus;
    @XmlElement(name = "CloseStatus")
    protected String closeStatus;
    @XmlElement(name = "OnMainCardExpiration")
    protected boolean onMainCardExpiration;
    @XmlElement(name = "AccountStatus")
    protected String accountStatus;
    @XmlElement(name = "DirectDebitEnabled")
    protected String directDebitEnabled;
    @XmlElement(name = "WishToPayAmount")
    protected String wishToPayAmount;
    @XmlElement(name = "WishToPayPercentage")
    protected String wishToPayPercentage;
    @XmlElement(name = "WishToPayCombination")
    protected String wishToPayCombination;

    /**
     * Gets the value of the mtpAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMTPAmount() {
        return mtpAmount;
    }

    /**
     * Sets the value of the mtpAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMTPAmount(String value) {
        this.mtpAmount = value;
    }

    /**
     * Gets the value of the mtpPercentage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMTPPercentage() {
        return mtpPercentage;
    }

    /**
     * Sets the value of the mtpPercentage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMTPPercentage(String value) {
        this.mtpPercentage = value;
    }

    /**
     * Gets the value of the mtpCombination property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMTPCombination() {
        return mtpCombination;
    }

    /**
     * Sets the value of the mtpCombination property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMTPCombination(String value) {
        this.mtpCombination = value;
    }

    /**
     * Gets the value of the pendingToCloseStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPendingToCloseStatus() {
        return pendingToCloseStatus;
    }

    /**
     * Sets the value of the pendingToCloseStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPendingToCloseStatus(String value) {
        this.pendingToCloseStatus = value;
    }

    /**
     * Gets the value of the closeStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCloseStatus() {
        return closeStatus;
    }

    /**
     * Sets the value of the closeStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCloseStatus(String value) {
        this.closeStatus = value;
    }

    /**
     * Gets the value of the onMainCardExpiration property.
     * 
     */
    public boolean isOnMainCardExpiration() {
        return onMainCardExpiration;
    }

    /**
     * Sets the value of the onMainCardExpiration property.
     * 
     */
    public void setOnMainCardExpiration(boolean value) {
        this.onMainCardExpiration = value;
    }

    /**
     * Gets the value of the accountStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountStatus() {
        return accountStatus;
    }

    /**
     * Sets the value of the accountStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountStatus(String value) {
        this.accountStatus = value;
    }

    /**
     * Gets the value of the directDebitEnabled property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirectDebitEnabled() {
        return directDebitEnabled;
    }

    /**
     * Sets the value of the directDebitEnabled property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirectDebitEnabled(String value) {
        this.directDebitEnabled = value;
    }

    /**
     * Gets the value of the wishToPayAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWishToPayAmount() {
        return wishToPayAmount;
    }

    /**
     * Sets the value of the wishToPayAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWishToPayAmount(String value) {
        this.wishToPayAmount = value;
    }

    /**
     * Gets the value of the wishToPayPercentage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWishToPayPercentage() {
        return wishToPayPercentage;
    }

    /**
     * Sets the value of the wishToPayPercentage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWishToPayPercentage(String value) {
        this.wishToPayPercentage = value;
    }

    /**
     * Gets the value of the wishToPayCombination property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWishToPayCombination() {
        return wishToPayCombination;
    }

    /**
     * Sets the value of the wishToPayCombination property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWishToPayCombination(String value) {
        this.wishToPayCombination = value;
    }

}
