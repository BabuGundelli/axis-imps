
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
 *         &lt;element name="GetStatisticsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetStatisticsResponse" minOccurs="0"/>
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
    "getStatisticsResult"
})
@XmlRootElement(name = "GetStatisticsResponse")
public class GetStatisticsResponse {

    @XmlElement(name = "GetStatisticsResult")
    protected GetStatisticsResponse2 getStatisticsResult;

    /**
     * Gets the value of the getStatisticsResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetStatisticsResponse2 }
     *     
     */
    public GetStatisticsResponse2 getGetStatisticsResult() {
        return getStatisticsResult;
    }

    /**
     * Sets the value of the getStatisticsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetStatisticsResponse2 }
     *     
     */
    public void setGetStatisticsResult(GetStatisticsResponse2 value) {
        this.getStatisticsResult = value;
    }

}
