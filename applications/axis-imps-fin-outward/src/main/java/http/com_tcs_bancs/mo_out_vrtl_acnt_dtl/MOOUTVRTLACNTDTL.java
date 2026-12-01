
package http.com_tcs_bancs.mo_out_vrtl_acnt_dtl;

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
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL}BEN_ACNT_REF" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL}BEN_ACNT_REF_TYP" minOccurs="0"/>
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
    "benacntref",
    "benacntreftyp"
})
@XmlRootElement(name = "MO_OUT_VRTL_ACNT_DTL")
public class MOOUTVRTLACNTDTL {

    @XmlElement(name = "BEN_ACNT_REF")
    protected String benacntref;
    @XmlElement(name = "BEN_ACNT_REF_TYP")
    protected BigInteger benacntreftyp;

    /**
     * Gets the value of the benacntref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENACNTREF() {
        return benacntref;
    }

    /**
     * Gets the value of the benacntreftyp property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getBENACNTREFTYP() {
        return benacntreftyp;
    }

    /**
     * Sets the value of the benacntref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENACNTREF(String value) {
        this.benacntref = value;
    }

    /**
     * Sets the value of the benacntreftyp property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setBENACNTREFTYP(BigInteger value) {
        this.benacntreftyp = value;
    }

}
