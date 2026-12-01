
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RewardAccumulationCycle complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RewardAccumulationCycle">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SameAsStatement" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="Immediate" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="CycleDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementCyclingDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RewardAccumulationCycle", propOrder = {
    "sameAsStatement",
    "immediate",
    "cycleDetails"
})
public class RewardAccumulationCycle {

    @XmlElement(name = "SameAsStatement")
    protected boolean sameAsStatement;
    @XmlElement(name = "Immediate")
    protected boolean immediate;
    @XmlElement(name = "CycleDetails")
    protected StatementCyclingDetails cycleDetails;

    /**
     * Gets the value of the sameAsStatement property.
     * 
     */
    public boolean isSameAsStatement() {
        return sameAsStatement;
    }

    /**
     * Sets the value of the sameAsStatement property.
     * 
     */
    public void setSameAsStatement(boolean value) {
        this.sameAsStatement = value;
    }

    /**
     * Gets the value of the immediate property.
     * 
     */
    public boolean isImmediate() {
        return immediate;
    }

    /**
     * Sets the value of the immediate property.
     * 
     */
    public void setImmediate(boolean value) {
        this.immediate = value;
    }

    /**
     * Gets the value of the cycleDetails property.
     * 
     * @return
     *     possible object is
     *     {@link StatementCyclingDetails }
     *     
     */
    public StatementCyclingDetails getCycleDetails() {
        return cycleDetails;
    }

    /**
     * Sets the value of the cycleDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementCyclingDetails }
     *     
     */
    public void setCycleDetails(StatementCyclingDetails value) {
        this.cycleDetails = value;
    }

}
