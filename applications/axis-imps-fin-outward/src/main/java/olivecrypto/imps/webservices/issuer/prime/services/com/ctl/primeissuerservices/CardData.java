
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CardData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CardReplacedBy" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardReplacedFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardReplacedBySerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="CardReplacedFromSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="OrderType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OrderDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CardData", propOrder = {
    "cardReplacedBy",
    "cardReplacedFrom",
    "cardReplacedBySerno",
    "cardReplacedFromSerno",
    "orderType",
    "orderDate"
})
public class CardData {

    @XmlElement(name = "CardReplacedBy")
    protected String cardReplacedBy;
    @XmlElement(name = "CardReplacedFrom")
    protected String cardReplacedFrom;
    @XmlElement(name = "CardReplacedBySerno")
    protected long cardReplacedBySerno;
    @XmlElement(name = "CardReplacedFromSerno")
    protected long cardReplacedFromSerno;
    @XmlElement(name = "OrderType")
    protected String orderType;
    @XmlElement(name = "OrderDate")
    protected String orderDate;

    /**
     * Gets the value of the cardReplacedBy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardReplacedBy() {
        return cardReplacedBy;
    }

    /**
     * Sets the value of the cardReplacedBy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardReplacedBy(String value) {
        this.cardReplacedBy = value;
    }

    /**
     * Gets the value of the cardReplacedFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardReplacedFrom() {
        return cardReplacedFrom;
    }

    /**
     * Sets the value of the cardReplacedFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardReplacedFrom(String value) {
        this.cardReplacedFrom = value;
    }

    /**
     * Gets the value of the cardReplacedBySerno property.
     * 
     */
    public long getCardReplacedBySerno() {
        return cardReplacedBySerno;
    }

    /**
     * Sets the value of the cardReplacedBySerno property.
     * 
     */
    public void setCardReplacedBySerno(long value) {
        this.cardReplacedBySerno = value;
    }

    /**
     * Gets the value of the cardReplacedFromSerno property.
     * 
     */
    public long getCardReplacedFromSerno() {
        return cardReplacedFromSerno;
    }

    /**
     * Sets the value of the cardReplacedFromSerno property.
     * 
     */
    public void setCardReplacedFromSerno(long value) {
        this.cardReplacedFromSerno = value;
    }

    /**
     * Gets the value of the orderType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrderType() {
        return orderType;
    }

    /**
     * Sets the value of the orderType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrderType(String value) {
        this.orderType = value;
    }

    /**
     * Gets the value of the orderDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrderDate() {
        return orderDate;
    }

    /**
     * Sets the value of the orderDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrderDate(String value) {
        this.orderDate = value;
    }

}
