
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProfileInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="BaseInterest" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfProfileBaseInterestDetails" minOccurs="0"/>
 *         &lt;element name="ServiceFees" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfProfileServiceFeeDetails" minOccurs="0"/>
 *         &lt;element name="TrxnFees" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfProfileTrxnFeeDetails" minOccurs="0"/>
 *         &lt;element name="Rewards" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfProfileRewardProgram" minOccurs="0"/>
 *         &lt;element name="StatementSettings" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfProfileStmtSettingsDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProfileInquiryResponse", propOrder = {
    "baseInterest",
    "serviceFees",
    "trxnFees",
    "rewards",
    "statementSettings"
})
public class ProfileInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "BaseInterest")
    protected ArrayOfProfileBaseInterestDetails baseInterest;
    @XmlElement(name = "ServiceFees")
    protected ArrayOfProfileServiceFeeDetails serviceFees;
    @XmlElement(name = "TrxnFees")
    protected ArrayOfProfileTrxnFeeDetails trxnFees;
    @XmlElement(name = "Rewards")
    protected ArrayOfProfileRewardProgram rewards;
    @XmlElement(name = "StatementSettings")
    protected ArrayOfProfileStmtSettingsDetails statementSettings;

    /**
     * Gets the value of the baseInterest property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfProfileBaseInterestDetails }
     *     
     */
    public ArrayOfProfileBaseInterestDetails getBaseInterest() {
        return baseInterest;
    }

    /**
     * Sets the value of the baseInterest property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfProfileBaseInterestDetails }
     *     
     */
    public void setBaseInterest(ArrayOfProfileBaseInterestDetails value) {
        this.baseInterest = value;
    }

    /**
     * Gets the value of the serviceFees property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfProfileServiceFeeDetails }
     *     
     */
    public ArrayOfProfileServiceFeeDetails getServiceFees() {
        return serviceFees;
    }

    /**
     * Sets the value of the serviceFees property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfProfileServiceFeeDetails }
     *     
     */
    public void setServiceFees(ArrayOfProfileServiceFeeDetails value) {
        this.serviceFees = value;
    }

    /**
     * Gets the value of the trxnFees property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfProfileTrxnFeeDetails }
     *     
     */
    public ArrayOfProfileTrxnFeeDetails getTrxnFees() {
        return trxnFees;
    }

    /**
     * Sets the value of the trxnFees property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfProfileTrxnFeeDetails }
     *     
     */
    public void setTrxnFees(ArrayOfProfileTrxnFeeDetails value) {
        this.trxnFees = value;
    }

    /**
     * Gets the value of the rewards property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfProfileRewardProgram }
     *     
     */
    public ArrayOfProfileRewardProgram getRewards() {
        return rewards;
    }

    /**
     * Sets the value of the rewards property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfProfileRewardProgram }
     *     
     */
    public void setRewards(ArrayOfProfileRewardProgram value) {
        this.rewards = value;
    }

    /**
     * Gets the value of the statementSettings property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfProfileStmtSettingsDetails }
     *     
     */
    public ArrayOfProfileStmtSettingsDetails getStatementSettings() {
        return statementSettings;
    }

    /**
     * Sets the value of the statementSettings property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfProfileStmtSettingsDetails }
     *     
     */
    public void setStatementSettings(ArrayOfProfileStmtSettingsDetails value) {
        this.statementSettings = value;
    }

}
