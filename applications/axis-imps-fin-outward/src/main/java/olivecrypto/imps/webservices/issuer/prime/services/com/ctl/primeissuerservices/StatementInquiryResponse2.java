
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="StatementHeader" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementHeaderEntity" minOccurs="0"/>
 *         &lt;element name="Message" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="TransactionDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfTransactionDetailsEntity" minOccurs="0"/>
 *         &lt;element name="Transaction" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}TrxnEntity" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="StmtInstalmentOfferList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfStatementInstalmentOffer" minOccurs="0"/>
 *         &lt;element name="TransactionMemos" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfTransactionMemo" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StatementInquiryResponse", propOrder = {
    "paging",
    "statementHeader",
    "message",
    "transactionDetails",
    "transaction",
    "stmtInstalmentOfferList",
    "transactionMemos"
})
public class StatementInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "StatementHeader")
    protected StatementHeaderEntity statementHeader;
    @XmlElement(name = "Message")
    protected List<String> message;
    @XmlElement(name = "TransactionDetails")
    protected ArrayOfTransactionDetailsEntity transactionDetails;
    @XmlElement(name = "Transaction")
    protected List<TrxnEntity> transaction;
    @XmlElement(name = "StmtInstalmentOfferList")
    protected ArrayOfStatementInstalmentOffer stmtInstalmentOfferList;
    @XmlElement(name = "TransactionMemos")
    protected ArrayOfTransactionMemo transactionMemos;

    /**
     * Gets the value of the paging property.
     * 
     * @return
     *     possible object is
     *     {@link Paging }
     *     
     */
    public Paging getPaging() {
        return paging;
    }

    /**
     * Sets the value of the paging property.
     * 
     * @param value
     *     allowed object is
     *     {@link Paging }
     *     
     */
    public void setPaging(Paging value) {
        this.paging = value;
    }

    /**
     * Gets the value of the statementHeader property.
     * 
     * @return
     *     possible object is
     *     {@link StatementHeaderEntity }
     *     
     */
    public StatementHeaderEntity getStatementHeader() {
        return statementHeader;
    }

    /**
     * Sets the value of the statementHeader property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementHeaderEntity }
     *     
     */
    public void setStatementHeader(StatementHeaderEntity value) {
        this.statementHeader = value;
    }

    /**
     * Gets the value of the message property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the message property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMessage().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getMessage() {
        if (message == null) {
            message = new ArrayList<String>();
        }
        return this.message;
    }

    /**
     * Gets the value of the transactionDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfTransactionDetailsEntity }
     *     
     */
    public ArrayOfTransactionDetailsEntity getTransactionDetails() {
        return transactionDetails;
    }

    /**
     * Sets the value of the transactionDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfTransactionDetailsEntity }
     *     
     */
    public void setTransactionDetails(ArrayOfTransactionDetailsEntity value) {
        this.transactionDetails = value;
    }

    /**
     * Gets the value of the transaction property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the transaction property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransaction().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TrxnEntity }
     * 
     * 
     */
    public List<TrxnEntity> getTransaction() {
        if (transaction == null) {
            transaction = new ArrayList<TrxnEntity>();
        }
        return this.transaction;
    }

    /**
     * Gets the value of the stmtInstalmentOfferList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfStatementInstalmentOffer }
     *     
     */
    public ArrayOfStatementInstalmentOffer getStmtInstalmentOfferList() {
        return stmtInstalmentOfferList;
    }

    /**
     * Sets the value of the stmtInstalmentOfferList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfStatementInstalmentOffer }
     *     
     */
    public void setStmtInstalmentOfferList(ArrayOfStatementInstalmentOffer value) {
        this.stmtInstalmentOfferList = value;
    }

    /**
     * Gets the value of the transactionMemos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfTransactionMemo }
     *     
     */
    public ArrayOfTransactionMemo getTransactionMemos() {
        return transactionMemos;
    }

    /**
     * Sets the value of the transactionMemos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfTransactionMemo }
     *     
     */
    public void setTransactionMemos(ArrayOfTransactionMemo value) {
        this.transactionMemos = value;
    }

}
