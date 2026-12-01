
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Data" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountDataEntity" minOccurs="0"/>
 *         &lt;element name="Statement" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementEntity" minOccurs="0"/>
 *         &lt;element name="Overdue" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}OverdueEntity" minOccurs="0"/>
 *         &lt;element name="Payment" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PaymentEntity" minOccurs="0"/>
 *         &lt;element name="Rewards" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RewardsEntity" minOccurs="0"/>
 *         &lt;element name="People" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfPersonEntity" minOccurs="0"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Extensions" minOccurs="0"/>
 *         &lt;element name="Card" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardEntity" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="Routing" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAccountRouting" minOccurs="0"/>
 *         &lt;element name="Fees" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFeeOverrideData" minOccurs="0"/>
 *         &lt;element name="RiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalRiskDomainDetails" minOccurs="0"/>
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
@XmlType(name = "AccountEntity", propOrder = {
    "number",
    "accountSerno",
    "data",
    "statement",
    "overdue",
    "payment",
    "rewards",
    "people",
    "extensions",
    "card",
    "routing",
    "fees",
    "riskDomain",
    "addresses"
})
public class AccountEntity {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "AccountSerno")
    protected String accountSerno;
    @XmlElement(name = "Data")
    protected AccountDataEntity data;
    @XmlElement(name = "Statement")
    protected StatementEntity statement;
    @XmlElement(name = "Overdue")
    protected OverdueEntity overdue;
    @XmlElement(name = "Payment")
    protected PaymentEntity payment;
    @XmlElement(name = "Rewards")
    protected RewardsEntity rewards;
    @XmlElement(name = "People")
    protected ArrayOfPersonEntity people;
    @XmlElement(name = "Extensions")
    protected Extensions extensions;
    @XmlElement(name = "Card")
    protected List<CardEntity> card;
    @XmlElement(name = "Routing")
    protected ArrayOfAccountRouting routing;
    @XmlElement(name = "Fees")
    protected ArrayOfFeeOverrideData fees;
    @XmlElement(name = "RiskDomain")
    protected AdditionalRiskDomainDetails riskDomain;
    @XmlElement(name = "Addresses")
    protected ArrayOfAdditionalAddressDetails addresses;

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
     * Gets the value of the accountSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountSerno() {
        return accountSerno;
    }

    /**
     * Sets the value of the accountSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountSerno(String value) {
        this.accountSerno = value;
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
     * Gets the value of the statement property.
     * 
     * @return
     *     possible object is
     *     {@link StatementEntity }
     *     
     */
    public StatementEntity getStatement() {
        return statement;
    }

    /**
     * Sets the value of the statement property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementEntity }
     *     
     */
    public void setStatement(StatementEntity value) {
        this.statement = value;
    }

    /**
     * Gets the value of the overdue property.
     * 
     * @return
     *     possible object is
     *     {@link OverdueEntity }
     *     
     */
    public OverdueEntity getOverdue() {
        return overdue;
    }

    /**
     * Sets the value of the overdue property.
     * 
     * @param value
     *     allowed object is
     *     {@link OverdueEntity }
     *     
     */
    public void setOverdue(OverdueEntity value) {
        this.overdue = value;
    }

    /**
     * Gets the value of the payment property.
     * 
     * @return
     *     possible object is
     *     {@link PaymentEntity }
     *     
     */
    public PaymentEntity getPayment() {
        return payment;
    }

    /**
     * Sets the value of the payment property.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentEntity }
     *     
     */
    public void setPayment(PaymentEntity value) {
        this.payment = value;
    }

    /**
     * Gets the value of the rewards property.
     * 
     * @return
     *     possible object is
     *     {@link RewardsEntity }
     *     
     */
    public RewardsEntity getRewards() {
        return rewards;
    }

    /**
     * Sets the value of the rewards property.
     * 
     * @param value
     *     allowed object is
     *     {@link RewardsEntity }
     *     
     */
    public void setRewards(RewardsEntity value) {
        this.rewards = value;
    }

    /**
     * Gets the value of the people property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfPersonEntity }
     *     
     */
    public ArrayOfPersonEntity getPeople() {
        return people;
    }

    /**
     * Sets the value of the people property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfPersonEntity }
     *     
     */
    public void setPeople(ArrayOfPersonEntity value) {
        this.people = value;
    }

    /**
     * Gets the value of the extensions property.
     * 
     * @return
     *     possible object is
     *     {@link Extensions }
     *     
     */
    public Extensions getExtensions() {
        return extensions;
    }

    /**
     * Sets the value of the extensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link Extensions }
     *     
     */
    public void setExtensions(Extensions value) {
        this.extensions = value;
    }

    /**
     * Gets the value of the card property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the card property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCard().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CardEntity }
     * 
     * 
     */
    public List<CardEntity> getCard() {
        if (card == null) {
            card = new ArrayList<CardEntity>();
        }
        return this.card;
    }

    /**
     * Gets the value of the routing property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAccountRouting }
     *     
     */
    public ArrayOfAccountRouting getRouting() {
        return routing;
    }

    /**
     * Sets the value of the routing property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAccountRouting }
     *     
     */
    public void setRouting(ArrayOfAccountRouting value) {
        this.routing = value;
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

}
