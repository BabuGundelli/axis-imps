
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RepaymentPlanMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanMaintenanceReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RepaymentPlanPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanMaintenanceAction"/>
 *         &lt;element name="RepaymentPlan" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepaymentPlanMaintenanceRequest", propOrder = {
    "reference",
    "number",
    "repaymentPlanPartitionKey",
    "action",
    "repaymentPlan"
})
public class RepaymentPlanMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected RepaymentPlanMaintenanceReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "RepaymentPlanPartitionKey", required = true, type = Long.class, nillable = true)
    protected Long repaymentPlanPartitionKey;
    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected RepaymentPlanMaintenanceAction action;
    @XmlElement(name = "RepaymentPlan")
    protected RepaymentPlanData repaymentPlan;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link RepaymentPlanMaintenanceReference }
     *     
     */
    public RepaymentPlanMaintenanceReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link RepaymentPlanMaintenanceReference }
     *     
     */
    public void setReference(RepaymentPlanMaintenanceReference value) {
        this.reference = value;
    }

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
     * Gets the value of the repaymentPlanPartitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRepaymentPlanPartitionKey() {
        return repaymentPlanPartitionKey;
    }

    /**
     * Sets the value of the repaymentPlanPartitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRepaymentPlanPartitionKey(Long value) {
        this.repaymentPlanPartitionKey = value;
    }

    /**
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link RepaymentPlanMaintenanceAction }
     *     
     */
    public RepaymentPlanMaintenanceAction getAction() {
        return action;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link RepaymentPlanMaintenanceAction }
     *     
     */
    public void setAction(RepaymentPlanMaintenanceAction value) {
        this.action = value;
    }

    /**
     * Gets the value of the repaymentPlan property.
     * 
     * @return
     *     possible object is
     *     {@link RepaymentPlanData }
     *     
     */
    public RepaymentPlanData getRepaymentPlan() {
        return repaymentPlan;
    }

    /**
     * Sets the value of the repaymentPlan property.
     * 
     * @param value
     *     allowed object is
     *     {@link RepaymentPlanData }
     *     
     */
    public void setRepaymentPlan(RepaymentPlanData value) {
        this.repaymentPlan = value;
    }

}
