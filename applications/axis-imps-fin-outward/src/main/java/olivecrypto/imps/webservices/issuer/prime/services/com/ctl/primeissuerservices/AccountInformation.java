
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountInformation complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountInformation">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Serno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Data" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountDataEntity" minOccurs="0"/>
 *         &lt;element name="Fees" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFeeOverrideData" minOccurs="0"/>
 *         &lt;element name="Owner" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PersonEntity" minOccurs="0"/>
 *         &lt;element name="RiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalRiskDomainDetails" minOccurs="0"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAddressDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountInformation", propOrder = {
    "serno",
    "number",
    "data",
    "fees",
    "owner",
    "riskDomain",
    "extensions",
    "addresses"
})
public class AccountInformation {

    @XmlElement(name = "Serno")
    protected long serno;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "Data")
    protected AccountDataEntity data;
    @XmlElement(name = "Fees")
    protected ArrayOfFeeOverrideData fees;
    @XmlElement(name = "Owner")
    protected PersonEntity owner;
    @XmlElement(name = "RiskDomain")
    protected AdditionalRiskDomainDetails riskDomain;
    @XmlElement(name = "Extensions")
    protected ArrayOfExtensionField extensions;
    @XmlElement(name = "Addresses")
    protected ArrayOfAdditionalAddressDetails addresses;

    /**
     * Gets the value of the serno property.
     * 
     */
    public long getSerno() {
        return serno;
    }

    /**
     * Sets the value of the serno property.
     * 
     */
    public void setSerno(long value) {
        this.serno = value;
    }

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
     * Gets the value of the data property.
     * 
     * @return
     *     possible object is
     *     {@link AccountDataEntity }
     *     
     */
    public AccountDataEntity getData() {
        return data;
    }

    /**
     * Sets the value of the data property.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountDataEntity }
     *     
     */
    public void setData(AccountDataEntity value) {
        this.data = value;
    }

    /**
     * Gets the value of the fees property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFeeOverrideData }
     *     
     */
    public ArrayOfFeeOverrideData getFees() {
        return fees;
    }

    /**
     * Sets the value of the fees property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFeeOverrideData }
     *     
     */
    public void setFees(ArrayOfFeeOverrideData value) {
        this.fees = value;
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

}
