package olivecrypto.imps.fitjee.validation;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ValidUserParameter", propOrder = {"txnID", "accountNo", "amount", "remarks", "response", "reqDateTime", "errCode", "errDesc"})
public class ValidUserParameter {
  @XmlElement(name = "TxnID")
  protected String txnID;
  
  @XmlElement(name = "AccountNo")
  protected String accountNo;
  
  @XmlElement(name = "Amount")
  protected String amount;
  
  @XmlElement(name = "Remarks")
  protected String remarks;
  
  @XmlElement(name = "Response")
  protected String response;
  
  @XmlElement(name = "ReqDateTime")
  protected String reqDateTime;
  
  @XmlElement(name = "Err_code")
  protected String errCode;
  
  @XmlElement(name = "Err_desc")
  protected String errDesc;
  
  public String getAccountNo() {
    return this.accountNo;
  }
  
  public String getAmount() {
    return this.amount;
  }
  
  public String getErrCode() {
    return this.errCode;
  }
  
  public String getErrDesc() {
    return this.errDesc;
  }
  
  public String getRemarks() {
    return this.remarks;
  }
  
  public String getReqDateTime() {
    return this.reqDateTime;
  }
  
  public String getResponse() {
    return this.response;
  }
  
  public String getTxnID() {
    return this.txnID;
  }
  
  public void setAccountNo(String value) {
    this.accountNo = value;
  }
  
  public void setAmount(String value) {
    this.amount = value;
  }
  
  public void setErrCode(String value) {
    this.errCode = value;
  }
  
  public void setErrDesc(String value) {
    this.errDesc = value;
  }
  
  public void setRemarks(String value) {
    this.remarks = value;
  }
  
  public void setReqDateTime(String value) {
    this.reqDateTime = value;
  }
  
  public void setResponse(String value) {
    this.response = value;
  }
  
  public void setTxnID(String value) {
    this.txnID = value;
  }
}
