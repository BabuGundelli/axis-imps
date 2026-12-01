
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeAccountStrategyEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeAccountStrategyEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AuthorisationStrategyParticipation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ScoringStrategyParticipation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="CreditLimitStrategyParticipation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="CollectionsStrategyParticipation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ProductChangeStrategyParticipation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="RepricingStrategyParticipation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="CommunicationsStrategyParticipation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ScoringStrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeScoringStrategyEntity" minOccurs="0"/>
 *         &lt;element name="CreditLimitStrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeCreditLimitStrategyEntity" minOccurs="0"/>
 *         &lt;element name="CollectionsStrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeCollectionsStrategyEntity" minOccurs="0"/>
 *         &lt;element name="ProductChangeStrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeProductChangeStrategyEntity" minOccurs="0"/>
 *         &lt;element name="RepricingStrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeRepricingStrategyEntity" minOccurs="0"/>
 *         &lt;element name="CommunicationsStrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeCommunicationsStrategyEntity" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeAccountStrategyEntity", propOrder = {
    "authorisationStrategyParticipation",
    "scoringStrategyParticipation",
    "creditLimitStrategyParticipation",
    "collectionsStrategyParticipation",
    "productChangeStrategyParticipation",
    "repricingStrategyParticipation",
    "communicationsStrategyParticipation",
    "scoringStrategy",
    "creditLimitStrategy",
    "collectionsStrategy",
    "productChangeStrategy",
    "repricingStrategy",
    "communicationsStrategy"
})
public class ProbeAccountStrategyEntity {

    @XmlElement(name = "AuthorisationStrategyParticipation")
    protected boolean authorisationStrategyParticipation;
    @XmlElement(name = "ScoringStrategyParticipation")
    protected boolean scoringStrategyParticipation;
    @XmlElement(name = "CreditLimitStrategyParticipation")
    protected boolean creditLimitStrategyParticipation;
    @XmlElement(name = "CollectionsStrategyParticipation")
    protected boolean collectionsStrategyParticipation;
    @XmlElement(name = "ProductChangeStrategyParticipation")
    protected boolean productChangeStrategyParticipation;
    @XmlElement(name = "RepricingStrategyParticipation")
    protected boolean repricingStrategyParticipation;
    @XmlElement(name = "CommunicationsStrategyParticipation")
    protected boolean communicationsStrategyParticipation;
    @XmlElement(name = "ScoringStrategy")
    protected ProbeScoringStrategyEntity scoringStrategy;
    @XmlElement(name = "CreditLimitStrategy")
    protected ProbeCreditLimitStrategyEntity creditLimitStrategy;
    @XmlElement(name = "CollectionsStrategy")
    protected ProbeCollectionsStrategyEntity collectionsStrategy;
    @XmlElement(name = "ProductChangeStrategy")
    protected ProbeProductChangeStrategyEntity productChangeStrategy;
    @XmlElement(name = "RepricingStrategy")
    protected ProbeRepricingStrategyEntity repricingStrategy;
    @XmlElement(name = "CommunicationsStrategy")
    protected ProbeCommunicationsStrategyEntity communicationsStrategy;

    /**
     * Gets the value of the authorisationStrategyParticipation property.
     * 
     */
    public boolean isAuthorisationStrategyParticipation() {
        return authorisationStrategyParticipation;
    }

    /**
     * Sets the value of the authorisationStrategyParticipation property.
     * 
     */
    public void setAuthorisationStrategyParticipation(boolean value) {
        this.authorisationStrategyParticipation = value;
    }

    /**
     * Gets the value of the scoringStrategyParticipation property.
     * 
     */
    public boolean isScoringStrategyParticipation() {
        return scoringStrategyParticipation;
    }

    /**
     * Sets the value of the scoringStrategyParticipation property.
     * 
     */
    public void setScoringStrategyParticipation(boolean value) {
        this.scoringStrategyParticipation = value;
    }

    /**
     * Gets the value of the creditLimitStrategyParticipation property.
     * 
     */
    public boolean isCreditLimitStrategyParticipation() {
        return creditLimitStrategyParticipation;
    }

    /**
     * Sets the value of the creditLimitStrategyParticipation property.
     * 
     */
    public void setCreditLimitStrategyParticipation(boolean value) {
        this.creditLimitStrategyParticipation = value;
    }

