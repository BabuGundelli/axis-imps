
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostTransactionResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PostTransactionResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="ResponseCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ResponseDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ReferenceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="TrxnPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AuthReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthReasonCodeDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PostTransactionResponse", propOrder = {
    "responseCode",
    "responseDescription",
    "referenceNumber",
    "trxnStatus",
    "trxnSerno",
    "trxnPartitionKey",
    "authReasonCode",
    "authReasonCodeDescription"
})
public class PostTransactionResponse2
    extends APIResponse
{

    @XmlElement(name = "ResponseCode")
    protected String responseCode;
    @XmlElement(name = "ResponseDescription")
    protected String responseDescription;
    @XmlElement(name = "ReferenceNumber")
    protected String referenceNumber;
    @XmlElement(name = "TrxnStatus")
    protected String trxnStatus;
    @XmlElement(name = "TrxnSerno")
    protected long trxnSerno;
    @XmlElement(name = "TrxnPartitionKey")
    protected long trxnPartitionKey;
    @XmlElement(name = "AuthReasonCode")
    protected String authReasonCode;
    @XmlElement(name = "AuthReasonCodeDescription")
    protected String authReasonCodeDescription;

    /**
     * Gets the value of the responseCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResponseCode() {
        return responseCode;
    }

    /**
     * Sets the value of the responseCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResponseCode(String value) {
        this.responseCode = value;
    }

    /**
     * Gets the value of the responseDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResponseDescription() {
        return responseDescription;
    }

    /**
     * Sets the value of the responseDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResponseDescription(String value) {
        this.responseDescription = value;
    }

    /**
     * Gets the value of the referenceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReferenceNumber() {
        return referenceNumber;
    }

    /**
     * Sets the value of the referenceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReferenceNumber(String value) {
        this.referenceNumber = value;
    }

    /**
     * Gets the value of the trxnStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnStatus() {
        return trxnStatus;
    }

    /**
     * Sets the value of the trxnStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnStatus(String value) {
        this.trxnStatus = value;
    }

    /**
     * Gets the value of the trxnSerno property.
     * 
     */
    public long getTrxnSerno() {
        return trxnSerno;
    }

    /**
     * Sets the value of the trxnSerno property.
     * 
     */
    public void setTrxnSerno(long value) {
        this.trxnSerno = value;
    }

    /**
     * Gets the value of the trxnPartitionKey property.
     * 
     */
    public long getTrxnPartitionKey() {
        return trxnPartitionKey;
    }

    /**
     * Sets the value of the trxnPartitionKey property.
     * 
     */
    public void setTrxnPartitionKey(long value) {
        this.trxnPartitionKey = value;
    }

    /**
     * Gets the value of the authReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthReasonCode() {
        return authReasonCode;
    }

    /**
     * Sets the value of the authReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthReasonCode(String value) {
        this.authReasonCode = value;
    }

    /**
     * Gets the value of the authReasonCodeDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthReasonCodeDescription() {
        return authReasonCodeDescription;
    }

    /**
     * Sets the value of the authReasonCodeDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthReasonCodeDescription(String value) {
        this.authReasonCodeDescription = value;
    }

}
