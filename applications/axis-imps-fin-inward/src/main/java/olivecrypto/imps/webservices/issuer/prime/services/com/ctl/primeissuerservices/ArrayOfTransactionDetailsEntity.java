
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfTransactionDetailsEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfTransactionDetailsEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TransactionDetailsEntity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}TransactionDetailsEntity" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfTransactionDetailsEntity", propOrder = {
    "transactionDetailsEntity"
})
public class ArrayOfTransactionDetailsEntity {

    @XmlElement(name = "TransactionDetailsEntity", nillable = true)
    protected List<TransactionDetailsEntity> transactionDetailsEntity;

    /**
     * Gets the value of the transactionDetailsEntity property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the transactionDetailsEntity property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransactionDetailsEntity().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TransactionDetailsEntity }
     * 
     * 
     */
    public List<TransactionDetailsEntity> getTransactionDetailsEntity() {
        if (transactionDetailsEntity == null) {
            transactionDetailsEntity = new ArrayList<TransactionDetailsEntity>();
        }
        return this.transactionDetailsEntity;
    }

}
