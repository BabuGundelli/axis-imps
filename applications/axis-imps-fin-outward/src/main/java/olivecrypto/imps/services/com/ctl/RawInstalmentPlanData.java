
package olivecrypto.imps.services.com.ctl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RawInstalmentPlanData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RawInstalmentPlanData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Institutionid" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="Serno" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="Shortcode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Descriptionstringid" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="Planpriority" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Active" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Instalmenttype" type="{CTL.COM.Services}NullableInt16"/>
 *         &lt;element name="Allowedtrxntypes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Minamount" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Maxamount" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Minrepayment" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Numinstalments" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Validfromdate" type="{CTL.COM.Services}NullableDateTime"/>
 *         &lt;element name="Validtodate" type="{CTL.COM.Services}NullableDateTime"/>
 *         &lt;element name="Onus" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Createindepinstalment" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Lastrepaymentdiffers" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Acquirerinstalmentwins" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Commissionreductionrate" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Onepaymenttomerchant" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Delaypaymentby" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Merchantpaymentperiod" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Interestrate" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Interestratecoefficient" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Interestratedays" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Interestanchordateind" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Interestfreecycles" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Delayfirsttransferby" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Delaychargeby" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="PaymentAllocation" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PaymentDueOption" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="MinDueOption" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InterestBaseDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Instalmentperiod" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Apr" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Fixedduedate" type="{CTL.COM.Services}NullableDateTime"/>
 *         &lt;element name="Interestcalculationmethod" type="{CTL.COM.Services}NullableInt16"/>
 *         &lt;element name="Usedforcampaigns" type="{CTL.COM.Services}NullableInt16"/>
 *         &lt;element name="Interestrefundmethodonaccl" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Separatetrxns" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Stickamrttrxntostmtcycle" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="OtbAffectedByPrincipalOnly" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AccelerateWithSingleRepayment" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ExpiryOnCycle" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InterestAddToBalance" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="InterestAllocation" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InterestReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PlanTypeShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PlanGroupShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PlanTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PlanTypeNameStringID" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="MerchantGroupIndex" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="InstPlanLinkSerno" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="MinimumInstalmentsNumber" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="MaximumInstalmentsNumber" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Interestcycledays" type="{CTL.COM.Services}NullableInt16"/>
 *         &lt;element name="OverdueIntInSeparateTrxn" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="ChargeInterestOutPaidByDueDate" type="{CTL.COM.Services}NullableInt16"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RawInstalmentPlanData", propOrder = {
    "institutionid",
    "serno",
    "shortcode",
    "description",
    "descriptionstringid",
    "planpriority",
    "active",
    "instalmenttype",
    "allowedtrxntypes",
    "currency",
    "minamount",
    "maxamount",
    "minrepayment",
    "numinstalments",
    "validfromdate",
    "validtodate",
    "onus",
    "createindepinstalment",
    "lastrepaymentdiffers",
    "acquirerinstalmentwins",
    "commissionreductionrate",
    "onepaymenttomerchant",
    "delaypaymentby",
    "merchantpaymentperiod",
    "interestrate",
    "interestratecoefficient",
    "interestratedays",
    "interestanchordateind",
    "interestfreecycles",
    "delayfirsttransferby",
    "delaychargeby",
    "paymentAllocation",
    "paymentDueOption",
    "minDueOption",
    "interestBaseDate",
    "instalmentperiod",
    "apr",
    "fixedduedate",
    "interestcalculationmethod",
    "usedforcampaigns",
    "interestrefundmethodonaccl",
    "separatetrxns",
    "stickamrttrxntostmtcycle",
    "otbAffectedByPrincipalOnly",
    "accelerateWithSingleRepayment",
    "expiryOnCycle",
    "interestAddToBalance",
    "interestAllocation",
    "interestReasonCode",
    "planTypeShortCode",
    "planGroupShortCode",
    "planTypeName",
    "planTypeNameStringID",
    "merchantGroupIndex",
    "instPlanLinkSerno",
    "minimumInstalmentsNumber",
    "maximumInstalmentsNumber",
    "interestcycledays",
    "overdueIntInSeparateTrxn",
    "chargeInterestOutPaidByDueDate"
})
public class RawInstalmentPlanData {

