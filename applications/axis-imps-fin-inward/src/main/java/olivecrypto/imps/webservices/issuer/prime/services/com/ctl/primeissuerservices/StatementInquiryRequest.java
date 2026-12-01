
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="Period" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PeriodType"/>
 *         &lt;element name="DateFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DateTo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Content" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ContentType"/>
 *         &lt;element name="Reference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="HierarchicalTrxns" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelDepth" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="TransactionMemos" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}TransactionMemoOptions"/>
 *         &lt;element name="IncludeTransactionExtensions" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="FilterByGLCategory" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
 *         &lt;element name="ISOCodeType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ISOCodeType"/>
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
@XmlType(name = "StatementInquiryRequest", propOrder = {
    "paging",
    "period",
    "dateFrom",
    "dateTo",
    "content",
    "reference",
    "number",
    "hierarchicalTrxns",
    "customerNumber",
    "levelDepth",
    "transactionMemos",
    "includeTransactionExtensions",
    "filterByGLCategory",
    "isoCodeType",
    "dataDomain"
})
public class StatementInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "Period", required = true)
    @XmlSchemaType(name = "string")
    protected PeriodType period;
    @XmlElement(name = "DateFrom")
    protected String dateFrom;
    @XmlElement(name = "DateTo")
    protected String dateTo;
    @XmlElement(name = "Content", required = true)
    @XmlSchemaType(name = "string")
    protected ContentType content;
    @XmlElement(name = "Reference")
    protected String reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "HierarchicalTrxns")
    protected boolean hierarchicalTrxns;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "LevelDepth")
    protected int levelDepth;
    @XmlElement(name = "TransactionMemos", required = true)
    @XmlSchemaType(name = "string")
    protected TransactionMemoOptions transactionMemos;
    @XmlElement(name = "IncludeTransactionExtensions")
    protected boolean includeTransactionExtensions;
    @XmlElement(name = "FilterByGLCategory")
    protected ArrayOfString filterByGLCategory;
    @XmlElement(name = "ISOCodeType", required = true)
    @XmlSchemaType(name = "string")
    protected ISOCodeType isoCodeType;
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
     * Gets the value of the period property.
     * 
     * @return
     *     possible object is
     *     {@link PeriodType }
     *     
     */
    public PeriodType getPeriod() {
        return period;
    }

    /**
     * Sets the value of the period property.
     * 
     * @param value
     *     allowed object is
     *     {@link PeriodType }
     *     
     */
    public void setPeriod(PeriodType value) {
        this.period = value;
    }

    /**
     * Gets the value of the dateFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDateFrom() {
        return dateFrom;
    }

    /**
     * Sets the value of the dateFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDateFrom(String value) {
        this.dateFrom = value;
    }

    /**
     * Gets the value of the dateTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDateTo() {
        return dateTo;
    }

    /**
     * Sets the value of the dateTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDateTo(String value) {
        this.dateTo = value;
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
     * Gets the value of the hierarchicalTrxns property.
     * 
     */
    public boolean isHierarchicalTrxns() {
        return hierarchicalTrxns;
    }

    /**
     * Sets the value of the hierarchicalTrxns property.
     * 
     */
    public void setHierarchicalTrxns(boolean value) {
        this.hierarchicalTrxns = value;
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
     * Gets the value of the transactionMemos property.
     * 
     * @return
     *     possible object is
     *     {@link TransactionMemoOptions }
     *     
     */
    public TransactionMemoOptions getTransactionMemos() {
        return transactionMemos;
    }

    /**
     * Sets the value of the transactionMemos property.
     * 
     * @param value
     *     allowed object is
     *     {@link TransactionMemoOptions }
     *     
     */
    public void setTransactionMemos(TransactionMemoOptions value) {
        this.transactionMemos = value;
    }

    /**
     * Gets the value of the includeTransactionExtensions property.
     * 
     */
    public boolean isIncludeTransactionExtensions() {
        return includeTransactionExtensions;
    }

    /**
     * Sets the value of the includeTransactionExtensions property.
     * 
     */
    public void setIncludeTransactionExtensions(boolean value) {
        this.includeTransactionExtensions = value;
    }

    /**
     * Gets the value of the filterByGLCategory property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfString }
     *     
     */
    public ArrayOfString getFilterByGLCategory() {
        return filterByGLCategory;
    }

    /**
     * Sets the value of the filterByGLCategory property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfString }
     *     
     */
    public void setFilterByGLCategory(ArrayOfString value) {
        this.filterByGLCategory = value;
    }

    /**
     * Gets the value of the isoCodeType property.
     * 
     * @return
     *     possible object is
     *     {@link ISOCodeType }
     *     
     */
    public ISOCodeType getISOCodeType() {
        return isoCodeType;
    }

    /**
     * Sets the value of the isoCodeType property.
     * 
     * @param value
     *     allowed object is
     *     {@link ISOCodeType }
     *     
     */
    public void setISOCodeType(ISOCodeType value) {
        this.isoCodeType = value;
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
