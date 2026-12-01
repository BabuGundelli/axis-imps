
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetEntityHistoryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetEntityHistoryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Entity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityTypeHistory"/>
 *         &lt;element name="Reference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CorporateCustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="HistoryOptions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfHistoryOption" minOccurs="0"/>
 *         &lt;element name="DateFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DateTo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DataRetrievalDomain"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetEntityHistoryRequest", propOrder = {
    "entity",
    "reference",
    "corporateCustomerNumber",
    "historyOptions",
    "dateFrom",
    "dateTo",
    "dataDomain",
    "partitionKey"
})
public class GetEntityHistoryRequest
    extends APIArguments
{

    @XmlElement(name = "Entity", required = true)
    @XmlSchemaType(name = "string")
    protected EntityTypeHistory entity;
    @XmlElement(name = "Reference")
    protected String reference;
    @XmlElement(name = "CorporateCustomerNumber")
    protected String corporateCustomerNumber;
    @XmlElement(name = "HistoryOptions")
    protected ArrayOfHistoryOption historyOptions;
    @XmlElement(name = "DateFrom")
    protected String dateFrom;
    @XmlElement(name = "DateTo")
    protected String dateTo;
    @XmlElement(name = "DataDomain", required = true)
    @XmlSchemaType(name = "string")
    protected DataRetrievalDomain dataDomain;
    @XmlElement(name = "PartitionKey", required = true, type = Long.class, nillable = true)
    protected Long partitionKey;

    /**
     * Gets the value of the corporateCustomerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCorporateCustomerNumber() {
        return corporateCustomerNumber;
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
     * Gets the value of the entity property.
     * 
     * @return
     *     possible object is
     *     {@link EntityTypeHistory }
     *     
     */
    public EntityTypeHistory getEntity() {
        return entity;
    }

    /**
     * Gets the value of the historyOptions property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfHistoryOption }
     *     
     */
    public ArrayOfHistoryOption getHistoryOptions() {
        return historyOptions;
    }

    /**
     * Gets the value of the partitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPartitionKey() {
        return partitionKey;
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
     * Sets the value of the corporateCustomerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCorporateCustomerNumber(String value) {
        this.corporateCustomerNumber = value;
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
     * Sets the value of the entity property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityTypeHistory }
     *     
     */
    public void setEntity(EntityTypeHistory value) {
        this.entity = value;
    }

    /**
     * Sets the value of the historyOptions property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfHistoryOption }
     *     
     */
    public void setHistoryOptions(ArrayOfHistoryOption value) {
        this.historyOptions = value;
    }

    /**
     * Sets the value of the partitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPartitionKey(Long value) {
        this.partitionKey = value;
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

}
