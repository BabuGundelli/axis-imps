
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ProductChangeResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProductModificationResponse" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "productChangeResult"
})
@XmlRootElement(name = "ProductChangeResponse")
public class ProductChangeResponse {

    @XmlElement(name = "ProductChangeResult")
    protected ProductModificationResponse productChangeResult;

    /**
     * Gets the value of the productChangeResult property.
     * 
     * @return
     *     possible object is
     *     {@link ProductModificationResponse }
     *     
     */
    public ProductModificationResponse getProductChangeResult() {
        return productChangeResult;
    }

    /**
     * Sets the value of the productChangeResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductModificationResponse }
     *     
     */
    public void setProductChangeResult(ProductModificationResponse value) {
        this.productChangeResult = value;
    }

}
