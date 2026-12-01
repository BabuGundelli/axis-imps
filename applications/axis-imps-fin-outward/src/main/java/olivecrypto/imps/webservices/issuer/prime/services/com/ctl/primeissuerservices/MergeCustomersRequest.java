
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MergeCustomersRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="MergeCustomersRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="SourceCustomer" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MergeCustomerReference" minOccurs="0"/>
 *         &lt;element name="DestinationCustomer" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MergeCustomerReference" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MergeCustomersRequest", propOrder = {
    "sourceCustomer",
    "destinationCustomer"
})
public class MergeCustomersRequest
    extends APIArguments
{

    @XmlElement(name = "SourceCustomer")
    protected MergeCustomerReference sourceCustomer;
    @XmlElement(name = "DestinationCustomer")
    protected MergeCustomerReference destinationCustomer;

    /**
     * Gets the value of the sourceCustomer property.
     * 
     * @return
     *     possible object is
     *     {@link MergeCustomerReference }
     *     
     */
    public MergeCustomerReference getSourceCustomer() {
        return sourceCustomer;
    }

    /**
     * Sets the value of the sourceCustomer property.
     * 
     * @param value
     *     allowed object is
     *     {@link MergeCustomerReference }
     *     
     */
    public void setSourceCustomer(MergeCustomerReference value) {
        this.sourceCustomer = value;
    }

    /**
     * Gets the value of the destinationCustomer property.
     * 
     * @return
     *     possible object is
     *     {@link MergeCustomerReference }
     *     
     */
    public MergeCustomerReference getDestinationCustomer() {
        return destinationCustomer;
    }

    /**
     * Sets the value of the destinationCustomer property.
     * 
     * @param value
     *     allowed object is
     *     {@link MergeCustomerReference }
     *     
     */
    public void setDestinationCustomer(MergeCustomerReference value) {
        this.destinationCustomer = value;
    }

}
