
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CustomerAlertsInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CustomerAlertsInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="AlertProfileShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerAlertList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfCustomerAlert" minOccurs="0"/>
 *         &lt;element name="NotificationList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfNotification" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CustomerAlertsInquiryResponse", propOrder = {
    "alertProfileShortCode",
    "customerAlertList",
    "notificationList"
})
public class CustomerAlertsInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "AlertProfileShortCode")
    protected String alertProfileShortCode;
    @XmlElement(name = "CustomerAlertList")
    protected ArrayOfCustomerAlert customerAlertList;
    @XmlElement(name = "NotificationList")
    protected ArrayOfNotification notificationList;

    /**
     * Gets the value of the alertProfileShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAlertProfileShortCode() {
        return alertProfileShortCode;
    }

    /**
     * Sets the value of the alertProfileShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAlertProfileShortCode(String value) {
        this.alertProfileShortCode = value;
    }

    /**
     * Gets the value of the customerAlertList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCustomerAlert }
     *     
     */
    public ArrayOfCustomerAlert getCustomerAlertList() {
        return customerAlertList;
    }

    /**
     * Sets the value of the customerAlertList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCustomerAlert }
     *     
     */
    public void setCustomerAlertList(ArrayOfCustomerAlert value) {
        this.customerAlertList = value;
    }

    /**
     * Gets the value of the notificationList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfNotification }
     *     
     */
    public ArrayOfNotification getNotificationList() {
        return notificationList;
    }

    /**
     * Sets the value of the notificationList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfNotification }
     *     
     */
    public void setNotificationList(ArrayOfNotification value) {
        this.notificationList = value;
    }

}
