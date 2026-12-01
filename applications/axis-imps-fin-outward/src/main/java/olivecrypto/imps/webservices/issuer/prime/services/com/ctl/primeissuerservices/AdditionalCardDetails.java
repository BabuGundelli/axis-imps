
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AdditionalCardDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AdditionalCardDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Serno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Data" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardData" minOccurs="0"/>
 *         &lt;element name="Status" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalStatusDetails" minOccurs="0"/>
 *         &lt;element name="Product" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalProductDetails" minOccurs="0"/>
 *         &lt;element name="Profiles" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProfileDetails" minOccurs="0"/>
 *         &lt;element name="Riskdomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalRiskDomainDetails" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAddressDetails" minOccurs="0"/>
 *         &lt;element name="AdditionalAgreements" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAgreementDetails" minOccurs="0"/>
 *         &lt;element name="Memos" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfMemoDetails" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AdditionalCardDetails", propOrder = {
    "number",
    "serno",
    "data",
    "status",
    "product",
    "profiles",
    "riskdomain",
    "addresses",
    "additionalAgreements",
    "memos",
    "dataVersion"
})
public class AdditionalCardDetails {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "Serno")
    protected long serno;
    @XmlElement(name = "Data")
    protected CardData data;
    @XmlElement(name = "Status")
    protected AdditionalStatusDetails status;
    @XmlElement(name = "Product")
    protected AdditionalProductDetails product;
    @XmlElement(name = "Profiles")
    protected ProfileDetails profiles;
    @XmlElement(name = "Riskdomain")
    protected AdditionalRiskDomainDetails riskdomain;
    @XmlElement(name = "Addresses")
    protected ArrayOfAdditionalAddressDetails addresses;
    @XmlElement(name = "AdditionalAgreements")
    protected ArrayOfAgreementDetails additionalAgreements;
    @XmlElement(name = "Memos")
    protected ArrayOfMemoDetails memos;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;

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
     * Gets the value of the data property.
     * 
     * @return
     *     possible object is
     *     {@link CardData }
     *     
     */
    public CardData getData() {
        return data;
    }

    /**
     * Sets the value of the data property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardData }
     *     
     */
    public void setData(CardData value) {
        this.data = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalStatusDetails }
     *     
     */
    public AdditionalStatusDetails getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalStatusDetails }
     *     
     */
    public void setStatus(AdditionalStatusDetails value) {
        this.status = value;
    }

    /**
     * Gets the value of the product property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalProductDetails }
     *     
     */
    public AdditionalProductDetails getProduct() {
        return product;
    }

    /**
     * Sets the value of the product property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalProductDetails }
     *     
     */
    public void setProduct(AdditionalProductDetails value) {
        this.product = value;
    }

    /**
     * Gets the value of the profiles property.
     * 
     * @return
     *     possible object is
     *     {@link ProfileDetails }
     *     
     */
    public ProfileDetails getProfiles() {
        return profiles;
    }

    /**
     * Sets the value of the profiles property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProfileDetails }
     *     
     */
    public void setProfiles(ProfileDetails value) {
        this.profiles = value;
    }

    /**
     * Gets the value of the riskdomain property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalRiskDomainDetails }
     *     
     */
    public AdditionalRiskDomainDetails getRiskdomain() {
        return riskdomain;
    }

    /**
     * Sets the value of the riskdomain property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalRiskDomainDetails }
     *     
     */
    public void setRiskdomain(AdditionalRiskDomainDetails value) {
        this.riskdomain = value;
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
     * Gets the value of the additionalAgreements property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAgreementDetails }
     *     
     */
    public ArrayOfAgreementDetails getAdditionalAgreements() {
        return additionalAgreements;
    }

    /**
     * Sets the value of the additionalAgreements property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAgreementDetails }
     *     
     */
    public void setAdditionalAgreements(ArrayOfAgreementDetails value) {
        this.additionalAgreements = value;
    }

    /**
     * Gets the value of the memos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfMemoDetails }
     *     
     */
    public ArrayOfMemoDetails getMemos() {
        return memos;
    }

    /**
     * Sets the value of the memos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfMemoDetails }
     *     
     */
    public void setMemos(ArrayOfMemoDetails value) {
        this.memos = value;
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

}
