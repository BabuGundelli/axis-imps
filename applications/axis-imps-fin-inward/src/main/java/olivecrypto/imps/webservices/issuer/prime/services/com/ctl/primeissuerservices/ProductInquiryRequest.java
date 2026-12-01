
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProductInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProductInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Type" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProductTypeEnum"/>
 *         &lt;element name="Product" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DefaultOnly" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="TemplateCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProductInquiryRequest", propOrder = {
    "type",
    "product",
    "defaultOnly",
    "templateCode"
})
public class ProductInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Type", required = true)
    @XmlSchemaType(name = "string")
    protected ProductTypeEnum type;
    @XmlElement(name = "Product")
    protected String product;
    @XmlElement(name = "DefaultOnly")
    protected boolean defaultOnly;
    @XmlElement(name = "TemplateCode")
    protected String templateCode;

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link ProductTypeEnum }
     *     
     */
    public ProductTypeEnum getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductTypeEnum }
     *     
     */
    public void setType(ProductTypeEnum value) {
        this.type = value;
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
     * Gets the value of the defaultOnly property.
     * 
     */
    public boolean isDefaultOnly() {
        return defaultOnly;
    }

    /**
     * Sets the value of the defaultOnly property.
     * 
     */
    public void setDefaultOnly(boolean value) {
        this.defaultOnly = value;
    }

    /**
     * Gets the value of the templateCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTemplateCode() {
        return templateCode;
    }

    /**
     * Sets the value of the templateCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTemplateCode(String value) {
        this.templateCode = value;
    }

}
