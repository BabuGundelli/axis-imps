
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RewardAccountInformationData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RewardAccountInformationData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RewardAccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardProfileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Balance" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="RewardAccountSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="LinkedFinancialAccounts" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfLinkedFinancialAccountData" minOccurs="0"/>
 *         &lt;element name="BalanceComponents" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRewardBalanceComponentData" minOccurs="0"/>
 *         &lt;element name="RedeemedGiftDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRedeemedGiftDetailsData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RewardAccountInformationData", propOrder = {
    "rewardAccountNumber",
    "rewardProfileName",
    "balance",
    "rewardAccountSerno",
    "linkedFinancialAccounts",
    "balanceComponents",
    "redeemedGiftDetails"
})
public class RewardAccountInformationData {

    @XmlElement(name = "RewardAccountNumber")
    protected String rewardAccountNumber;
    @XmlElement(name = "RewardProfileName")
    protected String rewardProfileName;
    @XmlElement(name = "Balance", required = true)
    protected NullableDecimal balance;
    @XmlElement(name = "RewardAccountSerno", required = true)
    protected NullableInt64 rewardAccountSerno;
    @XmlElement(name = "LinkedFinancialAccounts")
    protected ArrayOfLinkedFinancialAccountData linkedFinancialAccounts;
    @XmlElement(name = "BalanceComponents")
    protected ArrayOfRewardBalanceComponentData balanceComponents;
    @XmlElement(name = "RedeemedGiftDetails")
    protected ArrayOfRedeemedGiftDetailsData redeemedGiftDetails;

    /**
     * Gets the value of the balance property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getBalance() {
        return balance;
    }

    /**
     * Gets the value of the balanceComponents property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRewardBalanceComponentData }
     *     
     */
    public ArrayOfRewardBalanceComponentData getBalanceComponents() {
        return balanceComponents;
    }

    /**
     * Gets the value of the linkedFinancialAccounts property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfLinkedFinancialAccountData }
     *     
     */
    public ArrayOfLinkedFinancialAccountData getLinkedFinancialAccounts() {
        return linkedFinancialAccounts;
    }

    /**
     * Gets the value of the redeemedGiftDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRedeemedGiftDetailsData }
     *     
     */
    public ArrayOfRedeemedGiftDetailsData getRedeemedGiftDetails() {
        return redeemedGiftDetails;
    }

    /**
     * Gets the value of the rewardAccountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRewardAccountNumber() {
        return rewardAccountNumber;
    }

    /**
     * Gets the value of the rewardAccountSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getRewardAccountSerno() {
        return rewardAccountSerno;
    }

    /**
     * Gets the value of the rewardProfileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRewardProfileName() {
        return rewardProfileName;
    }

    /**
     * Sets the value of the balance property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setBalance(NullableDecimal value) {
        this.balance = value;
    }

    /**
     * Sets the value of the balanceComponents property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRewardBalanceComponentData }
     *     
     */
    public void setBalanceComponents(ArrayOfRewardBalanceComponentData value) {
        this.balanceComponents = value;
    }

    /**
     * Sets the value of the linkedFinancialAccounts property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfLinkedFinancialAccountData }
     *     
     */
    public void setLinkedFinancialAccounts(ArrayOfLinkedFinancialAccountData value) {
        this.linkedFinancialAccounts = value;
    }

    /**
     * Sets the value of the redeemedGiftDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRedeemedGiftDetailsData }
     *     
     */
    public void setRedeemedGiftDetails(ArrayOfRedeemedGiftDetailsData value) {
        this.redeemedGiftDetails = value;
    }

    /**
     * Sets the value of the rewardAccountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRewardAccountNumber(String value) {
        this.rewardAccountNumber = value;
    }

    /**
     * Sets the value of the rewardAccountSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setRewardAccountSerno(NullableInt64 value) {
        this.rewardAccountSerno = value;
    }

    /**
     * Sets the value of the rewardProfileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRewardProfileName(String value) {
        this.rewardProfileName = value;
    }

}
