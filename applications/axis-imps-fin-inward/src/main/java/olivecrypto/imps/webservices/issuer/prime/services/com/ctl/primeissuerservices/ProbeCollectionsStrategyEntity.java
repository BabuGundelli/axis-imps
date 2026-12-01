
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeCollectionsStrategyEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeCollectionsStrategyEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Collnonstdworkgroup" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Collectionexcldecision" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Collectionsstage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Collectionscasetype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Sparecollections1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Sparecollections2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Collectionstmtmessage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Collsparenum1" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Collsparenum2" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Collsparenum3" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Collsparetext1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Collsparetext2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Collsparetext3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Writeoffflag" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Debtcollectionsagency" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeCollectionsStrategyEntity", propOrder = {
    "collnonstdworkgroup",
    "collectionexcldecision",
    "collectionsstage",
    "collectionscasetype",
    "sparecollections1",
    "sparecollections2",
    "collectionstmtmessage",
    "collsparenum1",
    "collsparenum2",
    "collsparenum3",
    "collsparetext1",
    "collsparetext2",
    "collsparetext3",
    "writeoffflag",
    "debtcollectionsagency"
})
public class ProbeCollectionsStrategyEntity {

    @XmlElement(name = "Collnonstdworkgroup")
    protected String collnonstdworkgroup;
    @XmlElement(name = "Collectionexcldecision")
    protected String collectionexcldecision;
    @XmlElement(name = "Collectionsstage")
    protected String collectionsstage;
    @XmlElement(name = "Collectionscasetype")
    protected String collectionscasetype;
    @XmlElement(name = "Sparecollections1")
    protected String sparecollections1;
    @XmlElement(name = "Sparecollections2")
    protected String sparecollections2;
    @XmlElement(name = "Collectionstmtmessage")
    protected String collectionstmtmessage;
    @XmlElement(name = "Collsparenum1", required = true)
    protected NullableDecimal collsparenum1;
    @XmlElement(name = "Collsparenum2", required = true)
    protected NullableDecimal collsparenum2;
    @XmlElement(name = "Collsparenum3", required = true)
    protected NullableDecimal collsparenum3;
    @XmlElement(name = "Collsparetext1")
    protected String collsparetext1;
    @XmlElement(name = "Collsparetext2")
    protected String collsparetext2;
    @XmlElement(name = "Collsparetext3")
    protected String collsparetext3;
    @XmlElement(name = "Writeoffflag", required = true)
    protected NullableInt16 writeoffflag;
    @XmlElement(name = "Debtcollectionsagency", required = true)
    protected NullableInt16 debtcollectionsagency;

    /**
     * Gets the value of the collnonstdworkgroup property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollnonstdworkgroup() {
        return collnonstdworkgroup;
    }

    /**
     * Sets the value of the collnonstdworkgroup property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollnonstdworkgroup(String value) {
        this.collnonstdworkgroup = value;
    }

    /**
     * Gets the value of the collectionexcldecision property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollectionexcldecision() {
        return collectionexcldecision;
    }

    /**
     * Sets the value of the collectionexcldecision property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollectionexcldecision(String value) {
        this.collectionexcldecision = value;
    }

    /**
     * Gets the value of the collectionsstage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollectionsstage() {
        return collectionsstage;
    }

    /**
     * Sets the value of the collectionsstage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollectionsstage(String value) {
        this.collectionsstage = value;
    }

    /**
     * Gets the value of the collectionscasetype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollectionscasetype() {
        return collectionscasetype;
    }

    /**
     * Sets the value of the collectionscasetype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollectionscasetype(String value) {
        this.collectionscasetype = value;
    }

    /**
     * Gets the value of the sparecollections1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSparecollections1() {
        return sparecollections1;
    }

    /**
     * Sets the value of the sparecollections1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSparecollections1(String value) {
        this.sparecollections1 = value;
    }

    /**
     * Gets the value of the sparecollections2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSparecollections2() {
        return sparecollections2;
    }

    /**
     * Sets the value of the sparecollections2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSparecollections2(String value) {
        this.sparecollections2 = value;
    }

    /**
     * Gets the value of the collectionstmtmessage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollectionstmtmessage() {
        return collectionstmtmessage;
    }

    /**
     * Sets the value of the collectionstmtmessage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollectionstmtmessage(String value) {
        this.collectionstmtmessage = value;
    }

    /**
     * Gets the value of the collsparenum1 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getCollsparenum1() {
        return collsparenum1;
    }

    /**
     * Sets the value of the collsparenum1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setCollsparenum1(NullableDecimal value) {
        this.collsparenum1 = value;
    }

    /**
     * Gets the value of the collsparenum2 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getCollsparenum2() {
        return collsparenum2;
    }

    /**
     * Sets the value of the collsparenum2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setCollsparenum2(NullableDecimal value) {
        this.collsparenum2 = value;
    }

    /**
     * Gets the value of the collsparenum3 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getCollsparenum3() {
        return collsparenum3;
    }

    /**
     * Sets the value of the collsparenum3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setCollsparenum3(NullableDecimal value) {
        this.collsparenum3 = value;
    }

    /**
     * Gets the value of the collsparetext1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollsparetext1() {
        return collsparetext1;
    }

    /**
     * Sets the value of the collsparetext1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollsparetext1(String value) {
        this.collsparetext1 = value;
    }

    /**
     * Gets the value of the collsparetext2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollsparetext2() {
        return collsparetext2;
    }

    /**
     * Sets the value of the collsparetext2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollsparetext2(String value) {
        this.collsparetext2 = value;
    }

    /**
     * Gets the value of the collsparetext3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollsparetext3() {
        return collsparetext3;
    }

    /**
     * Sets the value of the collsparetext3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollsparetext3(String value) {
        this.collsparetext3 = value;
    }

    /**
     * Gets the value of the writeoffflag property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getWriteoffflag() {
        return writeoffflag;
    }

    /**
     * Sets the value of the writeoffflag property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setWriteoffflag(NullableInt16 value) {
        this.writeoffflag = value;
    }

    /**
     * Gets the value of the debtcollectionsagency property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getDebtcollectionsagency() {
        return debtcollectionsagency;
    }

    /**
     * Sets the value of the debtcollectionsagency property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setDebtcollectionsagency(NullableInt16 value) {
        this.debtcollectionsagency = value;
    }

}
