
package olivecrypto.imps.axisbank.efkon;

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
 *         &lt;element ref="{trn}objTRN_REQ" minOccurs="0"/>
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
    "objTRNREQ"
})
@XmlRootElement(name = "ProcessDataCI",namespace="temIMPS")
public class ProcessDataCI {

    @XmlElement(name = "objTRN_REQ",namespace="trnIMPS")
    protected ObjTRNREQ objTRNREQ;

    /**
     * Gets the value of the objTRNREQ property.
     * 
     * @return
     *     possible object is
     *     {@link ObjTRNREQ }
     *     
     */
    public ObjTRNREQ getObjTRNREQ() {
        return objTRNREQ;
    }

    /**
     * Sets the value of the objTRNREQ property.
     * 
     * @param value
     *     allowed object is
     *     {@link ObjTRNREQ }
     *     
     */
    public void setObjTRNREQ(ObjTRNREQ value) {
        this.objTRNREQ = value;
    }

}
