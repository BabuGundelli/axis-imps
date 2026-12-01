
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AdditionalAgreementDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AdditionalAgreementDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExternalDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceProvider" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Enabled" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="Mandatory" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="Reference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TerminationCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EndUsageDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StopSellingDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MandatoryPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SameEntityMultipleEnrollments" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="DefaultEnrollmentStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Services" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalServiceDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AdditionalAgreementDetails", propOrder = {
    "code",
    "description",
    "externalDescription",
    "serviceProvider",
    "enabled",
    "mandatory",
    "reference",
    "terminationCode",
    "category",
    "startDate",
    "endUsageDate",
    "stopSellingDate",
    "mandatoryPeriod",
    "sameEntityMultipleEnrollments",
    "defaultEnrollmentStatus",
    "services"
})
public class AdditionalAgreementDetails {

    @XmlElement(name = "Code")
    protected String code;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "ExternalDescription")
    protected String externalDescription;
    @XmlElement(name = "ServiceProvider")
    protected String serviceProvider;
    @XmlElement(name = "Enabled")
    protected boolean enabled;
    @XmlElement(name = "Mandatory")
    protected boolean mandatory;
    @XmlElement(name = "Reference")
    protected String reference;
    @XmlElement(name = "TerminationCode")
    protected String terminationCode;
    @XmlElement(name = "Category")
    protected String category;
    @XmlElement(name = "StartDate")
    protected String startDate;
    @XmlElement(name = "EndUsageDate")
    protected String endUsageDate;
    @XmlElement(name = "StopSellingDate")
    protected String stopSellingDate;
    @XmlElement(name = "MandatoryPeriod")
    protected String mandatoryPeriod;
    @XmlElement(name = "SameEntityMultipleEnrollments")
    protected boolean sameEntityMultipleEnrollments;
    @XmlElement(name = "DefaultEnrollmentStatus")
    protected String defaultEnrollmentStatus;
    @XmlElement(name = "Services")
    protected ArrayOfAdditionalServiceDetails services;

    /**
     * Gets the value of the code property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the value of the code property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCode(String value) {
        this.code = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the externalDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalDescription() {
        return externalDescription;
    }

    /**
     * Sets the value of the externalDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalDescription(String value) {
        this.externalDescription = value;
    }

    /**
     * Gets the value of the serviceProvider property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServiceProvider() {
        return serviceProvider;
    }

    /**
     * Sets the value of the serviceProvider property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServiceProvider(String value) {
        this.serviceProvider = value;
    }

    /**
     * Gets the value of the enabled property.
     * 
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Sets the value of the enabled property.
     * 
     */
    public void setEnabled(boolean value) {
        this.enabled = value;
    }

    /**
     * Gets the value of the mandatory property.
     * 
     */
    public boolean isMandatory() {
        return mandatory;
    }

    /**
     * Sets the value of the mandatory property.
     * 
     */
    public void setMandatory(boolean value) {
        this.mandatory = value;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReference(String value) {
        this.reference = value;
    }

    /**
     * Gets the value of the terminationCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTerminationCode() {
        return terminationCode;
    }

    /**
     * Sets the value of the terminationCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTerminationCode(String value) {
        this.terminationCode = value;
    }

    /**
     * Gets the value of the category property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the value of the category property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCategory(String value) {
        this.category = value;
    }

    /**
     * Gets the value of the startDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Sets the value of the startDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStartDate(String value) {
        this.startDate = value;
    }

    /**
     * Gets the value of the endUsageDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndUsageDate() {
        return endUsageDate;
    }

    /**
     * Sets the value of the endUsageDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndUsageDate(String value) {
        this.endUsageDate = value;
    }

    /**
     * Gets the value of the stopSellingDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStopSellingDate() {
        return stopSellingDate;
    }

    /**
     * Sets the value of the stopSellingDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStopSellingDate(String value) {
        this.stopSellingDate = value;
    }

    /**
     * Gets the value of the mandatoryPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMandatoryPeriod() {
        return mandatoryPeriod;
    }

    /**
     * Sets the value of the mandatoryPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMandatoryPeriod(String value) {
        this.mandatoryPeriod = value;
    }

    /**
     * Gets the value of the sameEntityMultipleEnrollments property.
     * 
     */
    public boolean isSameEntityMultipleEnrollments() {
        return sameEntityMultipleEnrollments;
    }

    /**
     * Sets the value of the sameEntityMultipleEnrollments property.
     * 
     */
    public void setSameEntityMultipleEnrollments(boolean value) {
        this.sameEntityMultipleEnrollments = value;
    }

    /**
     * Gets the value of the defaultEnrollmentStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDefaultEnrollmentStatus() {
        return defaultEnrollmentStatus;
    }

    /**
     * Sets the value of the defaultEnrollmentStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDefaultEnrollmentStatus(String value) {
        this.defaultEnrollmentStatus = value;
    }

    /**
     * Gets the value of the services property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalServiceDetails }
     *     
     */
    public ArrayOfAdditionalServiceDetails getServices() {
        return services;
    }

    /**
     * Sets the value of the services property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalServiceDetails }
     *     
     */
    public void setServices(ArrayOfAdditionalServiceDetails value) {
        this.services = value;
    }

}
