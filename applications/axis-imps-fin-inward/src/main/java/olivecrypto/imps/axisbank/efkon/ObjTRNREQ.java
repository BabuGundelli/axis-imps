
package olivecrypto.imps.axisbank.efkon;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for objTRN_REQ complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="objTRN_REQ">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="API_VERSION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BANK_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LOCALE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CHANNEL_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DEVICE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="VIRTUAL_ACCNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TXN_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TXN_SUB_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TRANSMISSION_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="STAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TXN_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TXN_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ORIG_TXN_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MSISDN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NEW_STATUS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MODE_OF_OPERATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RUN_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="USER_CREDENTIALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CRPRT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "objTRN_REQ", propOrder = {
	    "apiversion",
	    "bankid",
	    "localeid",
	    "channelid",
	    "deviceid",
	    "virtualaccnt",
	    "txntype",
	    "txnsubtype",
	    "transmissiondate",
	    "stan",
	    "txndate",
	    "txntime",
	    "amount",
	    "currency",
	    "utr",
	    "senderName",
	    "senderIfsc",
	    "beneIfsc",
	    "beneAccountNumber",
	    "origtxndetails",
	    "msisdn",
	    "newstatuscode",
	    "modeofoperation",
	    "runmode",
	    "usercredentials",
	    "mac",
	    "crprtcode"
	})
public class ObjTRNREQ {
	
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	/*<Amount>600</Amount>
	<Currency>INR</Currency>
	<UTR>PUNB0329700000</UTR>
	<Sender_Name>E PAYMENT HARYANA TREASURY BAWANI</Sender_Name>
	<Sender_IFSC>PUNB0329700</Sender_IFSC>
	<Bene_IFSC>UTIB0BHIW01</Bene_IFSC>
	<Bene_Account_number>3297002200000010</Bene_Account_number>*/
	@XmlElement(name="Amount",namespace="trnIMPS")
	protected String amount;
	@XmlElement(name="UTR",namespace="trnIMPS")
	protected String utr;
	@XmlElement(name="Currency",namespace="trnIMPS")
	protected String currency;
	@XmlElement(name="Sender_Name",namespace="trnIMPS")
	protected String senderName;
	@XmlElement(name="Sender_IFSC",namespace="trnIMPS")
	protected String senderIfsc;
	@XmlElement(name="Bene_IFSC",namespace="trnIMPS")
	protected String beneIfsc;
	@XmlElement(name="Bene_Account_number" ,namespace="trnIMPS")
	protected String beneAccountNumber;
	/* @XmlElement(name = "MSISDN")
	    protected String msisdn;*/
    @XmlElement(name = "API_VERSION",namespace="trnIMPS")
    protected String apiversion;
    @XmlElement(name = "BANK_ID",namespace="trnIMPS")
    protected String bankid;
    @XmlElement(name = "LOCALE_ID",namespace="trnIMPS")
    protected String localeid;
    @XmlElement(name = "CHANNEL_ID",namespace="trnIMPS")
    protected String channelid;
    @XmlElement(name = "DEVICE_ID",namespace="trnIMPS")
    protected String deviceid;
    @XmlElement(name = "VIRTUAL_ACCNT",namespace="trnIMPS")
    protected String virtualaccnt;
    @XmlElement(name = "TXN_TYPE",namespace="trnIMPS")
    protected String txntype;
    @XmlElement(name = "TXN_SUB_TYPE",namespace="trnIMPS")
    protected String txnsubtype;
    @XmlElement(name = "TRANSMISSION_DATE",namespace="trnIMPS")
    protected String transmissiondate;
    @XmlElement(name = "STAN",namespace="trnIMPS")
    protected String stan;
    @XmlElement(name = "TXN_DATE",namespace="trnIMPS")
    protected String txndate;
    @XmlElement(name = "TXN_TIME",namespace="trnIMPS")
    protected String txntime;
    @XmlElement(name = "ORIG_TXN_DETAILS",namespace="trnIMPS")
    protected String origtxndetails;
    @XmlElement(name = "MSISDN",namespace="trnIMPS")
    protected String msisdn;
    @XmlElement(name = "NEW_STATUS_CODE",namespace="trnIMPS")
    protected String newstatuscode;
    @XmlElement(name = "MODE_OF_OPERATION",namespace="trnIMPS")
    protected String modeofoperation;
    @XmlElement(name = "RUN_MODE",namespace="trnIMPS")
    protected String runmode;
    @XmlElement(name = "USER_CREDENTIALS",namespace="trnIMPS")
    protected String usercredentials;
    @XmlElement(name = "MAC",namespace="trnIMPS")
    protected String mac;
    @XmlElement(name = "CRPRT_CODE",namespace="trnIMPS")
    protected String crprtcode;

