
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LoadBridgeXmlErrorsEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="LoadBridgeXmlErrorsEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Applicationserno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Entityname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Entityserno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Errordescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Errorcode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Responseid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LoadBridgeXmlErrorsEntity", propOrder = {
    "applicationserno",
    "entityname",
    "entityserno",
    "errordescription",
    "errorcode",
    "responseid"
})
public class LoadBridgeXmlErrorsEntity {

    @XmlElement(name = "Applicationserno", required = true)
    protected NullableInt64 applicationserno;
    @XmlElement(name = "Entityname")
    protected String entityname;
    @XmlElement(name = "Entityserno", required = true)
    protected NullableInt64 entityserno;
    @XmlElement(name = "Errordescription")
    protected String errordescription;
    @XmlElement(name = "Errorcode")
    protected String errorcode;
    @XmlElement(name = "Responseid")
    protected String responseid;

    /**
     * Gets the value of the applicationserno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getApplicationserno() {
        return applicationserno;
    }

    /**
     * Gets the value of the entityname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityname() {
        return entityname;
    }

    /**
     * Gets the value of the entityserno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getEntityserno() {
        return entityserno;
    }

    /**
     * Gets the value of the errorcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getErrorcode() {
        return errorcode;
    }

    /**
     * Gets the value of the errordescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getErrordescription() {
        return errordescription;
    }

    /**
     * Gets the value of the responseid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResponseid() {
        return responseid;
    }

    /**
     * Sets the value of the applicationserno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setApplicationserno(NullableInt64 value) {
        this.applicationserno = value;
    }

    /**
     * Sets the value of the entityname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityname(String value) {
        this.entityname = value;
    }

    /**
     * Sets the value of the entityserno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setEntityserno(NullableInt64 value) {
        this.entityserno = value;
    }

    /**
     * Sets the value of the errorcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setErrorcode(String value) {
        this.errorcode = value;
    }

    /**
     * Sets the value of the errordescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setErrordescription(String value) {
        this.errordescription = value;
    }

    /**
     * Sets the value of the responseid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResponseid(String value) {
        this.responseid = value;
    }

}
