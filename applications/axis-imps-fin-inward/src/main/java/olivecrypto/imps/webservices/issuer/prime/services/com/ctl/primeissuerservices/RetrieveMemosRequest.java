
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RetrieveMemosRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RetrieveMemosRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RetrieveMemosReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="MemoType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RetrieveMemosRequest", propOrder = {
    "reference",
    "number",
    "partitionKey",
    "memoType"
})
public class RetrieveMemosRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected RetrieveMemosReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "PartitionKey")
    protected long partitionKey;
    @XmlElement(name = "MemoType")
    protected String memoType;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link RetrieveMemosReference }
     *     
     */
    public RetrieveMemosReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link RetrieveMemosReference }
     *     
     */
    public void setReference(RetrieveMemosReference value) {
        this.reference = value;
    }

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
     * Gets the value of the partitionKey property.
     * 
     */
    public long getPartitionKey() {
        return partitionKey;
    }

    /**
     * Sets the value of the partitionKey property.
     * 
     */
    public void setPartitionKey(long value) {
        this.partitionKey = value;
    }

    /**
     * Gets the value of the memoType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMemoType() {
        return memoType;
    }

    /**
     * Sets the value of the memoType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMemoType(String value) {
        this.memoType = value;
    }

}
