
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MerchantOptions complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="MerchantOptions">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DelayPaymentBy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Delay" minOccurs="0"/>
 *         &lt;element name="PaymentPeriod" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Delay" minOccurs="0"/>
 *         &lt;element name="CommissionReductionRate" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OnePaymentToMerchant" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MerchantOptions", propOrder = {
    "delayPaymentBy",
    "paymentPeriod",
    "commissionReductionRate",
    "onePaymentToMerchant"
})
public class MerchantOptions {

    @XmlElement(name = "DelayPaymentBy")
    protected Delay delayPaymentBy;
    @XmlElement(name = "PaymentPeriod")
    protected Delay paymentPeriod;
    @XmlElement(name = "CommissionReductionRate", required = true)
    protected BigDecimal commissionReductionRate;
    @XmlElement(name = "OnePaymentToMerchant")
    protected boolean onePaymentToMerchant;

    /**
     * Gets the value of the delayPaymentBy property.
     * 
     * @return
     *     possible object is
     *     {@link Delay }
     *     
     */
    public Delay getDelayPaymentBy() {
        return delayPaymentBy;
    }

    /**
     * Sets the value of the delayPaymentBy property.
     * 
     * @param value
     *     allowed object is
     *     {@link Delay }
     *     
     */
    public void setDelayPaymentBy(Delay value) {
        this.delayPaymentBy = value;
    }

    /**
     * Gets the value of the paymentPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link Delay }
     *     
     */
    public Delay getPaymentPeriod() {
        return paymentPeriod;
    }

    /**
     * Sets the value of the paymentPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link Delay }
     *     
     */
    public void setPaymentPeriod(Delay value) {
        this.paymentPeriod = value;
    }

    /**
     * Gets the value of the commissionReductionRate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCommissionReductionRate() {
        return commissionReductionRate;
    }

    /**
     * Sets the value of the commissionReductionRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCommissionReductionRate(BigDecimal value) {
        this.commissionReductionRate = value;
    }

    /**
     * Gets the value of the onePaymentToMerchant property.
     * 
     */
    public boolean isOnePaymentToMerchant() {
        return onePaymentToMerchant;
    }

    /**
     * Sets the value of the onePaymentToMerchant property.
     * 
     */
    public void setOnePaymentToMerchant(boolean value) {
        this.onePaymentToMerchant = value;
    }

}
