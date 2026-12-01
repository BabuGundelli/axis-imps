
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GiftRedemptionRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GiftRedemptionRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="RewardAccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FinancialAccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="GiftSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AddressSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="FinancialAccountSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="CardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="NoOfItems" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="GiftCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CashBackValue" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="RedemptionMode" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GiftRedemptionMode"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GiftRedemptionRequest", propOrder = {
    "rewardAccountNumber",
    "financialAccountNumber",
    "cardNumber",
    "giftSerno",
    "addressSerno",
    "financialAccountSerno",
    "cardSerno",
    "noOfItems",
    "giftCode",
    "cashBackValue",
    "extensions",
    "redemptionMode"
})
public class GiftRedemptionRequest
    extends APIArguments
{

    @XmlElement(name = "RewardAccountNumber")
    protected String rewardAccountNumber;
    @XmlElement(name = "FinancialAccountNumber")
    protected String financialAccountNumber;
    @XmlElement(name = "CardNumber")
    protected String cardNumber;
    @XmlElement(name = "GiftSerno")
    protected long giftSerno;
    @XmlElement(name = "AddressSerno")
    protected long addressSerno;
    @XmlElement(name = "FinancialAccountSerno")
    protected long financialAccountSerno;
    @XmlElement(name = "CardSerno")
    protected long cardSerno;
    @XmlElement(name = "NoOfItems")
    protected int noOfItems;
    @XmlElement(name = "GiftCode")
    protected String giftCode;
    @XmlElement(name = "CashBackValue", required = true, nillable = true)
    protected BigDecimal cashBackValue;
    @XmlElement(name = "Extensions")
    protected ArrayOfExtensionField extensions;
    @XmlElement(name = "RedemptionMode", required = true)
    @XmlSchemaType(name = "string")
    protected GiftRedemptionMode redemptionMode;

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
     * Gets the value of the financialAccountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFinancialAccountNumber() {
        return financialAccountNumber;
    }

    /**
     * Sets the value of the financialAccountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFinancialAccountNumber(String value) {
        this.financialAccountNumber = value;
    }

    /**
     * Gets the value of the cardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * Sets the value of the cardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardNumber(String value) {
        this.cardNumber = value;
    }

    /**
     * Gets the value of the giftSerno property.
     * 
     */
    public long getGiftSerno() {
        return giftSerno;
    }

    /**
     * Sets the value of the giftSerno property.
     * 
     */
    public void setGiftSerno(long value) {
        this.giftSerno = value;
    }

    /**
     * Gets the value of the addressSerno property.
     * 
     */
    public long getAddressSerno() {
        return addressSerno;
    }

    /**
     * Sets the value of the addressSerno property.
     * 
     */
    public void setAddressSerno(long value) {
        this.addressSerno = value;
    }

    /**
     * Gets the value of the financialAccountSerno property.
     * 
     */
    public long getFinancialAccountSerno() {
        return financialAccountSerno;
    }

    /**
     * Sets the value of the financialAccountSerno property.
     * 
     */
    public void setFinancialAccountSerno(long value) {
        this.financialAccountSerno = value;
    }

    /**
     * Gets the value of the cardSerno property.
     * 
     */
    public long getCardSerno() {
        return cardSerno;
    }

    /**
     * Sets the value of the cardSerno property.
     * 
     */
    public void setCardSerno(long value) {
        this.cardSerno = value;
    }

    /**
     * Gets the value of the noOfItems property.
     * 
     */
    public int getNoOfItems() {
        return noOfItems;
    }

    /**
     * Sets the value of the noOfItems property.
     * 
     */
    public void setNoOfItems(int value) {
        this.noOfItems = value;
    }

    /**
     * Gets the value of the giftCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGiftCode() {
        return giftCode;
    }

    /**
     * Sets the value of the giftCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGiftCode(String value) {
        this.giftCode = value;
    }

    /**
     * Gets the value of the cashBackValue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCashBackValue() {
        return cashBackValue;
    }

    /**
     * Sets the value of the cashBackValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCashBackValue(BigDecimal value) {
        this.cashBackValue = value;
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
     * Gets the value of the redemptionMode property.
     * 
     * @return
     *     possible object is
     *     {@link GiftRedemptionMode }
     *     
     */
    public GiftRedemptionMode getRedemptionMode() {
        return redemptionMode;
    }

    /**
     * Sets the value of the redemptionMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link GiftRedemptionMode }
     *     
     */
    public void setRedemptionMode(GiftRedemptionMode value) {
        this.redemptionMode = value;
    }

}
