
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SendRecordToOnlineRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SendRecordToOnlineRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}SendRecordReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RecordTypes" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRecordType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SendRecordToOnlineRequest", propOrder = {
    "reference",
    "number",
    "recordTypes"
})
public class SendRecordToOnlineRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected SendRecordReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "RecordTypes")
    protected ArrayOfRecordType recordTypes;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link SendRecordReference }
     *     
     */
    public SendRecordReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link SendRecordReference }
     *     
     */
    public void setReference(SendRecordReference value) {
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
     * Gets the value of the recordTypes property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRecordType }
     *     
     */
    public ArrayOfRecordType getRecordTypes() {
        return recordTypes;
    }

    /**
     * Sets the value of the recordTypes property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRecordType }
     *     
     */
    public void setRecordTypes(ArrayOfRecordType value) {
        this.recordTypes = value;
    }

}
