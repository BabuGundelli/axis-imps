
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityInquiryByExtensionFieldsRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="EntityInquiryByExtensionFieldsRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityInquiryRequestBase">
 *       &lt;sequence>
 *         &lt;element name="ExtensionFieldEntity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ExtensionFieldsEntities"/>
 *         &lt;element name="ExtensionFieldSearchValues" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionFieldSearch" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntityInquiryByExtensionFieldsRequest", propOrder = {
    "extensionFieldEntity",
    "extensionFieldSearchValues"
})
public class EntityInquiryByExtensionFieldsRequest
    extends EntityInquiryRequestBase
{

    @XmlElement(name = "ExtensionFieldEntity", required = true)
    @XmlSchemaType(name = "string")
    protected ExtensionFieldsEntities extensionFieldEntity;
    @XmlElement(name = "ExtensionFieldSearchValues")
    protected ArrayOfExtensionFieldSearch extensionFieldSearchValues;

    /**
     * Gets the value of the extensionFieldEntity property.
     * 
     * @return
     *     possible object is
     *     {@link ExtensionFieldsEntities }
     *     
     */
    public ExtensionFieldsEntities getExtensionFieldEntity() {
        return extensionFieldEntity;
    }

    /**
     * Sets the value of the extensionFieldEntity property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExtensionFieldsEntities }
     *     
     */
    public void setExtensionFieldEntity(ExtensionFieldsEntities value) {
        this.extensionFieldEntity = value;
    }

    /**
     * Gets the value of the extensionFieldSearchValues property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionFieldSearch }
     *     
     */
    public ArrayOfExtensionFieldSearch getExtensionFieldSearchValues() {
        return extensionFieldSearchValues;
    }

    /**
     * Sets the value of the extensionFieldSearchValues property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionFieldSearch }
     *     
     */
    public void setExtensionFieldSearchValues(ArrayOfExtensionFieldSearch value) {
        this.extensionFieldSearchValues = value;
    }

}
