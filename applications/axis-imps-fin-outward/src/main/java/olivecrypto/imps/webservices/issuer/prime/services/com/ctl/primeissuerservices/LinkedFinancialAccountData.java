
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LinkedFinancialAccountData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="LinkedFinancialAccountData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RewardAccountSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="FinancialAccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LinkedFinancialAccountData", propOrder = {
    "rewardAccountSerno",
    "financialAccountNumber"
})
public class LinkedFinancialAccountData {

    @XmlElement(name = "RewardAccountSerno")
    protected long rewardAccountSerno;
    @XmlElement(name = "FinancialAccountNumber")
    protected String financialAccountNumber;

    /**
     * Gets the value of the rewardAccountSerno property.
     * 
     */
    public long getRewardAccountSerno() {
        return rewardAccountSerno;
    }

    /**
     * Sets the value of the rewardAccountSerno property.
     * 
     */
    public void setRewardAccountSerno(long value) {
        this.rewardAccountSerno = value;
    }

    /**
     * Gets the value of the financialAccountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFinancialAccountNumber() {
        return financialAccountNumber;
    }

    /**
     * Sets the value of the financialAccountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFinancialAccountNumber(String value) {
        this.financialAccountNumber = value;
    }

}
