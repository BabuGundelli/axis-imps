
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExecutionTrackingResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ExecutionTrackingResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="BusinessOperationStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DateTimeStart" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DateTimeEnd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="UserActivityInformationList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfUserActivityInformationData" minOccurs="0"/>
 *         &lt;element name="AppLogInformationList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAppLogInformationData" minOccurs="0"/>
 *         &lt;element name="OnlineAcquirerLogInformation" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}OnlineAcquirerLogData" minOccurs="0"/>
 *         &lt;element name="OnlineIssuerLogInformation" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}OnlineIssuerLogData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExecutionTrackingResponse", propOrder = {
    "businessOperationStatus",
    "dateTimeStart",
    "dateTimeEnd",
    "userActivityInformationList",
    "appLogInformationList",
    "onlineAcquirerLogInformation",
    "onlineIssuerLogInformation"
})
public class ExecutionTrackingResponse2
    extends APIResponse
{

    @XmlElement(name = "BusinessOperationStatus")
    protected String businessOperationStatus;
    @XmlElement(name = "DateTimeStart")
    protected String dateTimeStart;
    @XmlElement(name = "DateTimeEnd")
    protected String dateTimeEnd;
    @XmlElement(name = "UserActivityInformationList")
    protected ArrayOfUserActivityInformationData userActivityInformationList;
    @XmlElement(name = "AppLogInformationList")
    protected ArrayOfAppLogInformationData appLogInformationList;
    @XmlElement(name = "OnlineAcquirerLogInformation")
    protected OnlineAcquirerLogData onlineAcquirerLogInformation;
    @XmlElement(name = "OnlineIssuerLogInformation")
    protected OnlineIssuerLogData onlineIssuerLogInformation;

    /**
     * Gets the value of the businessOperationStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBusinessOperationStatus() {
        return businessOperationStatus;
    }

    /**
     * Sets the value of the businessOperationStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBusinessOperationStatus(String value) {
        this.businessOperationStatus = value;
    }

    /**
     * Gets the value of the dateTimeStart property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDateTimeStart() {
        return dateTimeStart;
    }

    /**
     * Sets the value of the dateTimeStart property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDateTimeStart(String value) {
        this.dateTimeStart = value;
    }

    /**
     * Gets the value of the dateTimeEnd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDateTimeEnd() {
        return dateTimeEnd;
    }

    /**
     * Sets the value of the dateTimeEnd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDateTimeEnd(String value) {
        this.dateTimeEnd = value;
    }

    /**
     * Gets the value of the userActivityInformationList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfUserActivityInformationData }
     *     
     */
    public ArrayOfUserActivityInformationData getUserActivityInformationList() {
        return userActivityInformationList;
    }

    /**
     * Sets the value of the userActivityInformationList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfUserActivityInformationData }
     *     
     */
    public void setUserActivityInformationList(ArrayOfUserActivityInformationData value) {
        this.userActivityInformationList = value;
    }

    /**
     * Gets the value of the appLogInformationList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAppLogInformationData }
     *     
     */
    public ArrayOfAppLogInformationData getAppLogInformationList() {
        return appLogInformationList;
    }

    /**
     * Sets the value of the appLogInformationList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAppLogInformationData }
     *     
     */
    public void setAppLogInformationList(ArrayOfAppLogInformationData value) {
        this.appLogInformationList = value;
    }

    /**
     * Gets the value of the onlineAcquirerLogInformation property.
     * 
     * @return
     *     possible object is
     *     {@link OnlineAcquirerLogData }
     *     
     */
    public OnlineAcquirerLogData getOnlineAcquirerLogInformation() {
        return onlineAcquirerLogInformation;
    }

    /**
     * Sets the value of the onlineAcquirerLogInformation property.
     * 
     * @param value
     *     allowed object is
     *     {@link OnlineAcquirerLogData }
     *     
     */
    public void setOnlineAcquirerLogInformation(OnlineAcquirerLogData value) {
        this.onlineAcquirerLogInformation = value;
    }

    /**
     * Gets the value of the onlineIssuerLogInformation property.
     * 
     * @return
     *     possible object is
     *     {@link OnlineIssuerLogData }
     *     
     */
    public OnlineIssuerLogData getOnlineIssuerLogInformation() {
        return onlineIssuerLogInformation;
    }

    /**
     * Sets the value of the onlineIssuerLogInformation property.
     * 
     * @param value
     *     allowed object is
     *     {@link OnlineIssuerLogData }
     *     
     */
    public void setOnlineIssuerLogInformation(OnlineIssuerLogData value) {
        this.onlineIssuerLogInformation = value;
    }

}
