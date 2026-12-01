
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RepaymentPlanData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OnCreateStGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OnExitStGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OnBreachStGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EscalateToCollType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InterestProfile" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanInterestProfile" minOccurs="0"/>
 *         &lt;element name="ExitBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="AllowPaymentFreeMonth" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="UseLastCycleIndefinitely" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="SendMailers" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="Comments" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CycleDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRepaymentPlanCycle" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepaymentPlanData", propOrder = {
    "onCreateStGeneral",
    "onExitStGeneral",
    "onBreachStGeneral",
    "escalateToCollType",
    "interestProfile",
    "exitBalance",
    "allowPaymentFreeMonth",
    "useLastCycleIndefinitely",
    "sendMailers",
    "comments",
    "cycleDetails"
})
@XmlSeeAlso({
    RepaymentPlan.class
})
public class RepaymentPlanData {

    @XmlElement(name = "OnCreateStGeneral")
    protected String onCreateStGeneral;
    @XmlElement(name = "OnExitStGeneral")
    protected String onExitStGeneral;
    @XmlElement(name = "OnBreachStGeneral")
    protected String onBreachStGeneral;
    @XmlElement(name = "EscalateToCollType")
    protected String escalateToCollType;
    @XmlElement(name = "InterestProfile")
    protected RepaymentPlanInterestProfile interestProfile;
    @XmlElement(name = "ExitBalance", required = true, nillable = true)
    protected BigDecimal exitBalance;
    @XmlElement(name = "AllowPaymentFreeMonth")
    protected boolean allowPaymentFreeMonth;
    @XmlElement(name = "UseLastCycleIndefinitely")
    protected boolean useLastCycleIndefinitely;
    @XmlElement(name = "SendMailers")
    protected boolean sendMailers;
    @XmlElement(name = "Comments")
    protected String comments;
    @XmlElement(name = "CycleDetails")
    protected ArrayOfRepaymentPlanCycle cycleDetails;

    /**
     * Gets the value of the onCreateStGeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOnCreateStGeneral() {
        return onCreateStGeneral;
    }

    /**
     * Sets the value of the onCreateStGeneral property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOnCreateStGeneral(String value) {
        this.onCreateStGeneral = value;
    }

    /**
     * Gets the value of the onExitStGeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOnExitStGeneral() {
        return onExitStGeneral;
    }

    /**
     * Sets the value of the onExitStGeneral property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOnExitStGeneral(String value) {
        this.onExitStGeneral = value;
    }

    /**
     * Gets the value of the onBreachStGeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOnBreachStGeneral() {
        return onBreachStGeneral;
    }

    /**
     * Sets the value of the onBreachStGeneral property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOnBreachStGeneral(String value) {
        this.onBreachStGeneral = value;
    }

    /**
     * Gets the value of the escalateToCollType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEscalateToCollType() {
        return escalateToCollType;
    }

    /**
     * Sets the value of the escalateToCollType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEscalateToCollType(String value) {
        this.escalateToCollType = value;
    }

    /**
     * Gets the value of the interestProfile property.
     * 
     * @return
     *     possible object is
     *     {@link RepaymentPlanInterestProfile }
     *     
     */
    public RepaymentPlanInterestProfile getInterestProfile() {
        return interestProfile;
    }

    /**
     * Sets the value of the interestProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link RepaymentPlanInterestProfile }
     *     
     */
    public void setInterestProfile(RepaymentPlanInterestProfile value) {
        this.interestProfile = value;
    }

    /**
     * Gets the value of the exitBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getExitBalance() {
        return exitBalance;
    }

    /**
     * Sets the value of the exitBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setExitBalance(BigDecimal value) {
        this.exitBalance = value;
    }

    /**
     * Gets the value of the allowPaymentFreeMonth property.
     * 
     */
    public boolean isAllowPaymentFreeMonth() {
        return allowPaymentFreeMonth;
    }

    /**
     * Sets the value of the allowPaymentFreeMonth property.
     * 
     */
    public void setAllowPaymentFreeMonth(boolean value) {
        this.allowPaymentFreeMonth = value;
    }

    /**
     * Gets the value of the useLastCycleIndefinitely property.
     * 
     */
    public boolean isUseLastCycleIndefinitely() {
        return useLastCycleIndefinitely;
    }

    /**
     * Sets the value of the useLastCycleIndefinitely property.
     * 
     */
    public void setUseLastCycleIndefinitely(boolean value) {
        this.useLastCycleIndefinitely = value;
    }

    /**
     * Gets the value of the sendMailers property.
     * 
     */
    public boolean isSendMailers() {
        return sendMailers;
    }

    /**
     * Sets the value of the sendMailers property.
     * 
     */
    public void setSendMailers(boolean value) {
        this.sendMailers = value;
    }

    /**
     * Gets the value of the comments property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComments() {
        return comments;
    }

    /**
     * Sets the value of the comments property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComments(String value) {
        this.comments = value;
    }

    /**
     * Gets the value of the cycleDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRepaymentPlanCycle }
     *     
     */
    public ArrayOfRepaymentPlanCycle getCycleDetails() {
        return cycleDetails;
    }

    /**
     * Sets the value of the cycleDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRepaymentPlanCycle }
     *     
     */
    public void setCycleDetails(ArrayOfRepaymentPlanCycle value) {
        this.cycleDetails = value;
    }

}
