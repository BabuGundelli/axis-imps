
package olivecrypto.imps.eph.http.com_tcs_bancs.mo_status;

import java.math.BigInteger;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_STATUS}SUCCESS_FLAG" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_STATUS}MSG_REF" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "successflag",
    "msgref"
})
@XmlRootElement(name = "MO_STATUS")
public class MOSTATUS {

    @XmlElement(name = "SUCCESS_FLAG")
    protected BigInteger successflag;
    @XmlElement(name = "MSG_REF")
    protected String msgref;

    /**
     * Gets the value of the successflag property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSUCCESSFLAG() {
        return successflag;
    }

    /**
     * Sets the value of the successflag property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSUCCESSFLAG(BigInteger value) {
        this.successflag = value;
    }

    /**
     * Gets the value of the msgref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMSGREF() {
        return msgref;
    }

    /**
     * Sets the value of the msgref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMSGREF(String value) {
        this.msgref = value;
    }

}
