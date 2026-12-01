
package olivecrypto.imps.eph.http.com_tcs_bancs.mo_status;

import java.math.BigInteger;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the http.com_tcs_bancs.mo_status package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _SUCCESSFLAG_QNAME = new QName("urn:http://com.tcs.bancs/MO_STATUS", "SUCCESS_FLAG");
    private final static QName _MSGREF_QNAME = new QName("urn:http://com.tcs.bancs/MO_STATUS", "MSG_REF");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: http.com_tcs_bancs.mo_status
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link MOSTATUS }
     * 
     */
    public MOSTATUS createMOSTATUS() {
        return new MOSTATUS();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_STATUS", name = "SUCCESS_FLAG")
    public JAXBElement<BigInteger> createSUCCESSFLAG(BigInteger value) {
        return new JAXBElement<BigInteger>(_SUCCESSFLAG_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_STATUS", name = "MSG_REF")
    public JAXBElement<String> createMSGREF(String value) {
        return new JAXBElement<String>(_MSGREF_QNAME, String.class, null, value);
    }

}
