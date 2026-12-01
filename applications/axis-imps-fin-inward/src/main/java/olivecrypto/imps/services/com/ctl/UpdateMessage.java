
package olivecrypto.imps.services.com.ctl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for UpdateMessage complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="UpdateMessage">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Entityname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Entitynumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Entityserno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Fieldname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Fieldtype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Fieldvalue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "UpdateMessage", propOrder = {
    "entityname",
    "entitynumber",
    "entityserno",
    "fieldname",
    "fieldtype",
    "fieldvalue"
})
public class UpdateMessage {

    @XmlElement(name = "Entityname")
    protected String entityname;
    @XmlElement(name = "Entitynumber")
    protected String entitynumber;
    @XmlElement(name = "Entityserno")
    protected long entityserno;
    @XmlElement(name = "Fieldname")
    protected String fieldname;
    @XmlElement(name = "Fieldtype")
    protected String fieldtype;
    @XmlElement(name = "Fieldvalue")
    protected String fieldvalue;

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
     * Gets the value of the entitynumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntitynumber() {
        return entitynumber;
    }

    /**
     * Sets the value of the entitynumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntitynumber(String value) {
        this.entitynumber = value;
    }

    /**
     * Gets the value of the entityserno property.
     * 
     */
    public long getEntityserno() {
        return entityserno;
    }

    /**
     * Sets the value of the entityserno property.
     * 
     */
    public void setEntityserno(long value) {
        this.entityserno = value;
    }

    /**
     * Gets the value of the fieldname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldname() {
        return fieldname;
    }

    /**
     * Sets the value of the fieldname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldname(String value) {
        this.fieldname = value;
    }

    /**
     * Gets the value of the fieldtype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldtype() {
        return fieldtype;
    }

    /**
     * Sets the value of the fieldtype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldtype(String value) {
        this.fieldtype = value;
    }

    /**
     * Gets the value of the fieldvalue property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFieldvalue() {
        return fieldvalue;
    }

    /**
     * Sets the value of the fieldvalue property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFieldvalue(String value) {
        this.fieldvalue = value;
    }

}
