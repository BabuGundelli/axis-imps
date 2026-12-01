
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetMatchedTransactionsRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetMatchedTransactionsRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="ExternalReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SearchMode" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetMatchedTransactionsSearchMode"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetMatchedTransactionsRequest", propOrder = {
    "externalReference",
    "searchMode"
})
public class GetMatchedTransactionsRequest
    extends APIArguments
{

    @XmlElement(name = "ExternalReference")
    protected String externalReference;
    @XmlElement(name = "SearchMode", required = true)
    @XmlSchemaType(name = "string")
    protected GetMatchedTransactionsSearchMode searchMode;

    /**
     * Gets the value of the externalReference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalReference() {
        return externalReference;
    }

    /**
     * Sets the value of the externalReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalReference(String value) {
        this.externalReference = value;
    }

    /**
     * Gets the value of the searchMode property.
     * 
     * @return
     *     possible object is
     *     {@link GetMatchedTransactionsSearchMode }
     *     
     */
    public GetMatchedTransactionsSearchMode getSearchMode() {
        return searchMode;
    }

    /**
     * Sets the value of the searchMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetMatchedTransactionsSearchMode }
     *     
     */
    public void setSearchMode(GetMatchedTransactionsSearchMode value) {
        this.searchMode = value;
    }

}
