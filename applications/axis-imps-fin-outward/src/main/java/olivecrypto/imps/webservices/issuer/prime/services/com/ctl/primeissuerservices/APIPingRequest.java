
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for APIPingRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="APIPingRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="ReturnOracleAPIVersions" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "APIPingRequest", propOrder = {
    "returnOracleAPIVersions"
})
public class APIPingRequest
    extends APIArguments
{

    @XmlElement(name = "ReturnOracleAPIVersions")
    protected boolean returnOracleAPIVersions;

    /**
     * Gets the value of the returnOracleAPIVersions property.
     * 
     */
    public boolean isReturnOracleAPIVersions() {
        return returnOracleAPIVersions;
    }

    /**
     * Sets the value of the returnOracleAPIVersions property.
     * 
     */
    public void setReturnOracleAPIVersions(boolean value) {
        this.returnOracleAPIVersions = value;
    }

}