    /**
     * Gets the value of the collectionsStrategyParticipation property.
     * 
     */
    public boolean isCollectionsStrategyParticipation() {
        return collectionsStrategyParticipation;
    }

    /**
     * Sets the value of the collectionsStrategyParticipation property.
     * 
     */
    public void setCollectionsStrategyParticipation(boolean value) {
        this.collectionsStrategyParticipation = value;
    }

    /**
     * Gets the value of the productChangeStrategyParticipation property.
     * 
     */
    public boolean isProductChangeStrategyParticipation() {
        return productChangeStrategyParticipation;
    }

    /**
     * Sets the value of the productChangeStrategyParticipation property.
     * 
     */
    public void setProductChangeStrategyParticipation(boolean value) {
        this.productChangeStrategyParticipation = value;
    }

    /**
     * Gets the value of the repricingStrategyParticipation property.
     * 
     */
    public boolean isRepricingStrategyParticipation() {
        return repricingStrategyParticipation;
    }

    /**
     * Sets the value of the repricingStrategyParticipation property.
     * 
     */
    public void setRepricingStrategyParticipation(boolean value) {
        this.repricingStrategyParticipation = value;
    }

    /**
     * Gets the value of the communicationsStrategyParticipation property.
     * 
     */
    public boolean isCommunicationsStrategyParticipation() {
        return communicationsStrategyParticipation;
    }

    /**
     * Sets the value of the communicationsStrategyParticipation property.
     * 
     */
    public void setCommunicationsStrategyParticipation(boolean value) {
        this.communicationsStrategyParticipation = value;
    }

    /**
     * Gets the value of the scoringStrategy property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeScoringStrategyEntity }
     *     
     */
    public ProbeScoringStrategyEntity getScoringStrategy() {
        return scoringStrategy;
    }

    /**
     * Sets the value of the scoringStrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeScoringStrategyEntity }
     *     
     */
    public void setScoringStrategy(ProbeScoringStrategyEntity value) {
        this.scoringStrategy = value;
    }

    /**
     * Gets the value of the creditLimitStrategy property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeCreditLimitStrategyEntity }
     *     
     */
    public ProbeCreditLimitStrategyEntity getCreditLimitStrategy() {
        return creditLimitStrategy;
    }

    /**
     * Sets the value of the creditLimitStrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeCreditLimitStrategyEntity }
     *     
     */
    public void setCreditLimitStrategy(ProbeCreditLimitStrategyEntity value) {
        this.creditLimitStrategy = value;
    }

    /**
     * Gets the value of the collectionsStrategy property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeCollectionsStrategyEntity }
     *     
     */
    public ProbeCollectionsStrategyEntity getCollectionsStrategy() {
        return collectionsStrategy;
    }

    /**
     * Sets the value of the collectionsStrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeCollectionsStrategyEntity }
     *     
     */
    public void setCollectionsStrategy(ProbeCollectionsStrategyEntity value) {
        this.collectionsStrategy = value;
    }

    /**
     * Gets the value of the productChangeStrategy property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeProductChangeStrategyEntity }
     *     
     */
    public ProbeProductChangeStrategyEntity getProductChangeStrategy() {
        return productChangeStrategy;
    }

    /**
     * Sets the value of the productChangeStrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeProductChangeStrategyEntity }
     *     
     */
    public void setProductChangeStrategy(ProbeProductChangeStrategyEntity value) {
        this.productChangeStrategy = value;
    }

    /**
     * Gets the value of the repricingStrategy property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeRepricingStrategyEntity }
     *     
     */
    public ProbeRepricingStrategyEntity getRepricingStrategy() {
        return repricingStrategy;
    }

    /**
     * Sets the value of the repricingStrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeRepricingStrategyEntity }
     *     
     */
    public void setRepricingStrategy(ProbeRepricingStrategyEntity value) {
        this.repricingStrategy = value;
    }

    /**
     * Gets the value of the communicationsStrategy property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeCommunicationsStrategyEntity }
     *     
     */
    public ProbeCommunicationsStrategyEntity getCommunicationsStrategy() {
        return communicationsStrategy;
    }

    /**
     * Sets the value of the communicationsStrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeCommunicationsStrategyEntity }
     *     
     */
    public void setCommunicationsStrategy(ProbeCommunicationsStrategyEntity value) {
        this.communicationsStrategy = value;
    }

}
