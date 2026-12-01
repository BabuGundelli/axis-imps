
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CustomerAlertsMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CustomerAlertsMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CustomerAlertsMaintenanceReference"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AlertTypeShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AlertMaintenanceAction" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AlertMaintenanceActions"/>
 *         &lt;element name="NewAlertProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ParameterOverrideList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfParameterOverride" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CustomerAlertsMaintenanceRequest", propOrder = {
    "reference",
    "identifier",
    "alertTypeShortCode",
    "alertMaintenanceAction",
    "newAlertProfile",
    "parameterOverrideList"
})
public class CustomerAlertsMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected CustomerAlertsMaintenanceReference reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "AlertTypeShortCode")
    protected String alertTypeShortCode;
    @XmlElement(name = "AlertMaintenanceAction", required = true)
    @XmlSchemaType(name = "string")
    protected AlertMaintenanceActions alertMaintenanceAction;
    @XmlElement(name = "NewAlertProfile")
    protected String newAlertProfile;
    @XmlElement(name = "ParameterOverrideList")
    protected ArrayOfParameterOverride parameterOverrideList;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link CustomerAlertsMaintenanceReference }
     *     
     */
    public CustomerAlertsMaintenanceReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustomerAlertsMaintenanceReference }
     *     
     */
    public void setReference(CustomerAlertsMaintenanceReference value) {
        this.reference = value;
    }

    /**
     * Gets the value of the identifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the value of the identifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentifier(String value) {
        this.identifier = value;
    }

    /**
     * Gets the value of the alertTypeShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAlertTypeShortCode() {
        return alertTypeShortCode;
    }

    /**
     * Sets the value of the alertTypeShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAlertTypeShortCode(String value) {
        this.alertTypeShortCode = value;
    }

    /**
     * Gets the value of the alertMaintenanceAction property.
     * 
     * @return
     *     possible object is
     *     {@link AlertMaintenanceActions }
     *     
     */
    public AlertMaintenanceActions getAlertMaintenanceAction() {
        return alertMaintenanceAction;
    }

    /**
     * Sets the value of the alertMaintenanceAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link AlertMaintenanceActions }
     *     
     */
    public void setAlertMaintenanceAction(AlertMaintenanceActions value) {
        this.alertMaintenanceAction = value;
    }

    /**
     * Gets the value of the newAlertProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewAlertProfile() {
        return newAlertProfile;
    }

    /**
     * Sets the value of the newAlertProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewAlertProfile(String value) {
        this.newAlertProfile = value;
    }

    /**
     * Gets the value of the parameterOverrideList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfParameterOverride }
     *     
     */
    public ArrayOfParameterOverride getParameterOverrideList() {
        return parameterOverrideList;
    }

    /**
     * Sets the value of the parameterOverrideList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfParameterOverride }
     *     
     */
    public void setParameterOverrideList(ArrayOfParameterOverride value) {
        this.parameterOverrideList = value;
    }

}
