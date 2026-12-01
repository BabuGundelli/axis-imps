
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProductModification complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProductModification">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ServiceReferenceType"/>
 *         &lt;element name="Numberx" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Product" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Template" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthorizationFeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NewCardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="NewCardIssueInstant" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProductModification", propOrder = {
    "reference",
    "numberx",
    "product",
    "template",
    "feeProfile",
    "trxnProfile",
    "authorizationFeeProfile",
    "newCardNumber",
    "dataVersion",
    "newCardIssueInstant"
})
public class ProductModification
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected ServiceReferenceType reference;
    @XmlElement(name = "Numberx")
    protected String numberx;
    @XmlElement(name = "Product")
    protected String product;
    @XmlElement(name = "Template")
    protected String template;
    @XmlElement(name = "FeeProfile")
    protected String feeProfile;
    @XmlElement(name = "TrxnProfile")
    protected String trxnProfile;
    @XmlElement(name = "AuthorizationFeeProfile")
    protected String authorizationFeeProfile;
    @XmlElement(name = "NewCardNumber")
    protected String newCardNumber;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "NewCardIssueInstant")
    protected boolean newCardIssueInstant;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link ServiceReferenceType }
     *     
     */
    public ServiceReferenceType getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link ServiceReferenceType }
     *     
     */
    public void setReference(ServiceReferenceType value) {
        this.reference = value;
    }

    /**
     * Gets the value of the numberx property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumberx() {
        return numberx;
    }

    /**
     * Sets the value of the numberx property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumberx(String value) {
        this.numberx = value;
    }

    /**
     * Gets the value of the product property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProduct() {
        return product;
    }

    /**
     * Sets the value of the product property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProduct(String value) {
        this.product = value;
    }

    /**
     * Gets the value of the template property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTemplate() {
        return template;
    }

    /**
     * Sets the value of the template property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTemplate(String value) {
        this.template = value;
    }

    /**
     * Gets the value of the feeProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFeeProfile() {
        return feeProfile;
    }

    /**
     * Sets the value of the feeProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFeeProfile(String value) {
        this.feeProfile = value;
    }

    /**
     * Gets the value of the trxnProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnProfile() {
        return trxnProfile;
    }

    /**
     * Sets the value of the trxnProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnProfile(String value) {
        this.trxnProfile = value;
    }

    /**
     * Gets the value of the authorizationFeeProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthorizationFeeProfile() {
        return authorizationFeeProfile;
    }

    /**
     * Sets the value of the authorizationFeeProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthorizationFeeProfile(String value) {
        this.authorizationFeeProfile = value;
    }

    /**
     * Gets the value of the newCardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewCardNumber() {
        return newCardNumber;
    }

    /**
     * Sets the value of the newCardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewCardNumber(String value) {
        this.newCardNumber = value;
    }

    /**
     * Gets the value of the dataVersion property.
     * 
     */
    public int getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the value of the dataVersion property.
     * 
     */
    public void setDataVersion(int value) {
        this.dataVersion = value;
    }

    /**
     * Gets the value of the newCardIssueInstant property.
     * 
     */
    public boolean isNewCardIssueInstant() {
        return newCardIssueInstant;
    }

    /**
     * Sets the value of the newCardIssueInstant property.
     * 
     */
    public void setNewCardIssueInstant(boolean value) {
        this.newCardIssueInstant = value;
    }

}
