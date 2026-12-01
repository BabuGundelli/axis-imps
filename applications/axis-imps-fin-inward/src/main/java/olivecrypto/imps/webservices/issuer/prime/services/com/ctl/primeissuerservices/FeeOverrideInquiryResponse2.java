
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeOverrideInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="FeeOverrideInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="FeeOverrideDataList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFeeOverrideData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FeeOverrideInquiryResponse", propOrder = {
    "feeOverrideDataList"
})
public class FeeOverrideInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "FeeOverrideDataList")
    protected ArrayOfFeeOverrideData feeOverrideDataList;

    /**
     * Gets the value of the feeOverrideDataList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFeeOverrideData }
     *     
     */
    public ArrayOfFeeOverrideData getFeeOverrideDataList() {
        return feeOverrideDataList;
    }

    /**
     * Sets the value of the feeOverrideDataList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFeeOverrideData }
     *     
     */
    public void setFeeOverrideDataList(ArrayOfFeeOverrideData value) {
        this.feeOverrideDataList = value;
    }

}