    @XmlElement(name = "Institutionid", required = true)
    protected NullableInt64 institutionid;
    @XmlElement(name = "Serno", required = true)
    protected NullableInt64 serno;
    @XmlElement(name = "Shortcode")
    protected String shortcode;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "Descriptionstringid", required = true)
    protected NullableInt64 descriptionstringid;
    @XmlElement(name = "Planpriority", required = true)
    protected NullableInt32 planpriority;
    @XmlElement(name = "Active", required = true)
    protected NullableInt32 active;
    @XmlElement(name = "Instalmenttype", required = true)
    protected NullableInt16 instalmenttype;
    @XmlElement(name = "Allowedtrxntypes")
    protected String allowedtrxntypes;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "Minamount", required = true)
    protected NullableDecimal minamount;
    @XmlElement(name = "Maxamount", required = true)
    protected NullableDecimal maxamount;
    @XmlElement(name = "Minrepayment", required = true)
    protected NullableDecimal minrepayment;
    @XmlElement(name = "Numinstalments", required = true)
    protected NullableInt32 numinstalments;
    @XmlElement(name = "Validfromdate", required = true)
    protected NullableDateTime validfromdate;
    @XmlElement(name = "Validtodate", required = true)
    protected NullableDateTime validtodate;
    @XmlElement(name = "Onus", required = true)
    protected NullableInt32 onus;
    @XmlElement(name = "Createindepinstalment", required = true)
    protected NullableInt32 createindepinstalment;
    @XmlElement(name = "Lastrepaymentdiffers", required = true)
    protected NullableInt32 lastrepaymentdiffers;
    @XmlElement(name = "Acquirerinstalmentwins", required = true)
    protected NullableInt32 acquirerinstalmentwins;
    @XmlElement(name = "Commissionreductionrate", required = true)
    protected NullableDecimal commissionreductionrate;
    @XmlElement(name = "Onepaymenttomerchant", required = true)
    protected NullableInt32 onepaymenttomerchant;
    @XmlElement(name = "Delaypaymentby", required = true)
    protected NullableInt32 delaypaymentby;
    @XmlElement(name = "Merchantpaymentperiod", required = true)
    protected NullableInt32 merchantpaymentperiod;
    @XmlElement(name = "Interestrate", required = true)
    protected NullableDecimal interestrate;
    @XmlElement(name = "Interestratecoefficient", required = true)
    protected NullableDecimal interestratecoefficient;
    @XmlElement(name = "Interestratedays", required = true)
    protected NullableInt32 interestratedays;
    @XmlElement(name = "Interestanchordateind")
    protected String interestanchordateind;
    @XmlElement(name = "Interestfreecycles", required = true)
    protected NullableInt32 interestfreecycles;
    @XmlElement(name = "Delayfirsttransferby", required = true)
    protected NullableInt32 delayfirsttransferby;
    @XmlElement(name = "Delaychargeby", required = true)
    protected NullableInt32 delaychargeby;
    @XmlElement(name = "PaymentAllocation")
    protected int paymentAllocation;
    @XmlElement(name = "PaymentDueOption")
    protected int paymentDueOption;
    @XmlElement(name = "MinDueOption")
    protected int minDueOption;
    @XmlElement(name = "InterestBaseDate")
    protected String interestBaseDate;
    @XmlElement(name = "Instalmentperiod", required = true)
    protected NullableInt32 instalmentperiod;
    @XmlElement(name = "Apr", required = true)
    protected NullableDecimal apr;
    @XmlElement(name = "Fixedduedate", required = true)
    protected NullableDateTime fixedduedate;
    @XmlElement(name = "Interestcalculationmethod", required = true)
    protected NullableInt16 interestcalculationmethod;
    @XmlElement(name = "Usedforcampaigns", required = true)
    protected NullableInt16 usedforcampaigns;
    @XmlElement(name = "Interestrefundmethodonaccl")
    protected int interestrefundmethodonaccl;
    @XmlElement(name = "Separatetrxns")
    protected int separatetrxns;
    @XmlElement(name = "Stickamrttrxntostmtcycle")
    protected int stickamrttrxntostmtcycle;
    @XmlElement(name = "OtbAffectedByPrincipalOnly")
    protected int otbAffectedByPrincipalOnly;
    @XmlElement(name = "AccelerateWithSingleRepayment")
    protected int accelerateWithSingleRepayment;
    @XmlElement(name = "ExpiryOnCycle")
    protected int expiryOnCycle;
    @XmlElement(name = "InterestAddToBalance")
    protected boolean interestAddToBalance;
    @XmlElement(name = "InterestAllocation")
    protected int interestAllocation;
    @XmlElement(name = "InterestReasonCode")
    protected String interestReasonCode;
    @XmlElement(name = "PlanTypeShortCode")
    protected String planTypeShortCode;
    @XmlElement(name = "PlanGroupShortCode")
    protected String planGroupShortCode;
    @XmlElement(name = "PlanTypeName")
    protected String planTypeName;
    @XmlElement(name = "PlanTypeNameStringID", required = true)
    protected NullableInt64 planTypeNameStringID;
    @XmlElement(name = "MerchantGroupIndex", required = true)
    protected NullableInt32 merchantGroupIndex;
    @XmlElement(name = "InstPlanLinkSerno", required = true)
    protected NullableInt64 instPlanLinkSerno;
    @XmlElement(name = "MinimumInstalmentsNumber", required = true)
    protected NullableInt32 minimumInstalmentsNumber;
    @XmlElement(name = "MaximumInstalmentsNumber", required = true)
    protected NullableInt32 maximumInstalmentsNumber;
    @XmlElement(name = "Interestcycledays", required = true)
    protected NullableInt16 interestcycledays;
    @XmlElement(name = "OverdueIntInSeparateTrxn", required = true)
    protected NullableInt32 overdueIntInSeparateTrxn;
    @XmlElement(name = "ChargeInterestOutPaidByDueDate", required = true)
    protected NullableInt16 chargeInterestOutPaidByDueDate;

    /**
     * Gets the value of the accelerateWithSingleRepayment property.
     * 
     */
    public int getAccelerateWithSingleRepayment() {
        return accelerateWithSingleRepayment;
    }

    /**
     * Gets the value of the acquirerinstalmentwins property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAcquirerinstalmentwins() {
        return acquirerinstalmentwins;
    }

    /**
     * Gets the value of the active property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getActive() {
        return active;
    }

    /**
     * Gets the value of the allowedtrxntypes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAllowedtrxntypes() {
        return allowedtrxntypes;
    }

    /**
     * Gets the value of the apr property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getApr() {
        return apr;
    }

    /**
     * Gets the value of the chargeInterestOutPaidByDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getChargeInterestOutPaidByDueDate() {
        return chargeInterestOutPaidByDueDate;
    }

    /**
     * Gets the value of the commissionreductionrate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getCommissionreductionrate() {
        return commissionreductionrate;
    }

    /**
     * Gets the value of the createindepinstalment property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getCreateindepinstalment() {
        return createindepinstalment;
    }

    /**
     * Gets the value of the currency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Gets the value of the delaychargeby property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getDelaychargeby() {
        return delaychargeby;
    }

    /**
     * Gets the value of the delayfirsttransferby property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getDelayfirsttransferby() {
        return delayfirsttransferby;
    }

    /**
     * Gets the value of the delaypaymentby property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getDelaypaymentby() {
        return delaypaymentby;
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
     * Gets the value of the descriptionstringid property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getDescriptionstringid() {
        return descriptionstringid;
    }

    /**
     * Gets the value of the expiryOnCycle property.
     * 
     */
    public int getExpiryOnCycle() {
        return expiryOnCycle;
    }

    /**
     * Gets the value of the fixedduedate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getFixedduedate() {
        return fixedduedate;
    }

    /**
     * Gets the value of the instalmentperiod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInstalmentperiod() {
        return instalmentperiod;
    }

    /**
     * Gets the value of the instalmenttype property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getInstalmenttype() {
        return instalmenttype;
    }

    /**
     * Gets the value of the institutionid property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getInstitutionid() {
        return institutionid;
    }

    /**
     * Gets the value of the instPlanLinkSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getInstPlanLinkSerno() {
        return instPlanLinkSerno;
    }

    /**
     * Gets the value of the interestAllocation property.
     * 
     */
    public int getInterestAllocation() {
        return interestAllocation;
    }

    /**
     * Gets the value of the interestanchordateind property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterestanchordateind() {
        return interestanchordateind;
    }

    /**
     * Gets the value of the interestBaseDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterestBaseDate() {
        return interestBaseDate;
    }

    /**
     * Gets the value of the interestcalculationmethod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getInterestcalculationmethod() {
        return interestcalculationmethod;
    }

    /**
     * Gets the value of the interestcycledays property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getInterestcycledays() {
        return interestcycledays;
    }

    /**
     * Gets the value of the interestfreecycles property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInterestfreecycles() {
        return interestfreecycles;
    }

    /**
     * Gets the value of the interestrate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getInterestrate() {
        return interestrate;
    }

    /**
     * Gets the value of the interestratecoefficient property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getInterestratecoefficient() {
        return interestratecoefficient;
    }

    /**
     * Gets the value of the interestratedays property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInterestratedays() {
        return interestratedays;
    }

    /**
     * Gets the value of the interestReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterestReasonCode() {
        return interestReasonCode;
    }

    /**
     * Gets the value of the interestrefundmethodonaccl property.
     * 
     */
    public int getInterestrefundmethodonaccl() {
        return interestrefundmethodonaccl;
    }

    /**
     * Gets the value of the lastrepaymentdiffers property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getLastrepaymentdiffers() {
        return lastrepaymentdiffers;
    }

    /**
     * Gets the value of the maxamount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getMaxamount() {
        return maxamount;
    }

    /**
     * Gets the value of the maximumInstalmentsNumber property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getMaximumInstalmentsNumber() {
        return maximumInstalmentsNumber;
    }

    /**
     * Gets the value of the merchantGroupIndex property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getMerchantGroupIndex() {
        return merchantGroupIndex;
    }

    /**
     * Gets the value of the merchantpaymentperiod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getMerchantpaymentperiod() {
        return merchantpaymentperiod;
    }

    /**
     * Gets the value of the minamount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getMinamount() {
        return minamount;
    }

    /**
     * Gets the value of the minDueOption property.
     * 
     */
    public int getMinDueOption() {
        return minDueOption;
    }

    /**
     * Gets the value of the minimumInstalmentsNumber property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getMinimumInstalmentsNumber() {
        return minimumInstalmentsNumber;
    }

    /**
     * Gets the value of the minrepayment property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getMinrepayment() {
        return minrepayment;
    }

    /**
     * Gets the value of the numinstalments property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getNuminstalments() {
        return numinstalments;
    }

    /**
     * Gets the value of the onepaymenttomerchant property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getOnepaymenttomerchant() {
        return onepaymenttomerchant;
    }

    /**
     * Gets the value of the onus property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getOnus() {
        return onus;
    }

    /**
     * Gets the value of the otbAffectedByPrincipalOnly property.
     * 
     */
    public int getOtbAffectedByPrincipalOnly() {
        return otbAffectedByPrincipalOnly;
    }

    /**
     * Gets the value of the overdueIntInSeparateTrxn property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getOverdueIntInSeparateTrxn() {
        return overdueIntInSeparateTrxn;
    }

    /**
     * Gets the value of the paymentAllocation property.
     * 
     */
    public int getPaymentAllocation() {
        return paymentAllocation;
    }

    /**
     * Gets the value of the paymentDueOption property.
     * 
     */
    public int getPaymentDueOption() {
        return paymentDueOption;
    }

    /**
     * Gets the value of the planGroupShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanGroupShortCode() {
        return planGroupShortCode;
    }

    /**
     * Gets the value of the planpriority property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getPlanpriority() {
        return planpriority;
    }

    /**
     * Gets the value of the planTypeName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanTypeName() {
        return planTypeName;
    }

    /**
     * Gets the value of the planTypeNameStringID property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getPlanTypeNameStringID() {
        return planTypeNameStringID;
    }

    /**
     * Gets the value of the planTypeShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanTypeShortCode() {
        return planTypeShortCode;
    }

    /**
     * Gets the value of the separatetrxns property.
     * 
     */
    public int getSeparatetrxns() {
        return separatetrxns;
    }

    /**
     * Gets the value of the serno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSerno() {
        return serno;
    }

    /**
     * Gets the value of the shortcode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getShortcode() {
        return shortcode;
    }

    /**
     * Gets the value of the stickamrttrxntostmtcycle property.
     * 
     */
    public int getStickamrttrxntostmtcycle() {
        return stickamrttrxntostmtcycle;
    }

    /**
     * Gets the value of the usedforcampaigns property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getUsedforcampaigns() {
        return usedforcampaigns;
    }

    /**
     * Gets the value of the validfromdate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getValidfromdate() {
        return validfromdate;
    }

    /**
     * Gets the value of the validtodate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getValidtodate() {
        return validtodate;
    }

    /**
     * Gets the value of the interestAddToBalance property.
     * 
     */
    public boolean isInterestAddToBalance() {
        return interestAddToBalance;
    }

    /**
     * Sets the value of the accelerateWithSingleRepayment property.
     * 
     */
    public void setAccelerateWithSingleRepayment(int value) {
        this.accelerateWithSingleRepayment = value;
    }

    /**
     * Sets the value of the acquirerinstalmentwins property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAcquirerinstalmentwins(NullableInt32 value) {
        this.acquirerinstalmentwins = value;
    }

    /**
     * Sets the value of the active property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setActive(NullableInt32 value) {
        this.active = value;
    }

    /**
     * Sets the value of the allowedtrxntypes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAllowedtrxntypes(String value) {
        this.allowedtrxntypes = value;
    }

    /**
     * Sets the value of the apr property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setApr(NullableDecimal value) {
        this.apr = value;
    }

    /**
     * Sets the value of the chargeInterestOutPaidByDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setChargeInterestOutPaidByDueDate(NullableInt16 value) {
        this.chargeInterestOutPaidByDueDate = value;
    }

    /**
     * Sets the value of the commissionreductionrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setCommissionreductionrate(NullableDecimal value) {
        this.commissionreductionrate = value;
    }

    /**
     * Sets the value of the createindepinstalment property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setCreateindepinstalment(NullableInt32 value) {
        this.createindepinstalment = value;
    }

    /**
     * Sets the value of the currency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrency(String value) {
        this.currency = value;
    }

    /**
     * Sets the value of the delaychargeby property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setDelaychargeby(NullableInt32 value) {
        this.delaychargeby = value;
    }

    /**
     * Sets the value of the delayfirsttransferby property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setDelayfirsttransferby(NullableInt32 value) {
        this.delayfirsttransferby = value;
    }

    /**
     * Sets the value of the delaypaymentby property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setDelaypaymentby(NullableInt32 value) {
        this.delaypaymentby = value;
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
     * Sets the value of the descriptionstringid property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setDescriptionstringid(NullableInt64 value) {
        this.descriptionstringid = value;
    }

    /**
     * Sets the value of the expiryOnCycle property.
     * 
     */
    public void setExpiryOnCycle(int value) {
        this.expiryOnCycle = value;
    }

    /**
     * Sets the value of the fixedduedate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setFixedduedate(NullableDateTime value) {
        this.fixedduedate = value;
    }

    /**
     * Sets the value of the instalmentperiod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInstalmentperiod(NullableInt32 value) {
        this.instalmentperiod = value;
    }

    /**
     * Sets the value of the instalmenttype property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setInstalmenttype(NullableInt16 value) {
        this.instalmenttype = value;
    }

    /**
     * Sets the value of the institutionid property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setInstitutionid(NullableInt64 value) {
        this.institutionid = value;
    }

    /**
     * Sets the value of the instPlanLinkSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setInstPlanLinkSerno(NullableInt64 value) {
        this.instPlanLinkSerno = value;
    }

    /**
     * Sets the value of the interestAddToBalance property.
     * 
     */
    public void setInterestAddToBalance(boolean value) {
        this.interestAddToBalance = value;
    }

    /**
     * Sets the value of the interestAllocation property.
     * 
     */
    public void setInterestAllocation(int value) {
        this.interestAllocation = value;
    }

    /**
     * Sets the value of the interestanchordateind property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterestanchordateind(String value) {
        this.interestanchordateind = value;
    }

    /**
     * Sets the value of the interestBaseDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterestBaseDate(String value) {
        this.interestBaseDate = value;
    }

    /**
     * Sets the value of the interestcalculationmethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setInterestcalculationmethod(NullableInt16 value) {
        this.interestcalculationmethod = value;
    }

    /**
     * Sets the value of the interestcycledays property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setInterestcycledays(NullableInt16 value) {
        this.interestcycledays = value;
    }

    /**
     * Sets the value of the interestfreecycles property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInterestfreecycles(NullableInt32 value) {
        this.interestfreecycles = value;
    }

    /**
     * Sets the value of the interestrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setInterestrate(NullableDecimal value) {
        this.interestrate = value;
    }

    /**
     * Sets the value of the interestratecoefficient property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setInterestratecoefficient(NullableDecimal value) {
        this.interestratecoefficient = value;
    }

    /**
     * Sets the value of the interestratedays property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInterestratedays(NullableInt32 value) {
        this.interestratedays = value;
    }

    /**
     * Sets the value of the interestReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterestReasonCode(String value) {
        this.interestReasonCode = value;
    }

    /**
     * Sets the value of the interestrefundmethodonaccl property.
     * 
     */
    public void setInterestrefundmethodonaccl(int value) {
        this.interestrefundmethodonaccl = value;
    }

    /**
     * Sets the value of the lastrepaymentdiffers property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setLastrepaymentdiffers(NullableInt32 value) {
        this.lastrepaymentdiffers = value;
    }

    /**
     * Sets the value of the maxamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setMaxamount(NullableDecimal value) {
        this.maxamount = value;
    }

    /**
     * Sets the value of the maximumInstalmentsNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setMaximumInstalmentsNumber(NullableInt32 value) {
        this.maximumInstalmentsNumber = value;
    }

    /**
     * Sets the value of the merchantGroupIndex property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setMerchantGroupIndex(NullableInt32 value) {
        this.merchantGroupIndex = value;
    }

    /**
     * Sets the value of the merchantpaymentperiod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setMerchantpaymentperiod(NullableInt32 value) {
        this.merchantpaymentperiod = value;
    }

    /**
     * Sets the value of the minamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setMinamount(NullableDecimal value) {
        this.minamount = value;
    }

    /**
     * Sets the value of the minDueOption property.
     * 
     */
    public void setMinDueOption(int value) {
        this.minDueOption = value;
    }

    /**
     * Sets the value of the minimumInstalmentsNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setMinimumInstalmentsNumber(NullableInt32 value) {
        this.minimumInstalmentsNumber = value;
    }

    /**
     * Sets the value of the minrepayment property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setMinrepayment(NullableDecimal value) {
        this.minrepayment = value;
    }

    /**
     * Sets the value of the numinstalments property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setNuminstalments(NullableInt32 value) {
        this.numinstalments = value;
    }

    /**
     * Sets the value of the onepaymenttomerchant property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setOnepaymenttomerchant(NullableInt32 value) {
        this.onepaymenttomerchant = value;
    }

    /**
     * Sets the value of the onus property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setOnus(NullableInt32 value) {
        this.onus = value;
    }

    /**
     * Sets the value of the otbAffectedByPrincipalOnly property.
     * 
     */
    public void setOtbAffectedByPrincipalOnly(int value) {
        this.otbAffectedByPrincipalOnly = value;
    }

    /**
     * Sets the value of the overdueIntInSeparateTrxn property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setOverdueIntInSeparateTrxn(NullableInt32 value) {
        this.overdueIntInSeparateTrxn = value;
    }

    /**
     * Sets the value of the paymentAllocation property.
     * 
     */
    public void setPaymentAllocation(int value) {
        this.paymentAllocation = value;
    }

    /**
     * Sets the value of the paymentDueOption property.
     * 
     */
    public void setPaymentDueOption(int value) {
        this.paymentDueOption = value;
    }

    /**
     * Sets the value of the planGroupShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanGroupShortCode(String value) {
        this.planGroupShortCode = value;
    }

    /**
     * Sets the value of the planpriority property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setPlanpriority(NullableInt32 value) {
        this.planpriority = value;
    }

    /**
     * Sets the value of the planTypeName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanTypeName(String value) {
        this.planTypeName = value;
    }

    /**
     * Sets the value of the planTypeNameStringID property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setPlanTypeNameStringID(NullableInt64 value) {
        this.planTypeNameStringID = value;
    }

    /**
     * Sets the value of the planTypeShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanTypeShortCode(String value) {
        this.planTypeShortCode = value;
    }

    /**
     * Sets the value of the separatetrxns property.
     * 
     */
    public void setSeparatetrxns(int value) {
        this.separatetrxns = value;
    }

    /**
     * Sets the value of the serno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSerno(NullableInt64 value) {
        this.serno = value;
    }

    /**
     * Sets the value of the shortcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setShortcode(String value) {
        this.shortcode = value;
    }

    /**
     * Sets the value of the stickamrttrxntostmtcycle property.
     * 
     */
    public void setStickamrttrxntostmtcycle(int value) {
        this.stickamrttrxntostmtcycle = value;
    }

    /**
     * Sets the value of the usedforcampaigns property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setUsedforcampaigns(NullableInt16 value) {
        this.usedforcampaigns = value;
    }

    /**
     * Sets the value of the validfromdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setValidfromdate(NullableDateTime value) {
        this.validfromdate = value;
    }

    /**
     * Sets the value of the validtodate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setValidtodate(NullableDateTime value) {
        this.validtodate = value;
    }

}
