
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InstalmentAccount" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="MasterAccountNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AnyTransactionInDispute" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CollectionPhase" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RepaymentPlan" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountData", propOrder = {
    "instalmentAccount",
    "masterAccountNo",
    "anyTransactionInDispute",
    "collectionPhase",
    "repaymentPlan"
})
public class AccountData {

    @XmlElement(name = "InstalmentAccount")
    protected boolean instalmentAccount;
    @XmlElement(name = "MasterAccountNo")
    protected String masterAccountNo;
    @XmlElement(name = "AnyTransactionInDispute")
    protected String anyTransactionInDispute;
    @XmlElement(name = "CollectionPhase")
    protected String collectionPhase;
    @XmlElement(name = "RepaymentPlan")
    protected boolean repaymentPlan;

    /**
     * Gets the value of the instalmentAccount property.
     * 
     */
    public boolean isInstalmentAccount() {
        return instalmentAccount;
    }

    /**
     * Sets the value of the instalmentAccount property.
     * 
     */
    public void setInstalmentAccount(boolean value) {
        this.instalmentAccount = value;
    }

    /**
     * Gets the value of the masterAccountNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMasterAccountNo() {
        return masterAccountNo;
    }

    /**
     * Sets the value of the masterAccountNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMasterAccountNo(String value) {
        this.masterAccountNo = value;
    }

    /**
     * Gets the value of the anyTransactionInDispute property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAnyTransactionInDispute() {
        return anyTransactionInDispute;
    }

    /**
     * Sets the value of the anyTransactionInDispute property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAnyTransactionInDispute(String value) {
        this.anyTransactionInDispute = value;
    }

    /**
     * Gets the value of the collectionPhase property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollectionPhase() {
        return collectionPhase;
    }

    /**
     * Sets the value of the collectionPhase property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollectionPhase(String value) {
        this.collectionPhase = value;
    }

    /**
     * Gets the value of the repaymentPlan property.
     * 
     */
    public boolean isRepaymentPlan() {
        return repaymentPlan;
    }

    /**
     * Sets the value of the repaymentPlan property.
     * 
     */
    public void setRepaymentPlan(boolean value) {
        this.repaymentPlan = value;
    }

}
