
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeCustomerEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeCustomerEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProbeAccountEntity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeAccountEntity" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeCustomerEntity", propOrder = {
    "number",
    "custSerno",
    "probeAccountEntity"
})
public class ProbeCustomerEntity {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "CustSerno")
    protected String custSerno;
    @XmlElement(name = "ProbeAccountEntity")
    protected List<ProbeAccountEntity> probeAccountEntity;

    /**
     * Gets the value of the number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the value of the number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumber(String value) {
        this.number = value;
    }

    /**
     * Gets the value of the custSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustSerno() {
        return custSerno;
    }

    /**
     * Sets the value of the custSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustSerno(String value) {
        this.custSerno = value;
    }

    /**
     * Gets the value of the probeAccountEntity property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the probeAccountEntity property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProbeAccountEntity().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProbeAccountEntity }
     * 
     * 
     */
    public List<ProbeAccountEntity> getProbeAccountEntity() {
        if (probeAccountEntity == null) {
            probeAccountEntity = new ArrayList<ProbeAccountEntity>();
        }
        return this.probeAccountEntity;
    }

}
