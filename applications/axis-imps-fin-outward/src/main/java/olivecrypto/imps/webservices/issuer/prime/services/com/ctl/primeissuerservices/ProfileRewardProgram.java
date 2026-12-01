
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileRewardProgram complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProfileRewardProgram">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RewardSerno" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Life" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ValidFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValidTo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InitialPoints" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="MinActivity" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="IgnoreFirst" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="MaxPoints" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="SegmentBy" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PointsTarget" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="TargetPointsBonus" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="TrxnTarget" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="TargetTrxnBonus" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AccumulationCycle" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RewardAccumulationCycle" minOccurs="0"/>
 *         &lt;element name="MinimumTrxnAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MaximumPointsPerTransaction" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="UsedFor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CutOffPeriod" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="CalendarName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CalendarType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardPointComponents" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRewardPointDetails" minOccurs="0"/>
 *         &lt;element name="InitialPointEvent" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InitialPointsForFirstEntityOnly" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="InitialPointsExcludeFromEvaluation" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProfileRewardProgram", propOrder = {
    "rewardSerno",
    "description",
    "reasonCode",
    "life",
    "validFrom",
    "validTo",
    "initialPoints",
    "minActivity",
    "ignoreFirst",
    "maxPoints",
    "segmentBy",
    "pointsTarget",
    "targetPointsBonus",
    "trxnTarget",
    "targetTrxnBonus",
    "accumulationCycle",
    "minimumTrxnAmount",
    "maximumPointsPerTransaction",
    "usedFor",
    "cutOffPeriod",
    "calendarName",
    "calendarType",
    "rewardPointComponents",
    "initialPointEvent",
    "initialPointsForFirstEntityOnly",
    "initialPointsExcludeFromEvaluation"
})
public class ProfileRewardProgram {

