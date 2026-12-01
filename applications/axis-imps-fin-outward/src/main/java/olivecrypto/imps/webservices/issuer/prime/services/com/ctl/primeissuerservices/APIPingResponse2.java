
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for APIPingResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="APIPingResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="WebResponseTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AppServerResponseTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DatabaseResponseTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Versions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfVersionInfo" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "APIPingResponse", propOrder = {
    "webResponseTime",
    "appServerResponseTime",
    "databaseResponseTime",
    "versions"
})
public class APIPingResponse2
    extends APIResponse
{

    @XmlElement(name = "WebResponseTime")
    protected String webResponseTime;
    @XmlElement(name = "AppServerResponseTime")
    protected String appServerResponseTime;
    @XmlElement(name = "DatabaseResponseTime")
    protected String databaseResponseTime;
    @XmlElement(name = "Versions")
    protected ArrayOfVersionInfo versions;

    /**
     * Gets the value of the webResponseTime property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWebResponseTime() {
        return webResponseTime;
    }

    /**
     * Sets the value of the webResponseTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWebResponseTime(String value) {
        this.webResponseTime = value;
    }

    /**
     * Gets the value of the appServerResponseTime property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAppServerResponseTime() {
        return appServerResponseTime;
    }

    /**
     * Sets the value of the appServerResponseTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAppServerResponseTime(String value) {
        this.appServerResponseTime = value;
    }

    /**
     * Gets the value of the databaseResponseTime property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDatabaseResponseTime() {
        return databaseResponseTime;
    }

    /**
     * Sets the value of the databaseResponseTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDatabaseResponseTime(String value) {
        this.databaseResponseTime = value;
    }

    /**
     * Gets the value of the versions property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfVersionInfo }
     *     
     */
    public ArrayOfVersionInfo getVersions() {
        return versions;
    }

    /**
     * Sets the value of the versions property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfVersionInfo }
     *     
     */
    public void setVersions(ArrayOfVersionInfo value) {
        this.versions = value;
    }

}
