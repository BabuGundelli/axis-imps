
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BalanceBreakdownInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BalanceBreakdownInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InquiryReferenceType"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementInquiryType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InquiryType"/>
 *         &lt;element name="StatementGenerateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ResponseType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ResponseType"/>
 *         &lt;element name="IncludePaidComponents" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BalanceBreakdownInquiryRequest", propOrder = {
    "reference",
    "number",
    "statementInquiryType",
    "statementGenerateDate",
    "responseType",
    "includePaidComponents"
})
public class BalanceBreakdownInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected InquiryReferenceType reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "StatementInquiryType", required = true)
    @XmlSchemaType(name = "string")
    protected InquiryType statementInquiryType;
    @XmlElement(name = "StatementGenerateDate")
    protected String statementGenerateDate;
    @XmlElement(name = "ResponseType", required = true)
    @XmlSchemaType(name = "string")
    protected ResponseType responseType;
    @XmlElement(name = "IncludePaidComponents")
    protected boolean includePaidComponents;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link InquiryReferenceType }
     *     
     */
    public InquiryReferenceType getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link InquiryReferenceType }
     *     
     */
    public void setReference(InquiryReferenceType value) {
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
     * Gets the value of the statementInquiryType property.
     * 
     * @return
     *     possible object is
     *     {@link InquiryType }
     *     
     */
    public InquiryType getStatementInquiryType() {
        return statementInquiryType;
    }

    /**
     * Sets the value of the statementInquiryType property.
     * 
     * @param value
     *     allowed object is
     *     {@link InquiryType }
     *     
     */
    public void setStatementInquiryType(InquiryType value) {
        this.statementInquiryType = value;
    }

    /**
     * Gets the value of the statementGenerateDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementGenerateDate() {
        return statementGenerateDate;
    }

    /**
     * Sets the value of the statementGenerateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementGenerateDate(String value) {
        this.statementGenerateDate = value;
    }

    /**
     * Gets the value of the responseType property.
     * 
     * @return
     *     possible object is
     *     {@link ResponseType }
     *     
     */
    public ResponseType getResponseType() {
        return responseType;
    }

    /**
     * Sets the value of the responseType property.
     * 
     * @param value
     *     allowed object is
     *     {@link ResponseType }
     *     
     */
    public void setResponseType(ResponseType value) {
        this.responseType = value;
    }

    /**
     * Gets the value of the includePaidComponents property.
     * 
     */
    public boolean isIncludePaidComponents() {
        return includePaidComponents;
    }

    /**
     * Sets the value of the includePaidComponents property.
     * 
     */
    public void setIncludePaidComponents(boolean value) {
        this.includePaidComponents = value;
    }

}
