
package http.com_tcs_bancs.mo_out_vrtl_acnt_dtl;

import java.math.BigInteger;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the http.com_tcs_bancs.mo_out_vrtl_acnt_dtl package. 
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

    private final static QName _BENACNTREFTYP_QNAME = new QName("urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", "BEN_ACNT_REF_TYP");
    private final static QName _BENACNTREF_QNAME = new QName("urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", "BEN_ACNT_REF");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: http.com_tcs_bancs.mo_out_vrtl_acnt_dtl
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", name = "BEN_ACNT_REF")
    public JAXBElement<String> createBENACNTREF(String value) {
        return new JAXBElement<String>(_BENACNTREF_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", name = "BEN_ACNT_REF_TYP")
    public JAXBElement<BigInteger> createBENACNTREFTYP(BigInteger value) {
        return new JAXBElement<BigInteger>(_BENACNTREFTYP_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link MOOUTVRTLACNTDTL }
     * 
     */
    public MOOUTVRTLACNTDTL createMOOUTVRTLACNTDTL() {
        return new MOOUTVRTLACNTDTL();
    }

}
