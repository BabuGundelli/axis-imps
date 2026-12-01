
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AdditionalPersonDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AdditionalPersonDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PersonData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalPersonEntity" minOccurs="0"/>
 *         &lt;element name="Memos" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfMemoDetails" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAddressDetails" minOccurs="0"/>
 *         &lt;element name="AdditionalAgreements" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAgreementDetails" minOccurs="0"/>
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
@XmlType(name = "AdditionalPersonDetails", propOrder = {
    "personData",
    "memos",
    "addresses",
    "additionalAgreements",
    "dataVersion"
})
public class AdditionalPersonDetails {

    @XmlElement(name = "PersonData")
    protected AdditionalPersonEntity personData;
    @XmlElement(name = "Memos")
    protected ArrayOfMemoDetails memos;
    @XmlElement(name = "Addresses")
    protected ArrayOfAdditionalAddressDetails addresses;
    @XmlElement(name = "AdditionalAgreements")
    protected ArrayOfAgreementDetails additionalAgreements;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;

    /**
     * Gets the value of the personData property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalPersonEntity }
     *     
     */
    public AdditionalPersonEntity getPersonData() {
        return personData;
    }

    /**
     * Sets the value of the personData property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalPersonEntity }
     *     
     */
    public void setPersonData(AdditionalPersonEntity value) {
        this.personData = value;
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
