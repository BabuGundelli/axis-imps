
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostponeTransactionRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PostponeTransactionRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="TrxnSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="TrxnPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="MinDueValueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PostponeTransactionRequest", propOrder = {
    "trxnSerno",
    "trxnPartitionKey",
    "minDueValueDate"
})
public class PostponeTransactionRequest
    extends APIArguments
{

    @XmlElement(name = "TrxnSerno")
    protected long trxnSerno;
    @XmlElement(name = "TrxnPartitionKey")
    protected long trxnPartitionKey;
    @XmlElement(name = "MinDueValueDate")
    protected String minDueValueDate;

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
     * Gets the value of the minDueValueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMinDueValueDate() {
        return minDueValueDate;
    }

    /**
     * Sets the value of the minDueValueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMinDueValueDate(String value) {
        this.minDueValueDate = value;
    }

}
