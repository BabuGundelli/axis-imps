
package olivecrypto.imps.eph.bancs.tcs.com.ptsbt0022crdtacntdervtnwsserviceinterface;

import http.com_tcs_bancs.mo_out_vrtl_acnt_dtl.MOOUTVRTLACNTDTL;
import http.com_tcs_bancs.mo_response.MORESPONSE;
import http.com_tcs_bancs.mo_status.MOSTATUS;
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
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL}MO_OUT_VRTL_ACNT_DTL"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_STATUS}MO_STATUS"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}MO_RESPONSE"/>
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
    "mooutvrtlacntdtl",
    "mostatus",
    "moresponse"
})
@XmlRootElement(name = "PTSBT0022CrdtAcntDervtnResponse")
public class PTSBT0022CrdtAcntDervtnResponse {

    @XmlElement(name = "MO_OUT_VRTL_ACNT_DTL", namespace = "urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", required = true)
    protected MOOUTVRTLACNTDTL mooutvrtlacntdtl;
    @XmlElement(name = "MO_STATUS", namespace = "urn:http://com.tcs.bancs/MO_STATUS", required = true)
    protected MOSTATUS mostatus;
    @XmlElement(name = "MO_RESPONSE", namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", required = true)
    protected MORESPONSE moresponse;

    /**
     * Gets the value of the mooutvrtlacntdtl property.
     * 
     * @return
     *     possible object is
     *     {@link MOOUTVRTLACNTDTL }
     *     
     */
    public MOOUTVRTLACNTDTL getMOOUTVRTLACNTDTL() {
        return mooutvrtlacntdtl;
    }

    /**
     * Sets the value of the mooutvrtlacntdtl property.
     * 
     * @param value
     *     allowed object is
     *     {@link MOOUTVRTLACNTDTL }
     *     
     */
    public void setMOOUTVRTLACNTDTL(MOOUTVRTLACNTDTL value) {
        this.mooutvrtlacntdtl = value;
    }

    /**
     * Gets the value of the mostatus property.
     * 
     * @return
     *     possible object is
     *     {@link MOSTATUS }
     *     
     */
    public MOSTATUS getMOSTATUS() {
        return mostatus;
    }

    /**
     * Sets the value of the mostatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link MOSTATUS }
     *     
     */
    public void setMOSTATUS(MOSTATUS value) {
        this.mostatus = value;
    }

    /**
     * Gets the value of the moresponse property.
     * 
     * @return
     *     possible object is
     *     {@link MORESPONSE }
     *     
     */
    public MORESPONSE getMORESPONSE() {
        return moresponse;
    }

    /**
     * Sets the value of the moresponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link MORESPONSE }
     *     
     */
    public void setMORESPONSE(MORESPONSE value) {
        this.moresponse = value;
    }

}
