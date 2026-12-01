
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerHierarchyStructure complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="IssuerHierarchyStructure">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="LevelDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyLevelDetails" minOccurs="0"/>
 *         &lt;element name="LevelAccounts" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfIssuerHierarchyLevelAccount" minOccurs="0"/>
 *         &lt;element name="LevelCards" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfIssuerHierarchyLevelCard" minOccurs="0"/>
 *         &lt;element name="LevelPeople" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfPerson" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IssuerHierarchyStructure", propOrder = {
    "levelDetails",
    "levelAccounts",
    "levelCards",
    "levelPeople"
})
public class IssuerHierarchyStructure {

    @XmlElement(name = "LevelDetails")
    protected IssuerHierarchyLevelDetails levelDetails;
    @XmlElement(name = "LevelAccounts")
    protected ArrayOfIssuerHierarchyLevelAccount levelAccounts;
    @XmlElement(name = "LevelCards")
    protected ArrayOfIssuerHierarchyLevelCard levelCards;
    @XmlElement(name = "LevelPeople")
    protected ArrayOfPerson levelPeople;

    /**
     * Gets the value of the levelDetails property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerHierarchyLevelDetails }
     *     
     */
    public IssuerHierarchyLevelDetails getLevelDetails() {
        return levelDetails;
    }

    /**
     * Sets the value of the levelDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerHierarchyLevelDetails }
     *     
     */
    public void setLevelDetails(IssuerHierarchyLevelDetails value) {
        this.levelDetails = value;
    }

    /**
     * Gets the value of the levelAccounts property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIssuerHierarchyLevelAccount }
     *     
     */
    public ArrayOfIssuerHierarchyLevelAccount getLevelAccounts() {
        return levelAccounts;
    }

    /**
     * Sets the value of the levelAccounts property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIssuerHierarchyLevelAccount }
     *     
     */
    public void setLevelAccounts(ArrayOfIssuerHierarchyLevelAccount value) {
        this.levelAccounts = value;
    }

    /**
     * Gets the value of the levelCards property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIssuerHierarchyLevelCard }
     *     
     */
    public ArrayOfIssuerHierarchyLevelCard getLevelCards() {
        return levelCards;
    }

    /**
     * Sets the value of the levelCards property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIssuerHierarchyLevelCard }
     *     
     */
    public void setLevelCards(ArrayOfIssuerHierarchyLevelCard value) {
        this.levelCards = value;
    }

    /**
     * Gets the value of the levelPeople property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfPerson }
     *     
     */
    public ArrayOfPerson getLevelPeople() {
        return levelPeople;
    }

    /**
     * Sets the value of the levelPeople property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfPerson }
     *     
     */
    public void setLevelPeople(ArrayOfPerson value) {
        this.levelPeople = value;
    }

}
