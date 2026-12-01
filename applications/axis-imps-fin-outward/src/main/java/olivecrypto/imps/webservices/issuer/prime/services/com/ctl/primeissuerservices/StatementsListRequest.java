
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementsListRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementsListRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementListReferenceTypes"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementCount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IncludeExtensions" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="FromDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ToDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelDepth" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ContentType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementContentType"/>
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
@XmlType(name = "StatementsListRequest", propOrder = {
    "reference",
    "number",
    "statementCount",
    "includeExtensions",
    "fromDate",
    "toDate",
    "levelDepth",
    "paging",
    "customerNumber",
    "contentType",
    "dataDomain"
})
public class StatementsListRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected StatementListReferenceTypes reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "StatementCount")
    protected String statementCount;
    @XmlElement(name = "IncludeExtensions")
    protected boolean includeExtensions;
    @XmlElement(name = "FromDate")
    protected String fromDate;
    @XmlElement(name = "ToDate")
    protected String toDate;
    @XmlElement(name = "LevelDepth")
    protected int levelDepth;
    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "ContentType", required = true)
    @XmlSchemaType(name = "string")
    protected StatementContentType contentType;
    @XmlElement(name = "DataDomain", required = true)
    @XmlSchemaType(name = "string")
    protected DataRetrievalDomain dataDomain;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link StatementListReferenceTypes }
     *     
     */
    public StatementListReferenceTypes getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementListReferenceTypes }
     *     
     */
    public void setReference(StatementListReferenceTypes value) {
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
     * Gets the value of the statementCount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementCount() {
        return statementCount;
    }

    /**
     * Sets the value of the statementCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementCount(String value) {
        this.statementCount = value;
    }

    /**
     * Gets the value of the includeExtensions property.
     * 
     */
    public boolean isIncludeExtensions() {
        return includeExtensions;
    }

    /**
     * Sets the value of the includeExtensions property.
     * 
     */
    public void setIncludeExtensions(boolean value) {
        this.includeExtensions = value;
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
     * Gets the value of the contentType property.
     * 
     * @return
     *     possible object is
     *     {@link StatementContentType }
     *     
     */
    public StatementContentType getContentType() {
        return contentType;
    }

    /**
     * Sets the value of the contentType property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementContentType }
     *     
     */
    public void setContentType(StatementContentType value) {
        this.contentType = value;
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
