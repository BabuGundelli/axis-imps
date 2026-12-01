
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeScoringStrategyEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeScoringStrategyEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Riskscore" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Riskindex" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score2" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index2" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score3" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index3" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score4" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index4" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score5" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index5" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score6" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index6" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score7" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index7" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score8" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index8" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score9" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index9" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score10" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index10" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score11" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index11" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Score12" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Index12" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Goodbadflag" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Sparetext" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Sparenumber" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeScoringStrategyEntity", propOrder = {
    "riskscore",
    "riskindex",
    "score2",
    "index2",
    "score3",
    "index3",
    "score4",
    "index4",
    "score5",
    "index5",
    "score6",
    "index6",
    "score7",
    "index7",
    "score8",
    "index8",
    "score9",
    "index9",
    "score10",
    "index10",
    "score11",
    "index11",
    "score12",
    "index12",
    "goodbadflag",
    "sparetext",
    "sparenumber"
})
public class ProbeScoringStrategyEntity {

    @XmlElement(name = "Riskscore", required = true)
    protected NullableDecimal riskscore;
    @XmlElement(name = "Riskindex", required = true)
    protected NullableInt16 riskindex;
    @XmlElement(name = "Score2", required = true)
    protected NullableDecimal score2;
    @XmlElement(name = "Index2", required = true)
    protected NullableInt16 index2;
    @XmlElement(name = "Score3", required = true)
    protected NullableDecimal score3;
    @XmlElement(name = "Index3", required = true)
    protected NullableInt16 index3;
    @XmlElement(name = "Score4", required = true)
    protected NullableDecimal score4;
    @XmlElement(name = "Index4", required = true)
    protected NullableInt16 index4;
    @XmlElement(name = "Score5", required = true)
    protected NullableDecimal score5;
    @XmlElement(name = "Index5", required = true)
    protected NullableInt16 index5;
    @XmlElement(name = "Score6", required = true)
    protected NullableDecimal score6;
    @XmlElement(name = "Index6", required = true)
    protected NullableInt16 index6;
    @XmlElement(name = "Score7", required = true)
    protected NullableDecimal score7;
    @XmlElement(name = "Index7", required = true)
    protected NullableInt16 index7;
    @XmlElement(name = "Score8", required = true)
    protected NullableDecimal score8;
    @XmlElement(name = "Index8", required = true)
    protected NullableInt16 index8;
    @XmlElement(name = "Score9", required = true)
    protected NullableDecimal score9;
    @XmlElement(name = "Index9", required = true)
    protected NullableInt16 index9;
    @XmlElement(name = "Score10", required = true)
    protected NullableDecimal score10;
    @XmlElement(name = "Index10", required = true)
    protected NullableInt16 index10;
    @XmlElement(name = "Score11", required = true)
    protected NullableDecimal score11;
    @XmlElement(name = "Index11", required = true)
    protected NullableInt16 index11;
    @XmlElement(name = "Score12", required = true)
    protected NullableDecimal score12;
    @XmlElement(name = "Index12", required = true)
    protected NullableInt16 index12;
    @XmlElement(name = "Goodbadflag")
    protected String goodbadflag;
    @XmlElement(name = "Sparetext")
    protected String sparetext;
    @XmlElement(name = "Sparenumber", required = true)
    protected NullableDecimal sparenumber;

