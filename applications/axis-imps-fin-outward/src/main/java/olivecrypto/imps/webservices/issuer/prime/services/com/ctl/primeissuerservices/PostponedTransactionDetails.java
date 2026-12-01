
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostponedTransactionDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PostponedTransactionDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Serno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="FragmentInd" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PostDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillingAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TrxnAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TrxnCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PostponedTransactionDetails", propOrder = {
    "serno",
    "fragmentInd",
    "postDate",
    "trxnDate",
    "billingAmount",
    "trxnAmount",
    "trxnCurrency",
    "merNumber",
    "merName"
})
public class PostponedTransactionDetails {

    @XmlElement(name = "Serno")
    protected long serno;
    @XmlElement(name = "FragmentInd")
    protected int fragmentInd;
    @XmlElement(name = "PostDate")
    protected String postDate;
    @XmlElement(name = "TrxnDate")
    protected String trxnDate;
    @XmlElement(name = "BillingAmount", required = true)
    protected BigDecimal billingAmount;
    @XmlElement(name = "TrxnAmount", required = true)
    protected BigDecimal trxnAmount;
    @XmlElement(name = "TrxnCurrency")
    protected String trxnCurrency;
    @XmlElement(name = "MerNumber")
    protected String merNumber;
    @XmlElement(name = "MerName")
    protected String merName;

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
     * Gets the value of the fragmentInd property.
     * 
     */
    public int getFragmentInd() {
        return fragmentInd;
    }

    /**
     * Sets the value of the fragmentInd property.
     * 
     */
    public void setFragmentInd(int value) {
        this.fragmentInd = value;
    }

    /**
     * Gets the value of the postDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPostDate() {
        return postDate;
    }

    /**
     * Sets the value of the postDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPostDate(String value) {
        this.postDate = value;
    }

    /**
     * Gets the value of the trxnDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnDate() {
        return trxnDate;
    }

    /**
     * Sets the value of the trxnDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnDate(String value) {
        this.trxnDate = value;
    }

    /**
     * Gets the value of the billingAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBillingAmount() {
        return billingAmount;
    }

    /**
     * Sets the value of the billingAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBillingAmount(BigDecimal value) {
        this.billingAmount = value;
    }

    /**
     * Gets the value of the trxnAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTrxnAmount() {
        return trxnAmount;
    }

    /**
     * Sets the value of the trxnAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTrxnAmount(BigDecimal value) {
        this.trxnAmount = value;
    }

    /**
     * Gets the value of the trxnCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnCurrency() {
        return trxnCurrency;
    }

    /**
     * Sets the value of the trxnCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnCurrency(String value) {
        this.trxnCurrency = value;
    }

    /**
     * Gets the value of the merNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerNumber() {
        return merNumber;
    }

    /**
     * Sets the value of the merNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerNumber(String value) {
        this.merNumber = value;
    }

    /**
     * Gets the value of the merName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerName() {
        return merName;
    }

    /**
     * Sets the value of the merName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerName(String value) {
        this.merName = value;
    }

}
