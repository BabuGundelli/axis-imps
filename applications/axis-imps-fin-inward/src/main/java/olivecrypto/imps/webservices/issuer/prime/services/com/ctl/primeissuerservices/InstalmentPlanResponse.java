
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import olivecrypto.imps.services.com.ctl.RawInstalmentPlanData;


/**
 * <p>Java class for InstalmentPlanResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentPlanResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="InstalmentPlanList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="RawInstalmentPlanData" type="{CTL.COM.Services}RawInstalmentPlanData" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentPlanResponse", propOrder = {
    "instalmentPlanList"
})
public class InstalmentPlanResponse
    extends APIResponse
{

    @XmlElement(name = "InstalmentPlanList")
    protected InstalmentPlanResponse.InstalmentPlanList instalmentPlanList;

    /**
     * Gets the value of the instalmentPlanList property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentPlanResponse.InstalmentPlanList }
     *     
     */
    public InstalmentPlanResponse.InstalmentPlanList getInstalmentPlanList() {
        return instalmentPlanList;
    }

    /**
     * Sets the value of the instalmentPlanList property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentPlanResponse.InstalmentPlanList }
     *     
     */
    public void setInstalmentPlanList(InstalmentPlanResponse.InstalmentPlanList value) {
        this.instalmentPlanList = value;
    }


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
     *         &lt;element name="RawInstalmentPlanData" type="{CTL.COM.Services}RawInstalmentPlanData" maxOccurs="unbounded" minOccurs="0"/>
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
        "rawInstalmentPlanData"
    })
    public static class InstalmentPlanList {

        @XmlElement(name = "RawInstalmentPlanData", nillable = true)
        protected List<RawInstalmentPlanData> rawInstalmentPlanData;

        /**
         * Gets the value of the rawInstalmentPlanData property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the rawInstalmentPlanData property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRawInstalmentPlanData().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link RawInstalmentPlanData }
         * 
         * 
         */
        public List<RawInstalmentPlanData> getRawInstalmentPlanData() {
            if (rawInstalmentPlanData == null) {
                rawInstalmentPlanData = new ArrayList<RawInstalmentPlanData>();
            }
            return this.rawInstalmentPlanData;
        }

    }

}
