
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExecutionTrackingRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ExecutionTrackingRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="TrackingKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DetailLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ExecutionTrackingDetailLevel"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExecutionTrackingRequest", propOrder = {
    "trackingKey",
    "detailLevel"
})
public class ExecutionTrackingRequest
    extends APIArguments
{

    @XmlElement(name = "TrackingKey")
    protected String trackingKey;
    @XmlElement(name = "DetailLevel", required = true)
    @XmlSchemaType(name = "string")
    protected ExecutionTrackingDetailLevel detailLevel;

    /**
     * Gets the value of the trackingKey property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrackingKey() {
        return trackingKey;
    }

    /**
     * Sets the value of the trackingKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrackingKey(String value) {
        this.trackingKey = value;
    }

    /**
     * Gets the value of the detailLevel property.
     * 
     * @return
     *     possible object is
     *     {@link ExecutionTrackingDetailLevel }
     *     
     */
    public ExecutionTrackingDetailLevel getDetailLevel() {
        return detailLevel;
    }

    /**
     * Sets the value of the detailLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExecutionTrackingDetailLevel }
     *     
     */
    public void setDetailLevel(ExecutionTrackingDetailLevel value) {
        this.detailLevel = value;
    }

}