    /**
     * Gets the value of the apiversion property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getAPIVERSION() {
        return apiversion;
    }

    public String getUtr() {
		return utr;
	}

	public void setUtr(String utr) {
		this.utr = utr;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getSenderName() {
		return senderName;
	}

	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	public String getSenderIfsc() {
		return senderIfsc;
	}

	public void setSenderIfsc(String senderIfsc) {
		this.senderIfsc = senderIfsc;
	}

	public String getBeneIfsc() {
		return beneIfsc;
	}

	public void setBeneIfsc(String beneIfsc) {
		this.beneIfsc = beneIfsc;
	}

	public String getBeneAccountNumber() {
		return beneAccountNumber;
	}

	public void setBeneAccountNumber(String beneAccountNumber) {
		this.beneAccountNumber = beneAccountNumber;
	}

	/**
     * Sets the value of the apiversion property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAPIVERSION(String value) {
        this.apiversion = value;
    }

    /**
     * Gets the value of the bankid property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getBANKID() {
        return bankid;
    }

    /**
     * Sets the value of the bankid property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBANKID(String value) {
        this.bankid = value;
    }

    /**
     * Gets the value of the localeid property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getLOCALEID() {
        return localeid;
    }

    /**
     * Sets the value of the localeid property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setLOCALEID(String value) {
        this.localeid = value;
    }

    /**
     * Gets the value of the channelid property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getCHANNELID() {
        return channelid;
    }

    /**
     * Sets the value of the channelid property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCHANNELID(String value) {
        this.channelid = value;
    }

    /**
     * Gets the value of the deviceid property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getDEVICEID() {
        return deviceid;
    }

    /**
     * Sets the value of the deviceid property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDEVICEID(String value) {
        this.deviceid = value;
    }

    /**
     * Gets the value of the virtualaccnt property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getVIRTUALACCNT() {
        return virtualaccnt;
    }

    /**
     * Sets the value of the virtualaccnt property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setVIRTUALACCNT(String value) {
        this.virtualaccnt = value;
    }

    /**
     * Gets the value of the txntype property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTXNTYPE() {
        return txntype;
    }

    /**
     * Sets the value of the txntype property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTXNTYPE(String value) {
        this.txntype = value;
    }

    /**
     * Gets the value of the txnsubtype property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTXNSUBTYPE() {
        return txnsubtype;
    }

    /**
     * Sets the value of the txnsubtype property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTXNSUBTYPE(String value) {
        this.txnsubtype = value;
    }

    /**
     * Gets the value of the transmissiondate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTRANSMISSIONDATE() {
        return transmissiondate;
    }

    /**
     * Sets the value of the transmissiondate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTRANSMISSIONDATE(String value) {
        this.transmissiondate = value;
    }

    /**
     * Gets the value of the stan property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getSTAN() {
        return stan;
    }

    /**
     * Sets the value of the stan property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSTAN(String value) {
        this.stan = value;
    }

    /**
     * Gets the value of the txndate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTXNDATE() {
        return txndate;
    }

    /**
     * Sets the value of the txndate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTXNDATE(String value) {
        this.txndate = value;
    }

    /**
     * Gets the value of the txntime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTXNTIME() {
        return txntime;
    }

    /**
     * Sets the value of the txntime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTXNTIME(String value) {
        this.txntime = value;
    }

    /**
     * Gets the value of the origtxndetails property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getORIGTXNDETAILS() {
        return origtxndetails;
    }

    /**
     * Sets the value of the origtxndetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setORIGTXNDETAILS(String value) {
        this.origtxndetails = value;
    }

    /**
     * Gets the value of the msisdn property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getMSISDN() {
        return msisdn;
    }

    /**
     * Sets the value of the msisdn property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMSISDN(String value) {
        this.msisdn = value;
    }

    /**
     * Gets the value of the newstatuscode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getNEWSTATUSCODE() {
        return newstatuscode;
    }

    /**
     * Sets the value of the newstatuscode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNEWSTATUSCODE(String value) {
        this.newstatuscode = value;
    }

    /**
     * Gets the value of the modeofoperation property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getMODEOFOPERATION() {
        return modeofoperation;
    }

    /**
     * Sets the value of the modeofoperation property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMODEOFOPERATION(String value) {
        this.modeofoperation = value;
    }

    /**
     * Gets the value of the runmode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getRUNMODE() {
        return runmode;
    }

    /**
     * Sets the value of the runmode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRUNMODE(String value) {
        this.runmode = value;
    }

    /**
     * Gets the value of the usercredentials property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getUSERCREDENTIALS() {
        return usercredentials;
    }

    /**
     * Sets the value of the usercredentials property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setUSERCREDENTIALS(String value) {
        this.usercredentials = value;
    }

    /**
     * Gets the value of the mac property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getMAC() {
        return mac;
    }

    /**
     * Sets the value of the mac property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMAC(String value) {
        this.mac = value;
    }

    /**
     * Gets the value of the crprtcode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getCRPRTCODE() {
        return crprtcode;
    }

    /**
     * Sets the value of the crprtcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCRPRTCODE(String value) {
        this.crprtcode = value;
    }

}
