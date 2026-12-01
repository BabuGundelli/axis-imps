
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InvoiceInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InvoiceInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="Reference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Content" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ContentType"/>
 *         &lt;element name="LevelDepth" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InvoiceOption" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InvoiceInfo"/>
 *         &lt;element name="FromDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ToDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DataRetrievalDomain"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InvoiceInquiryRequest", propOrder = {
    "paging",
    "reference",
    "identifier",
    "customerNumber",
    "content",
    "levelDepth",
    "invoiceOption",
    "fromDate",
    "toDate",
    "dataDomain"
})
public class InvoiceInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "Reference")
    protected String reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "Content", required = true)
    @XmlSchemaType(name = "string")
    protected ContentType content;
    @XmlElement(name = "LevelDepth")
    protected int levelDepth;
    @XmlElement(name = "InvoiceOption", required = true)
    @XmlSchemaType(name = "string")
    protected InvoiceInfo invoiceOption;
    @XmlElement(name = "FromDate")
    protected String fromDate;
    @XmlElement(name = "ToDate")
    protected String toDate;
    @XmlElement(name = "DataDomain", required = true)
    @XmlSchemaType(name = "string")
    protected DataRetrievalDomain dataDomain;

    /**
     * Gets the value of the paging property.
     * 
     * @return
     *     possible object is
     *     {@link Paging }
     *     
     */
    public Paging getPaging() {
        return paging;
    }

    /**
     * Sets the value of the paging property.
     * 
     * @param value
     *     allowed object is
     *     {@link Paging }
     *     
     */
    public void setPaging(Paging value) {
        this.paging = value;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReference(String value) {
        this.reference = value;
    }

    /**
     * Gets the value of the identifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the value of the identifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentifier(String value) {
        this.identifier = value;
    }

    /**
     * Gets the value of the customerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Sets the value of the customerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerNumber(String value) {
        this.customerNumber = value;
    }

    /**
     * Gets the value of the content property.
     * 
     * @return
     *     possible object is
     *     {@link ContentType }
     *     
     */
    public ContentType getContent() {
        return content;
    }

    /**
     * Sets the value of the content property.
     * 
     * @param value
     *     allowed object is
     *     {@link ContentType }
     *     
     */
    public void setContent(ContentType value) {
        this.content = value;
    }

    /**
     * Gets the value of the levelDepth property.
     * 
     */
    public int getLevelDepth() {
        return levelDepth;
    }

    /**
     * Sets the value of the levelDepth property.
     * 
     */
    public void setLevelDepth(int value) {
        this.levelDepth = value;
    }

    /**
     * Gets the value of the invoiceOption property.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceInfo }
     *     
     */
    public InvoiceInfo getInvoiceOption() {
        return invoiceOption;
    }

    /**
     * Sets the value of the invoiceOption property.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceInfo }
     *     
     */
    public void setInvoiceOption(InvoiceInfo value) {
        this.invoiceOption = value;
    }

    /**
     * Gets the value of the fromDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFromDate() {
        return fromDate;
    }

    /**
     * Sets the value of the fromDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFromDate(String value) {
        this.fromDate = value;
    }

    /**
     * Gets the value of the toDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getToDate() {
        return toDate;
    }

    /**
     * Sets the value of the toDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setToDate(String value) {
        this.toDate = value;
    }

    /**
     * Gets the value of the dataDomain property.
     * 
     * @return
     *     possible object is
     *     {@link DataRetrievalDomain }
     *     
     */
    public DataRetrievalDomain getDataDomain() {
        return dataDomain;
    }

    /**
     * Sets the value of the dataDomain property.
     * 
     * @param value
     *     allowed object is
     *     {@link DataRetrievalDomain }
     *     
     */
    public void setDataDomain(DataRetrievalDomain value) {
        this.dataDomain = value;
    }

}
