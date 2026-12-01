
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import olivecrypto.imps.services.com.ctl.GlobalParameterItemDetailData;


/**
 * <p>Java class for GetGlobalParametersResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetGlobalParametersResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="GlobalParametersList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="GlobalParameterItemDetailData" type="{CTL.COM.Services}GlobalParameterItemDetailData" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlType(name = "GetGlobalParametersResponse", propOrder = {
    "globalParametersList"
})
public class GetGlobalParametersResponse2
    extends APIResponse
{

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
     *         &lt;element name="GlobalParameterItemDetailData" type="{CTL.COM.Services}GlobalParameterItemDetailData" maxOccurs="unbounded" minOccurs="0"/>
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
        "globalParameterItemDetailData"
    })
    public static class GlobalParametersList {

        @XmlElement(name = "GlobalParameterItemDetailData", nillable = true)
        protected List<GlobalParameterItemDetailData> globalParameterItemDetailData;

        /**
         * Gets the value of the globalParameterItemDetailData property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the globalParameterItemDetailData property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getGlobalParameterItemDetailData().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GlobalParameterItemDetailData }
         * 
         * 
         */
        public List<GlobalParameterItemDetailData> getGlobalParameterItemDetailData() {
            if (globalParameterItemDetailData == null) {
                globalParameterItemDetailData = new ArrayList<GlobalParameterItemDetailData>();
            }
            return this.globalParameterItemDetailData;
        }

    }

    @XmlElement(name = "GlobalParametersList")
    protected GetGlobalParametersResponse2 .GlobalParametersList globalParametersList;

    /**
     * Gets the value of the globalParametersList property.
     * 
     * @return
     *     possible object is
     *     {@link GetGlobalParametersResponse2 .GlobalParametersList }
     *     
     */
    public GetGlobalParametersResponse2 .GlobalParametersList getGlobalParametersList() {
        return globalParametersList;
    }


    /**
     * Sets the value of the globalParametersList property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetGlobalParametersResponse2 .GlobalParametersList }
     *     
     */
    public void setGlobalParametersList(GetGlobalParametersResponse2 .GlobalParametersList value) {
        this.globalParametersList = value;
    }

}
