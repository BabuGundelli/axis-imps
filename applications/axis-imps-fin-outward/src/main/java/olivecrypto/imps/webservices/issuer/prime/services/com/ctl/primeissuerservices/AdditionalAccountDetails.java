
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AdditionalAccountDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AdditionalAccountDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Data" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountData" minOccurs="0"/>
 *         &lt;element name="StmtNextDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="GracePeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CutOffGracePeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="StmtBasedDateInd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Memos" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfMemoDetails" minOccurs="0"/>
 *         &lt;element name="Status" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalStatusDetails" minOccurs="0"/>
 *         &lt;element name="Product" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalProductDetails" minOccurs="0"/>
 *         &lt;element name="Profiles" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProfileDetails" minOccurs="0"/>
 *         &lt;element name="RiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalRiskDomainDetails" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAddressDetails" minOccurs="0"/>
 *         &lt;element name="AdditionalAgreements" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAgreementDetails" minOccurs="0"/>
 *         &lt;element name="Cards" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalCardDetails" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="StatementCycling" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementCyclingDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AdditionalAccountDetails", propOrder = {
    "number",
    "data",
    "stmtNextDate",
    "gracePeriod",
    "cutOffGracePeriod",
    "stmtBasedDateInd",
    "memos",
    "status",
    "product",
    "profiles",
    "riskDomain",
    "addresses",
    "additionalAgreements",
    "cards",
    "dataVersion",
    "statementCycling"
})
public class AdditionalAccountDetails {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "Data")
    protected AccountData data;
    @XmlElement(name = "StmtNextDate")
    protected String stmtNextDate;
    @XmlElement(name = "GracePeriod")
    protected int gracePeriod;
    @XmlElement(name = "CutOffGracePeriod")
    protected int cutOffGracePeriod;
    @XmlElement(name = "StmtBasedDateInd")
    protected String stmtBasedDateInd;
    @XmlElement(name = "Memos")
    protected ArrayOfMemoDetails memos;
    @XmlElement(name = "Status")
    protected AdditionalStatusDetails status;
    @XmlElement(name = "Product")
    protected AdditionalProductDetails product;
    @XmlElement(name = "Profiles")
    protected ProfileDetails profiles;
    @XmlElement(name = "RiskDomain")
    protected AdditionalRiskDomainDetails riskDomain;
    @XmlElement(name = "Addresses")
    protected ArrayOfAdditionalAddressDetails addresses;
    @XmlElement(name = "AdditionalAgreements")
    protected ArrayOfAgreementDetails additionalAgreements;
    @XmlElement(name = "Cards")
    protected ArrayOfAdditionalCardDetails cards;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "StatementCycling")
    protected StatementCyclingDetails statementCycling;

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
     *     {@link AccountData }
     *     
     */
    public AccountData getData() {
        return data;
    }

    /**
     * Sets the value of the data property.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountData }
     *     
     */
    public void setData(AccountData value) {
        this.data = value;
    }

    /**
     * Gets the value of the stmtNextDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStmtNextDate() {
        return stmtNextDate;
    }

    /**
     * Sets the value of the stmtNextDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStmtNextDate(String value) {
        this.stmtNextDate = value;
    }

    /**
     * Gets the value of the gracePeriod property.
     * 
     */
    public int getGracePeriod() {
        return gracePeriod;
    }

    /**
     * Sets the value of the gracePeriod property.
     * 
     */
    public void setGracePeriod(int value) {
        this.gracePeriod = value;
    }

    /**
     * Gets the value of the cutOffGracePeriod property.
     * 
     */
    public int getCutOffGracePeriod() {
        return cutOffGracePeriod;
    }

    /**
     * Sets the value of the cutOffGracePeriod property.
     * 
     */
    public void setCutOffGracePeriod(int value) {
        this.cutOffGracePeriod = value;
    }

    /**
     * Gets the value of the stmtBasedDateInd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStmtBasedDateInd() {
        return stmtBasedDateInd;
    }

    /**
     * Sets the value of the stmtBasedDateInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStmtBasedDateInd(String value) {
        this.stmtBasedDateInd = value;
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
     * Gets the value of the cards property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalCardDetails }
     *     
     */
    public ArrayOfAdditionalCardDetails getCards() {
        return cards;
    }

    /**
     * Sets the value of the cards property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalCardDetails }
     *     
     */
    public void setCards(ArrayOfAdditionalCardDetails value) {
        this.cards = value;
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
     * Gets the value of the statementCycling property.
     * 
     * @return
     *     possible object is
     *     {@link StatementCyclingDetails }
     *     
     */
    public StatementCyclingDetails getStatementCycling() {
        return statementCycling;
    }

    /**
     * Sets the value of the statementCycling property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementCyclingDetails }
     *     
     */
    public void setStatementCycling(StatementCyclingDetails value) {
        this.statementCycling = value;
    }

}
