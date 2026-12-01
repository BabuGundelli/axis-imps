
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LevelInformation complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="LevelInformation">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Data" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LevelDataEntity" minOccurs="0"/>
 *         &lt;element name="RiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalRiskDomainDetails" minOccurs="0"/>
 *         &lt;element name="FinancialDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LevelFinancialData" minOccurs="0"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAddressDetails" minOccurs="0"/>
 *         &lt;element name="Owner" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PersonEntity" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LevelInformation", propOrder = {
    "data",
    "riskDomain",
    "financialDetails",
    "extensions",
    "addresses",
    "owner"
})
public class LevelInformation {

    @XmlElement(name = "Data")
    protected LevelDataEntity data;
    @XmlElement(name = "RiskDomain")
    protected AdditionalRiskDomainDetails riskDomain;
    @XmlElement(name = "FinancialDetails")
    protected LevelFinancialData financialDetails;
    @XmlElement(name = "Extensions")
    protected ArrayOfExtensionField extensions;
    @XmlElement(name = "Addresses")
    protected ArrayOfAdditionalAddressDetails addresses;
    @XmlElement(name = "Owner")
    protected PersonEntity owner;

    /**
     * Gets the value of the data property.
     * 
     * @return
     *     possible object is
     *     {@link LevelDataEntity }
     *     
     */
    public LevelDataEntity getData() {
        return data;
    }

    /**
     * Sets the value of the data property.
     * 
     * @param value
     *     allowed object is
     *     {@link LevelDataEntity }
     *     
     */
    public void setData(LevelDataEntity value) {
        this.data = value;
    }

    /**
     * Gets the value of the riskDomain property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalRiskDomainDetails }
     *     
     */
    public AdditionalRiskDomainDetails getRiskDomain() {
        return riskDomain;
    }

    /**
     * Sets the value of the riskDomain property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalRiskDomainDetails }
     *     
     */
    public void setRiskDomain(AdditionalRiskDomainDetails value) {
        this.riskDomain = value;
    }

    /**
     * Gets the value of the financialDetails property.
     * 
     * @return
     *     possible object is
     *     {@link LevelFinancialData }
     *     
     */
    public LevelFinancialData getFinancialDetails() {
        return financialDetails;
    }

    /**
     * Sets the value of the financialDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link LevelFinancialData }
     *     
     */
    public void setFinancialDetails(LevelFinancialData value) {
        this.financialDetails = value;
    }

    /**
     * Gets the value of the extensions property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public ArrayOfExtensionField getExtensions() {
        return extensions;
    }

    /**
     * Sets the value of the extensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public void setExtensions(ArrayOfExtensionField value) {
        this.extensions = value;
    }

    /**
     * Gets the value of the addresses property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalAddressDetails }
     *     
     */
    public ArrayOfAdditionalAddressDetails getAddresses() {
        return addresses;
    }

    /**
     * Sets the value of the addresses property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalAddressDetails }
     *     
     */
    public void setAddresses(ArrayOfAdditionalAddressDetails value) {
        this.addresses = value;
    }

    /**
     * Gets the value of the owner property.
     * 
     * @return
     *     possible object is
     *     {@link PersonEntity }
     *     
     */
    public PersonEntity getOwner() {
        return owner;
    }

    /**
     * Sets the value of the owner property.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonEntity }
     *     
     */
    public void setOwner(PersonEntity value) {
        this.owner = value;
    }

}
