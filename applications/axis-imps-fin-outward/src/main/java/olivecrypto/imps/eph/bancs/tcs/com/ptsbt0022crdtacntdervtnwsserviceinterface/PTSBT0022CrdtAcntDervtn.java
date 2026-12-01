
package olivecrypto.imps.eph.bancs.tcs.com.ptsbt0022crdtacntdervtnwsserviceinterface;

import http.com_tcs_bancs.mo_inp_vrtl_acnt_dtl.MOINPVRTLACNTDTL;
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
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}MO_INP_VRTL_ACNT_DTL"/>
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
    "moinpvrtlacntdtl"
})
@XmlRootElement(name = "PTSBT0022CrdtAcntDervtn")
public class PTSBT0022CrdtAcntDervtn {

    @XmlElement(name = "MO_INP_VRTL_ACNT_DTL", namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", required = true)
    protected MOINPVRTLACNTDTL moinpvrtlacntdtl;

    /**
     * Gets the value of the moinpvrtlacntdtl property.
     * 
     * @return
     *     possible object is
     *     {@link MOINPVRTLACNTDTL }
     *     
     */
    public MOINPVRTLACNTDTL getMOINPVRTLACNTDTL() {
        return moinpvrtlacntdtl;
    }

    /**
     * Sets the value of the moinpvrtlacntdtl property.
     * 
     * @param value
     *     allowed object is
     *     {@link MOINPVRTLACNTDTL }
     *     
     */
    public void setMOINPVRTLACNTDTL(MOINPVRTLACNTDTL value) {
        this.moinpvrtlacntdtl = value;
    }

}