    /**
     * Gets the value of the riskscore property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getRiskscore() {
        return riskscore;
    }

    /**
     * Sets the value of the riskscore property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setRiskscore(NullableDecimal value) {
        this.riskscore = value;
    }

    /**
     * Gets the value of the riskindex property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getRiskindex() {
        return riskindex;
    }

    /**
     * Sets the value of the riskindex property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setRiskindex(NullableInt16 value) {
        this.riskindex = value;
    }

    /**
     * Gets the value of the score2 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore2() {
        return score2;
    }

    /**
     * Sets the value of the score2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore2(NullableDecimal value) {
        this.score2 = value;
    }

    /**
     * Gets the value of the index2 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex2() {
        return index2;
    }

    /**
     * Sets the value of the index2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex2(NullableInt16 value) {
        this.index2 = value;
    }

    /**
     * Gets the value of the score3 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore3() {
        return score3;
    }

    /**
     * Sets the value of the score3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore3(NullableDecimal value) {
        this.score3 = value;
    }

    /**
     * Gets the value of the index3 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex3() {
        return index3;
    }

    /**
     * Sets the value of the index3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex3(NullableInt16 value) {
        this.index3 = value;
    }

    /**
     * Gets the value of the score4 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore4() {
        return score4;
    }

    /**
     * Sets the value of the score4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore4(NullableDecimal value) {
        this.score4 = value;
    }

    /**
     * Gets the value of the index4 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex4() {
        return index4;
    }

    /**
     * Sets the value of the index4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex4(NullableInt16 value) {
        this.index4 = value;
    }

    /**
     * Gets the value of the score5 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore5() {
        return score5;
    }

    /**
     * Sets the value of the score5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore5(NullableDecimal value) {
        this.score5 = value;
    }

    /**
     * Gets the value of the index5 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex5() {
        return index5;
    }

    /**
     * Sets the value of the index5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex5(NullableInt16 value) {
        this.index5 = value;
    }

    /**
     * Gets the value of the score6 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore6() {
        return score6;
    }

    /**
     * Sets the value of the score6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore6(NullableDecimal value) {
        this.score6 = value;
    }

    /**
     * Gets the value of the index6 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex6() {
        return index6;
    }

    /**
     * Sets the value of the index6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex6(NullableInt16 value) {
        this.index6 = value;
    }

    /**
     * Gets the value of the score7 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore7() {
        return score7;
    }

    /**
     * Sets the value of the score7 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore7(NullableDecimal value) {
        this.score7 = value;
    }

    /**
     * Gets the value of the index7 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex7() {
        return index7;
    }

    /**
     * Sets the value of the index7 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex7(NullableInt16 value) {
        this.index7 = value;
    }

    /**
     * Gets the value of the score8 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore8() {
        return score8;
    }

    /**
     * Sets the value of the score8 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore8(NullableDecimal value) {
        this.score8 = value;
    }

    /**
     * Gets the value of the index8 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex8() {
        return index8;
    }

    /**
     * Sets the value of the index8 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex8(NullableInt16 value) {
        this.index8 = value;
    }

    /**
     * Gets the value of the score9 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore9() {
        return score9;
    }

    /**
     * Sets the value of the score9 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore9(NullableDecimal value) {
        this.score9 = value;
    }

    /**
     * Gets the value of the index9 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex9() {
        return index9;
    }

    /**
     * Sets the value of the index9 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex9(NullableInt16 value) {
        this.index9 = value;
    }

    /**
     * Gets the value of the score10 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore10() {
        return score10;
    }

    /**
     * Sets the value of the score10 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore10(NullableDecimal value) {
        this.score10 = value;
    }

    /**
     * Gets the value of the index10 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex10() {
        return index10;
    }

    /**
     * Sets the value of the index10 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex10(NullableInt16 value) {
        this.index10 = value;
    }

    /**
     * Gets the value of the score11 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore11() {
        return score11;
    }

    /**
     * Sets the value of the score11 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore11(NullableDecimal value) {
        this.score11 = value;
    }

    /**
     * Gets the value of the index11 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex11() {
        return index11;
    }

    /**
     * Sets the value of the index11 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex11(NullableInt16 value) {
        this.index11 = value;
    }

    /**
     * Gets the value of the score12 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getScore12() {
        return score12;
    }

    /**
     * Sets the value of the score12 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setScore12(NullableDecimal value) {
        this.score12 = value;
    }

    /**
     * Gets the value of the index12 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIndex12() {
        return index12;
    }

    /**
     * Sets the value of the index12 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIndex12(NullableInt16 value) {
        this.index12 = value;
    }

    /**
     * Gets the value of the goodbadflag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGoodbadflag() {
        return goodbadflag;
    }

    /**
     * Sets the value of the goodbadflag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGoodbadflag(String value) {
        this.goodbadflag = value;
    }

    /**
     * Gets the value of the sparetext property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSparetext() {
        return sparetext;
    }

    /**
     * Sets the value of the sparetext property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSparetext(String value) {
        this.sparetext = value;
    }

    /**
     * Gets the value of the sparenumber property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getSparenumber() {
        return sparenumber;
    }

    /**
     * Sets the value of the sparenumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setSparenumber(NullableDecimal value) {
        this.sparenumber = value;
    }

}
