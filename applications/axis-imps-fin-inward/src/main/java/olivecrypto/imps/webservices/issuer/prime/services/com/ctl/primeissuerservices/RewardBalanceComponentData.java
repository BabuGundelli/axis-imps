
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RewardBalanceComponentData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RewardBalanceComponentData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BalanceReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BalanceDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PointsValue" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RewardBalanceComponentData", propOrder = {
    "balanceReasonCode",
    "balanceDescription",
    "pointsValue"
})
public class RewardBalanceComponentData {

    @XmlElement(name = "BalanceReasonCode")
    protected String balanceReasonCode;
    @XmlElement(name = "BalanceDescription")
    protected String balanceDescription;
    @XmlElement(name = "PointsValue", required = true)
    protected BigDecimal pointsValue;

    /**
     * Gets the value of the balanceReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBalanceReasonCode() {
        return balanceReasonCode;
    }

    /**
     * Sets the value of the balanceReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBalanceReasonCode(String value) {
        this.balanceReasonCode = value;
    }

    /**
     * Gets the value of the balanceDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBalanceDescription() {
        return balanceDescription;
    }

    /**
     * Sets the value of the balanceDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBalanceDescription(String value) {
        this.balanceDescription = value;
    }

    /**
     * Gets the value of the pointsValue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsValue() {
        return pointsValue;
    }

    /**
     * Sets the value of the pointsValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsValue(BigDecimal value) {
        this.pointsValue = value;
    }

}
