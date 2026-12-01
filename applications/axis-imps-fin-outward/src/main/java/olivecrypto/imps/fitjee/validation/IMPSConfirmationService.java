package olivecrypto.imps.fitjee.validation;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"txnID", "txnNo", "accountNo", "amount", "remarks", "reqDateTime", "response"})
@XmlRootElement(name = "IMPSConfirmationService")
public class IMPSConfirmationService {
  @XmlElement(name = "TxnID")
  protected String txnID;
  
  @XmlElement(name = "TxnNo")
  protected String txnNo;
  
  @XmlElement(name = "AccountNo")
  protected String accountNo;
  
  @XmlElement(name = "Amount")
  protected String amount;
  
  @XmlElement(name = "Remarks")
  protected String remarks;
  
  @XmlElement(name = "ReqDateTime")
  protected String reqDateTime;
  
  @XmlElement(name = "Response")
  protected String response;
  
  public String getTxnID() {
    return this.txnID;
  }
  
  public void setTxnID(String value) {
    this.txnID = value;
  }
  
  public String getTxnNo() {
    return this.txnNo;
  }
  
  public void setTxnNo(String value) {
    this.txnNo = value;
  }
  
  public String getAccountNo() {
    return this.accountNo;
  }
  
  public void setAccountNo(String value) {
    this.accountNo = value;
  }
  
  public String getAmount() {
    return this.amount;
  }
  
  public void setAmount(String value) {
    this.amount = value;
  }
  
  public String getRemarks() {
    return this.remarks;
  }
  
  public void setRemarks(String value) {
    this.remarks = value;
  }
  
  public String getReqDateTime() {
    return this.reqDateTime;
  }
  
  public void setReqDateTime(String value) {
    this.reqDateTime = value;
  }
  
  public String getResponse() {
    return this.response;
  }
  
  public void setResponse(String value) {
    this.response = value;
  }
}