    @XmlElement(name = "RewardSerno")
    protected int rewardSerno;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "ReasonCode")
    protected String reasonCode;
    @XmlElement(name = "Life")
    protected int life;
    @XmlElement(name = "ValidFrom")
    protected String validFrom;
    @XmlElement(name = "ValidTo")
    protected String validTo;
    @XmlElement(name = "InitialPoints")
    protected int initialPoints;
    @XmlElement(name = "MinActivity")
    protected int minActivity;
    @XmlElement(name = "IgnoreFirst")
    protected int ignoreFirst;
    @XmlElement(name = "MaxPoints")
    protected int maxPoints;
    @XmlElement(name = "SegmentBy")
    protected int segmentBy;
    @XmlElement(name = "PointsTarget")
    protected int pointsTarget;
    @XmlElement(name = "TargetPointsBonus")
    protected int targetPointsBonus;
    @XmlElement(name = "TrxnTarget")
    protected int trxnTarget;
    @XmlElement(name = "TargetTrxnBonus")
    protected int targetTrxnBonus;
    @XmlElement(name = "AccumulationCycle")
    protected RewardAccumulationCycle accumulationCycle;
    @XmlElement(name = "MinimumTrxnAmount", required = true)
    protected BigDecimal minimumTrxnAmount;
    @XmlElement(name = "MaximumPointsPerTransaction", required = true)
    protected BigDecimal maximumPointsPerTransaction;
    @XmlElement(name = "UsedFor")
    protected String usedFor;
    @XmlElement(name = "CutOffPeriod", required = true)
    protected NullableInt16 cutOffPeriod;
    @XmlElement(name = "CalendarName")
    protected String calendarName;
    @XmlElement(name = "CalendarType")
    protected String calendarType;
    @XmlElement(name = "RewardPointComponents")
    protected ArrayOfRewardPointDetails rewardPointComponents;
    @XmlElement(name = "InitialPointEvent")
    protected int initialPointEvent;
    @XmlElement(name = "InitialPointsForFirstEntityOnly")
    protected boolean initialPointsForFirstEntityOnly;
    @XmlElement(name = "InitialPointsExcludeFromEvaluation")
    protected int initialPointsExcludeFromEvaluation;

    /**
     * Gets the value of the rewardSerno property.
     * 
     */
    public int getRewardSerno() {
        return rewardSerno;
    }

    /**
     * Sets the value of the rewardSerno property.
     * 
     */
    public void setRewardSerno(int value) {
        this.rewardSerno = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the reasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReasonCode() {
        return reasonCode;
    }

    /**
     * Sets the value of the reasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReasonCode(String value) {
        this.reasonCode = value;
    }

    /**
     * Gets the value of the life property.
     * 
     */
    public int getLife() {
        return life;
    }

    /**
     * Sets the value of the life property.
     * 
     */
    public void setLife(int value) {
        this.life = value;
    }

    /**
     * Gets the value of the validFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValidFrom() {
        return validFrom;
    }

    /**
     * Sets the value of the validFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValidFrom(String value) {
        this.validFrom = value;
    }

    /**
     * Gets the value of the validTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValidTo() {
        return validTo;
    }

    /**
     * Sets the value of the validTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValidTo(String value) {
        this.validTo = value;
    }

    /**
     * Gets the value of the initialPoints property.
     * 
     */
    public int getInitialPoints() {
        return initialPoints;
    }

    /**
     * Sets the value of the initialPoints property.
     * 
     */
    public void setInitialPoints(int value) {
        this.initialPoints = value;
    }

    /**
     * Gets the value of the minActivity property.
     * 
     */
    public int getMinActivity() {
        return minActivity;
    }

    /**
     * Sets the value of the minActivity property.
     * 
     */
    public void setMinActivity(int value) {
        this.minActivity = value;
    }

    /**
     * Gets the value of the ignoreFirst property.
     * 
     */
    public int getIgnoreFirst() {
        return ignoreFirst;
    }

    /**
     * Sets the value of the ignoreFirst property.
     * 
     */
    public void setIgnoreFirst(int value) {
        this.ignoreFirst = value;
    }

    /**
     * Gets the value of the maxPoints property.
     * 
     */
    public int getMaxPoints() {
        return maxPoints;
    }

    /**
     * Sets the value of the maxPoints property.
     * 
     */
    public void setMaxPoints(int value) {
        this.maxPoints = value;
    }

    /**
     * Gets the value of the segmentBy property.
     * 
     */
    public int getSegmentBy() {
        return segmentBy;
    }

    /**
     * Sets the value of the segmentBy property.
     * 
     */
    public void setSegmentBy(int value) {
        this.segmentBy = value;
    }

    /**
     * Gets the value of the pointsTarget property.
     * 
     */
    public int getPointsTarget() {
        return pointsTarget;
    }

    /**
     * Sets the value of the pointsTarget property.
     * 
     */
    public void setPointsTarget(int value) {
        this.pointsTarget = value;
    }

    /**
     * Gets the value of the targetPointsBonus property.
     * 
     */
    public int getTargetPointsBonus() {
        return targetPointsBonus;
    }

    /**
     * Sets the value of the targetPointsBonus property.
     * 
     */
    public void setTargetPointsBonus(int value) {
        this.targetPointsBonus = value;
    }

    /**
     * Gets the value of the trxnTarget property.
     * 
     */
    public int getTrxnTarget() {
        return trxnTarget;
    }

    /**
     * Sets the value of the trxnTarget property.
     * 
     */
    public void setTrxnTarget(int value) {
        this.trxnTarget = value;
    }

    /**
     * Gets the value of the targetTrxnBonus property.
     * 
     */
    public int getTargetTrxnBonus() {
        return targetTrxnBonus;
    }

    /**
     * Sets the value of the targetTrxnBonus property.
     * 
     */
    public void setTargetTrxnBonus(int value) {
        this.targetTrxnBonus = value;
    }

    /**
     * Gets the value of the accumulationCycle property.
     * 
     * @return
     *     possible object is
     *     {@link RewardAccumulationCycle }
     *     
     */
    public RewardAccumulationCycle getAccumulationCycle() {
        return accumulationCycle;
    }

    /**
     * Sets the value of the accumulationCycle property.
     * 
     * @param value
     *     allowed object is
     *     {@link RewardAccumulationCycle }
     *     
     */
    public void setAccumulationCycle(RewardAccumulationCycle value) {
        this.accumulationCycle = value;
    }

    /**
     * Gets the value of the minimumTrxnAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumTrxnAmount() {
        return minimumTrxnAmount;
    }

    /**
     * Sets the value of the minimumTrxnAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumTrxnAmount(BigDecimal value) {
        this.minimumTrxnAmount = value;
    }

    /**
     * Gets the value of the maximumPointsPerTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMaximumPointsPerTransaction() {
        return maximumPointsPerTransaction;
    }

    /**
     * Sets the value of the maximumPointsPerTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMaximumPointsPerTransaction(BigDecimal value) {
        this.maximumPointsPerTransaction = value;
    }

    /**
     * Gets the value of the usedFor property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsedFor() {
        return usedFor;
    }

    /**
     * Sets the value of the usedFor property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsedFor(String value) {
        this.usedFor = value;
    }

    /**
     * Gets the value of the cutOffPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getCutOffPeriod() {
        return cutOffPeriod;
    }

    /**
     * Sets the value of the cutOffPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setCutOffPeriod(NullableInt16 value) {
        this.cutOffPeriod = value;
    }

    /**
     * Gets the value of the calendarName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCalendarName() {
        return calendarName;
    }

    /**
     * Sets the value of the calendarName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCalendarName(String value) {
        this.calendarName = value;
    }

    /**
     * Gets the value of the calendarType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCalendarType() {
        return calendarType;
    }

    /**
     * Sets the value of the calendarType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCalendarType(String value) {
        this.calendarType = value;
    }

    /**
     * Gets the value of the rewardPointComponents property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRewardPointDetails }
     *     
     */
    public ArrayOfRewardPointDetails getRewardPointComponents() {
        return rewardPointComponents;
    }

    /**
     * Sets the value of the rewardPointComponents property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRewardPointDetails }
     *     
     */
    public void setRewardPointComponents(ArrayOfRewardPointDetails value) {
        this.rewardPointComponents = value;
    }

    /**
     * Gets the value of the initialPointEvent property.
     * 
     */
    public int getInitialPointEvent() {
        return initialPointEvent;
    }

    /**
     * Sets the value of the initialPointEvent property.
     * 
     */
    public void setInitialPointEvent(int value) {
        this.initialPointEvent = value;
    }

    /**
     * Gets the value of the initialPointsForFirstEntityOnly property.
     * 
     */
    public boolean isInitialPointsForFirstEntityOnly() {
        return initialPointsForFirstEntityOnly;
    }

    /**
     * Sets the value of the initialPointsForFirstEntityOnly property.
     * 
     */
    public void setInitialPointsForFirstEntityOnly(boolean value) {
        this.initialPointsForFirstEntityOnly = value;
    }

    /**
     * Gets the value of the initialPointsExcludeFromEvaluation property.
     * 
     */
    public int getInitialPointsExcludeFromEvaluation() {
        return initialPointsExcludeFromEvaluation;
    }

    /**
     * Sets the value of the initialPointsExcludeFromEvaluation property.
     * 
     */
    public void setInitialPointsExcludeFromEvaluation(int value) {
        this.initialPointsExcludeFromEvaluation = value;
    }

}
