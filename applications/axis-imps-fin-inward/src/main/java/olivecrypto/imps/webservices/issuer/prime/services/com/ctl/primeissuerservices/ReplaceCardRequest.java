
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ReplaceCardRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ReplaceCardRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="OldCardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OldCardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="NewCardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OldStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NewStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BlockDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RenewDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NewEmbossingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LogAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfService" minOccurs="0"/>
 *         &lt;element name="ReplaceWithExisting" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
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
@XmlType(name = "ReplaceCardRequest", propOrder = {
    "oldCardNumber",
    "oldCardSerno",
    "newCardNumber",
    "oldStatus",
    "newStatus",
    "blockDate",
    "renewDate",
    "newEmbossingName",
    "logAction",
    "serviceList",
    "replaceWithExisting",
    "dataVersion",
    "newCardIssueInstant"
})
public class ReplaceCardRequest
    extends APIArguments
{

    @XmlElement(name = "OldCardNumber")
    protected String oldCardNumber;
    @XmlElement(name = "OldCardSerno")
    protected long oldCardSerno;
    @XmlElement(name = "NewCardNumber")
    protected String newCardNumber;
    @XmlElement(name = "OldStatus")
    protected String oldStatus;
    @XmlElement(name = "NewStatus")
    protected String newStatus;
    @XmlElement(name = "BlockDate")
    protected String blockDate;
    @XmlElement(name = "RenewDate")
    protected String renewDate;
    @XmlElement(name = "NewEmbossingName")
    protected String newEmbossingName;
    @XmlElement(name = "LogAction")
    protected String logAction;
    @XmlElement(name = "ServiceList")
    protected ArrayOfService serviceList;
    @XmlElement(name = "ReplaceWithExisting")
    protected boolean replaceWithExisting;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "NewCardIssueInstant")
    protected boolean newCardIssueInstant;

    /**
     * Gets the value of the oldCardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldCardNumber() {
        return oldCardNumber;
    }

    /**
     * Sets the value of the oldCardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldCardNumber(String value) {
        this.oldCardNumber = value;
    }

    /**
     * Gets the value of the oldCardSerno property.
     * 
     */
    public long getOldCardSerno() {
        return oldCardSerno;
    }

    /**
     * Sets the value of the oldCardSerno property.
     * 
     */
    public void setOldCardSerno(long value) {
        this.oldCardSerno = value;
    }

    /**
     * Gets the value of the newCardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewCardNumber() {
        return newCardNumber;
    }

    /**
     * Sets the value of the newCardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewCardNumber(String value) {
        this.newCardNumber = value;
    }

    /**
     * Gets the value of the oldStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldStatus() {
        return oldStatus;
    }

    /**
     * Sets the value of the oldStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldStatus(String value) {
        this.oldStatus = value;
    }

    /**
     * Gets the value of the newStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewStatus() {
        return newStatus;
    }

    /**
     * Sets the value of the newStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewStatus(String value) {
        this.newStatus = value;
    }

    /**
     * Gets the value of the blockDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBlockDate() {
        return blockDate;
    }

    /**
     * Sets the value of the blockDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBlockDate(String value) {
        this.blockDate = value;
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
     * Gets the value of the replaceWithExisting property.
     * 
     */
    public boolean isReplaceWithExisting() {
        return replaceWithExisting;
    }

    /**
     * Sets the value of the replaceWithExisting property.
     * 
     */
    public void setReplaceWithExisting(boolean value) {
        this.replaceWithExisting = value;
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
