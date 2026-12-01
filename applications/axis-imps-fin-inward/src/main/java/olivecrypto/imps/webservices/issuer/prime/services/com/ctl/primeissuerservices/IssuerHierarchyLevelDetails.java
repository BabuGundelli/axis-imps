
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerHierarchyLevelDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="IssuerHierarchyLevelDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="LevelName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Levelid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Stgeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Createdate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Closedate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Depth" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExtensionFields" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="CorporateModel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MemoModel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="MaxAggrCreditLimit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IssuerHierarchyLevelDetails", propOrder = {
    "levelName",
    "levelid",
    "stgeneral",
    "createdate",
    "closedate",
    "depth",
    "extensionFields",
    "corporateModel",
    "memoModel",
    "dataVersion",
    "maxAggrCreditLimit"
})
public class IssuerHierarchyLevelDetails {

    @XmlElement(name = "LevelName")
    protected String levelName;
    @XmlElement(name = "Levelid")
    protected String levelid;
    @XmlElement(name = "Stgeneral")
    protected String stgeneral;
    @XmlElement(name = "Createdate")
    protected String createdate;
    @XmlElement(name = "Closedate")
    protected String closedate;
    @XmlElement(name = "Depth")
    protected String depth;
    @XmlElement(name = "ExtensionFields")
    protected ArrayOfExtensionField extensionFields;
    @XmlElement(name = "CorporateModel")
    protected String corporateModel;
    @XmlElement(name = "MemoModel")
    protected String memoModel;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "MaxAggrCreditLimit", required = true)
    protected BigDecimal maxAggrCreditLimit;

    /**
     * Gets the value of the levelName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLevelName() {
        return levelName;
    }

    /**
     * Sets the value of the levelName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLevelName(String value) {
        this.levelName = value;
    }

    /**
     * Gets the value of the levelid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLevelid() {
        return levelid;
    }

    /**
     * Sets the value of the levelid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLevelid(String value) {
        this.levelid = value;
    }

    /**
     * Gets the value of the stgeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStgeneral() {
        return stgeneral;
    }

    /**
     * Sets the value of the stgeneral property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStgeneral(String value) {
        this.stgeneral = value;
    }

    /**
     * Gets the value of the createdate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreatedate() {
        return createdate;
    }

    /**
     * Sets the value of the createdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreatedate(String value) {
        this.createdate = value;
    }

    /**
     * Gets the value of the closedate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClosedate() {
        return closedate;
    }

    /**
     * Sets the value of the closedate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClosedate(String value) {
        this.closedate = value;
    }

    /**
     * Gets the value of the depth property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDepth() {
        return depth;
    }

    /**
     * Sets the value of the depth property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDepth(String value) {
        this.depth = value;
    }

    /**
     * Gets the value of the extensionFields property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public ArrayOfExtensionField getExtensionFields() {
        return extensionFields;
    }

    /**
     * Sets the value of the extensionFields property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public void setExtensionFields(ArrayOfExtensionField value) {
        this.extensionFields = value;
    }

    /**
     * Gets the value of the corporateModel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCorporateModel() {
        return corporateModel;
    }

    /**
     * Sets the value of the corporateModel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCorporateModel(String value) {
        this.corporateModel = value;
    }

    /**
     * Gets the value of the memoModel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMemoModel() {
        return memoModel;
    }

    /**
     * Sets the value of the memoModel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMemoModel(String value) {
        this.memoModel = value;
    }

    /**
     * Gets the value of the dataVersion property.
     * 
     */
    public int getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the value of the dataVersion property.
     * 
     */
    public void setDataVersion(int value) {
        this.dataVersion = value;
    }

    /**
     * Gets the value of the maxAggrCreditLimit property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMaxAggrCreditLimit() {
        return maxAggrCreditLimit;
    }

    /**
     * Sets the value of the maxAggrCreditLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMaxAggrCreditLimit(BigDecimal value) {
        this.maxAggrCreditLimit = value;
    }

}
