
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import olivecrypto.imps.services.com.ctl.UpdateMessage;


/**
 * <p>Java class for GeneratedNumbersEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GeneratedNumbersEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EntityUpdates" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AccountSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="CardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="ElementType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RespID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ParentLevelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="UpdateMessageList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="UpdateMessage" type="{CTL.COM.Services}UpdateMessage" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GeneratedNumbersEntity", propOrder = {
    "customerNumber",
    "accountNumber",
    "cardNumber",
    "entityUpdates",
    "customerSerno",
    "accountSerno",
    "cardSerno",
    "elementType",
    "respID",
    "parentLevelID",
    "levelID",
    "updateMessageList"
})
public class GeneratedNumbersEntity {

    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "AccountNumber")
    protected String accountNumber;
    @XmlElement(name = "CardNumber")
    protected String cardNumber;
    @XmlElement(name = "EntityUpdates")
    protected String entityUpdates;
    @XmlElement(name = "CustomerSerno")
    protected long customerSerno;
    @XmlElement(name = "AccountSerno")
    protected long accountSerno;
    @XmlElement(name = "CardSerno")
    protected long cardSerno;
    @XmlElement(name = "ElementType")
    protected String elementType;
    @XmlElement(name = "RespID")
    protected String respID;
    @XmlElement(name = "ParentLevelID")
    protected String parentLevelID;
    @XmlElement(name = "LevelID")
    protected String levelID;
    @XmlElement(name = "UpdateMessageList")
    protected GeneratedNumbersEntity.UpdateMessageList updateMessageList;

    /**
     * Gets the value of the customerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Sets the value of the customerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerNumber(String value) {
        this.customerNumber = value;
    }

    /**
     * Gets the value of the accountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Sets the value of the accountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountNumber(String value) {
        this.accountNumber = value;
    }

    /**
     * Gets the value of the cardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * Sets the value of the cardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardNumber(String value) {
        this.cardNumber = value;
    }

    /**
     * Gets the value of the entityUpdates property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityUpdates() {
        return entityUpdates;
    }

    /**
     * Sets the value of the entityUpdates property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityUpdates(String value) {
        this.entityUpdates = value;
    }

    /**
     * Gets the value of the customerSerno property.
     * 
     */
    public long getCustomerSerno() {
        return customerSerno;
    }

    /**
     * Sets the value of the customerSerno property.
     * 
     */
    public void setCustomerSerno(long value) {
        this.customerSerno = value;
    }

    /**
     * Gets the value of the accountSerno property.
     * 
     */
    public long getAccountSerno() {
        return accountSerno;
    }

    /**
     * Sets the value of the accountSerno property.
     * 
     */
    public void setAccountSerno(long value) {
        this.accountSerno = value;
    }

    /**
     * Gets the value of the cardSerno property.
     * 
     */
    public long getCardSerno() {
        return cardSerno;
    }

    /**
     * Sets the value of the cardSerno property.
     * 
     */
    public void setCardSerno(long value) {
        this.cardSerno = value;
    }

    /**
     * Gets the value of the elementType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getElementType() {
        return elementType;
    }

    /**
     * Sets the value of the elementType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setElementType(String value) {
        this.elementType = value;
    }

    /**
     * Gets the value of the respID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRespID() {
        return respID;
    }

    /**
     * Sets the value of the respID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRespID(String value) {
        this.respID = value;
    }

    /**
     * Gets the value of the parentLevelID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentLevelID() {
        return parentLevelID;
    }

    /**
     * Sets the value of the parentLevelID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentLevelID(String value) {
        this.parentLevelID = value;
    }

    /**
     * Gets the value of the levelID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLevelID() {
        return levelID;
    }

    /**
     * Sets the value of the levelID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLevelID(String value) {
        this.levelID = value;
    }

    /**
     * Gets the value of the updateMessageList property.
     * 
     * @return
     *     possible object is
     *     {@link GeneratedNumbersEntity.UpdateMessageList }
     *     
     */
    public GeneratedNumbersEntity.UpdateMessageList getUpdateMessageList() {
        return updateMessageList;
    }

    /**
     * Sets the value of the updateMessageList property.
     * 
     * @param value
     *     allowed object is
     *     {@link GeneratedNumbersEntity.UpdateMessageList }
     *     
     */
    public void setUpdateMessageList(GeneratedNumbersEntity.UpdateMessageList value) {
        this.updateMessageList = value;
    }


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
     *         &lt;element name="UpdateMessage" type="{CTL.COM.Services}UpdateMessage" maxOccurs="unbounded" minOccurs="0"/>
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
        "updateMessage"
    })
    public static class UpdateMessageList {

        @XmlElement(name = "UpdateMessage", nillable = true)
        protected List<UpdateMessage> updateMessage;

        /**
         * Gets the value of the updateMessage property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the updateMessage property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUpdateMessage().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link UpdateMessage }
         * 
         * 
         */
        public List<UpdateMessage> getUpdateMessage() {
            if (updateMessage == null) {
                updateMessage = new ArrayList<UpdateMessage>();
            }
            return this.updateMessage;
        }

    }

}
