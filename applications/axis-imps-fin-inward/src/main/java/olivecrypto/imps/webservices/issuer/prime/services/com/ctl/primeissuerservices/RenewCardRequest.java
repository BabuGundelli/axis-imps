
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RenewCardRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RenewCardRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RenewDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="LogAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NewEmbossingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfService" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="NewCardIssueInstant" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RenewCardRequest", propOrder = {
    "number",
    "renewDate",
    "cardSerno",
    "logAction",
    "newEmbossingName",
    "serviceList",
    "dataVersion",
    "newCardIssueInstant"
})
public class RenewCardRequest
    extends APIArguments
{

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "RenewDate")
    protected String renewDate;
    @XmlElement(name = "CardSerno")
    protected long cardSerno;
    @XmlElement(name = "LogAction")
    protected String logAction;
    @XmlElement(name = "NewEmbossingName")
    protected String newEmbossingName;
    @XmlElement(name = "ServiceList")
    protected ArrayOfService serviceList;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "NewCardIssueInstant")
    protected boolean newCardIssueInstant;

    /**
     * Gets the value of the number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the value of the number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumber(String value) {
        this.number = value;
    }

    /**
     * Gets the value of the renewDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRenewDate() {
        return renewDate;
    }

    /**
     * Sets the value of the renewDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRenewDate(String value) {
        this.renewDate = value;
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
     * Gets the value of the logAction property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogAction() {
        return logAction;
    }

    /**
     * Sets the value of the logAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogAction(String value) {
        this.logAction = value;
    }

    /**
     * Gets the value of the newEmbossingName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewEmbossingName() {
        return newEmbossingName;
    }

    /**
     * Sets the value of the newEmbossingName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewEmbossingName(String value) {
        this.newEmbossingName = value;
    }

    /**
     * Gets the value of the serviceList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfService }
     *     
     */
    public ArrayOfService getServiceList() {
        return serviceList;
    }

    /**
     * Sets the value of the serviceList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfService }
     *     
     */
    public void setServiceList(ArrayOfService value) {
        this.serviceList = value;
    }

    /**
     * Gets the value of the dataVersion property.
     * 
     */
    public int getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the value of the dataVersion property.
     * 
     */
    public void setDataVersion(int value) {
        this.dataVersion = value;
    }

    /**
     * Gets the value of the newCardIssueInstant property.
     * 
     */
    public boolean isNewCardIssueInstant() {
        return newCardIssueInstant;
    }

    /**
     * Sets the value of the newCardIssueInstant property.
     * 
     */
    public void setNewCardIssueInstant(boolean value) {
        this.newCardIssueInstant = value;
    }

}
