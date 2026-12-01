
package http.com_tcs_bancs.mo_response;

import java.math.BigInteger;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the http.com_tcs_bancs.mo_response package. 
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

    private final static QName _ERRORID_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "ERROR_ID");
    private final static QName _CHKSUM_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "CHKSUM");
    private final static QName _TXNPOSNUM_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "TXN_POS_NUM");
    private final static QName _DATE1_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "DATE1");
    private final static QName _TXNPOSTYP_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "TXN_POS_TYP");
    private final static QName _DATE2_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "DATE2");
    private final static QName _SOURCEREFNUM_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "SOURCE_REF_NUM");
    private final static QName _ERRORDESC_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "ERROR_DESC");
    private final static QName _STRING2_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "STRING2");
    private final static QName _STRING1_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "STRING1");
    private final static QName _NUM1_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "NUM1");
    private final static QName _EXCTNDT_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "EXCTN_DT");
    private final static QName _SQNCNUM_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "SQNC_NUM");
    private final static QName _NUM2_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "NUM2");
    private final static QName _EXTREFNUM_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "EXT_REF_NUM");
    private final static QName _INTREFNUM_QNAME = new QName("urn:http://com.tcs.bancs/MO_RESPONSE", "INT_REF_NUM");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: http.com_tcs_bancs.mo_response
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link MORESPONSE }
     * 
     */
    public MORESPONSE createMORESPONSE() {
        return new MORESPONSE();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "ERROR_ID")
    public JAXBElement<String> createERRORID(String value) {
        return new JAXBElement<String>(_ERRORID_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "CHKSUM")
    public JAXBElement<String> createCHKSUM(String value) {
        return new JAXBElement<String>(_CHKSUM_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "TXN_POS_NUM")
    public JAXBElement<BigInteger> createTXNPOSNUM(BigInteger value) {
        return new JAXBElement<BigInteger>(_TXNPOSNUM_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "DATE1")
    public JAXBElement<String> createDATE1(String value) {
        return new JAXBElement<String>(_DATE1_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "TXN_POS_TYP")
    public JAXBElement<BigInteger> createTXNPOSTYP(BigInteger value) {
        return new JAXBElement<BigInteger>(_TXNPOSTYP_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "DATE2")
    public JAXBElement<String> createDATE2(String value) {
        return new JAXBElement<String>(_DATE2_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "SOURCE_REF_NUM")
    public JAXBElement<String> createSOURCEREFNUM(String value) {
        return new JAXBElement<String>(_SOURCEREFNUM_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "ERROR_DESC")
    public JAXBElement<String> createERRORDESC(String value) {
        return new JAXBElement<String>(_ERRORDESC_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "STRING2")
    public JAXBElement<String> createSTRING2(String value) {
        return new JAXBElement<String>(_STRING2_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "STRING1")
    public JAXBElement<String> createSTRING1(String value) {
        return new JAXBElement<String>(_STRING1_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "NUM1")
    public JAXBElement<BigInteger> createNUM1(BigInteger value) {
        return new JAXBElement<BigInteger>(_NUM1_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "EXCTN_DT")
    public JAXBElement<String> createEXCTNDT(String value) {
        return new JAXBElement<String>(_EXCTNDT_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "SQNC_NUM")
    public JAXBElement<BigInteger> createSQNCNUM(BigInteger value) {
        return new JAXBElement<BigInteger>(_SQNCNUM_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "NUM2")
    public JAXBElement<BigInteger> createNUM2(BigInteger value) {
        return new JAXBElement<BigInteger>(_NUM2_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "EXT_REF_NUM")
    public JAXBElement<String> createEXTREFNUM(String value) {
        return new JAXBElement<String>(_EXTREFNUM_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_RESPONSE", name = "INT_REF_NUM")
    public JAXBElement<String> createINTREFNUM(String value) {
        return new JAXBElement<String>(_INTREFNUM_QNAME, String.class, null, value);
    }

}
