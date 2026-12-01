
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityListResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="EntityListResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="Level" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LevelInfo" minOccurs="0"/>
 *         &lt;element name="Customer" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CustomerInfo" minOccurs="0"/>
 *         &lt;element name="Account" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountInfo" minOccurs="0"/>
 *         &lt;element name="LevelList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfLevelInformation" minOccurs="0"/>
 *         &lt;element name="AccountList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAccountInformation" minOccurs="0"/>
 *         &lt;element name="CardList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfCardInformation" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntityListResponse", propOrder = {
    "level",
    "customer",
    "account",
    "levelList",
    "accountList",
    "cardList"
})
public class EntityListResponse2
    extends APIResponse
{

    @XmlElement(name = "Level")
    protected LevelInfo level;
    @XmlElement(name = "Customer")
    protected CustomerInfo customer;
    @XmlElement(name = "Account")
    protected AccountInfo account;
    @XmlElement(name = "LevelList")
    protected ArrayOfLevelInformation levelList;
    @XmlElement(name = "AccountList")
    protected ArrayOfAccountInformation accountList;
    @XmlElement(name = "CardList")
    protected ArrayOfCardInformation cardList;

    /**
     * Gets the value of the level property.
     * 
     * @return
     *     possible object is
     *     {@link LevelInfo }
     *     
     */
    public LevelInfo getLevel() {
        return level;
    }

    /**
     * Sets the value of the level property.
     * 
     * @param value
     *     allowed object is
     *     {@link LevelInfo }
     *     
     */
    public void setLevel(LevelInfo value) {
        this.level = value;
    }

    /**
     * Gets the value of the customer property.
     * 
     * @return
     *     possible object is
     *     {@link CustomerInfo }
     *     
     */
    public CustomerInfo getCustomer() {
        return customer;
    }

    /**
     * Sets the value of the customer property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustomerInfo }
     *     
     */
    public void setCustomer(CustomerInfo value) {
        this.customer = value;
    }

    /**
     * Gets the value of the account property.
     * 
     * @return
     *     possible object is
     *     {@link AccountInfo }
     *     
     */
    public AccountInfo getAccount() {
        return account;
    }

    /**
     * Sets the value of the account property.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountInfo }
     *     
     */
    public void setAccount(AccountInfo value) {
        this.account = value;
    }

    /**
     * Gets the value of the levelList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfLevelInformation }
     *     
     */
    public ArrayOfLevelInformation getLevelList() {
        return levelList;
    }

    /**
     * Sets the value of the levelList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfLevelInformation }
     *     
     */
    public void setLevelList(ArrayOfLevelInformation value) {
        this.levelList = value;
    }

    /**
     * Gets the value of the accountList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAccountInformation }
     *     
     */
    public ArrayOfAccountInformation getAccountList() {
        return accountList;
    }

    /**
     * Sets the value of the accountList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAccountInformation }
     *     
     */
    public void setAccountList(ArrayOfAccountInformation value) {
        this.accountList = value;
    }

    /**
     * Gets the value of the cardList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCardInformation }
     *     
     */
    public ArrayOfCardInformation getCardList() {
        return cardList;
    }

    /**
     * Sets the value of the cardList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCardInformation }
     *     
     */
    public void setCardList(ArrayOfCardInformation value) {
        this.cardList = value;
    }

}
