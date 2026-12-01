
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ConvertTrxnToInstalmentRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ConvertTrxnToInstalmentRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="TransactionSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="InstalmentPlanSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="InstalmentOffSet" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NumberOfInstalments" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AuthAccountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConvertTrxnToInstalmentRequest", propOrder = {
    "transactionSerno",
    "instalmentPlanSerno",
    "instalmentOffSet",
    "reasonCode",
    "numberOfInstalments",
    "authAccountType"
})
public class ConvertTrxnToInstalmentRequest
    extends APIArguments
{

    @XmlElement(name = "TransactionSerno")
    protected long transactionSerno;
    @XmlElement(name = "InstalmentPlanSerno")
    protected long instalmentPlanSerno;
    @XmlElement(name = "InstalmentOffSet")
    protected int instalmentOffSet;
    @XmlElement(name = "ReasonCode")
    protected String reasonCode;
    @XmlElement(name = "NumberOfInstalments", required = true, type = Integer.class, nillable = true)
    protected Integer numberOfInstalments;
    @XmlElement(name = "AuthAccountType")
    protected String authAccountType;

    /**
     * Gets the value of the transactionSerno property.
     * 
     */
    public long getTransactionSerno() {
        return transactionSerno;
    }

    /**
     * Sets the value of the transactionSerno property.
     * 
     */
    public void setTransactionSerno(long value) {
        this.transactionSerno = value;
    }

    /**
     * Gets the value of the instalmentPlanSerno property.
     * 
     */
    public long getInstalmentPlanSerno() {
        return instalmentPlanSerno;
    }

    /**
     * Sets the value of the instalmentPlanSerno property.
     * 
     */
    public void setInstalmentPlanSerno(long value) {
        this.instalmentPlanSerno = value;
    }

    /**
     * Gets the value of the instalmentOffSet property.
     * 
     */
    public int getInstalmentOffSet() {
        return instalmentOffSet;
    }

    /**
     * Sets the value of the instalmentOffSet property.
     * 
     */
    public void setInstalmentOffSet(int value) {
        this.instalmentOffSet = value;
    }

    /**
     * Gets the value of the reasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReasonCode() {
        return reasonCode;
    }

    /**
     * Sets the value of the reasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReasonCode(String value) {
        this.reasonCode = value;
    }

    /**
     * Gets the value of the numberOfInstalments property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getNumberOfInstalments() {
        return numberOfInstalments;
    }

    /**
     * Sets the value of the numberOfInstalments property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setNumberOfInstalments(Integer value) {
        this.numberOfInstalments = value;
    }

    /**
     * Gets the value of the authAccountType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthAccountType() {
        return authAccountType;
    }

    /**
     * Sets the value of the authAccountType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthAccountType(String value) {
        this.authAccountType = value;
    }

}
