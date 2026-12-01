
package http.com_tcs_bancs.mo_inp_vrtl_acnt_dtl;

import java.math.BigDecimal;
import java.math.BigInteger;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the http.com_tcs_bancs.mo_inp_vrtl_acnt_dtl package. 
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

    private final static QName _RSRVDSTR1_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_STR1");
    private final static QName _RSRVDSTR2_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_STR2");
    private final static QName _RSRVDSTR3_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_STR3");
    private final static QName _RSRVDNUM2_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_NUM2");
    private final static QName _RSRVDNUM3_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_NUM3");
    private final static QName _RSRVDNUM1_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_NUM1");
    private final static QName _RSRVDDATE1_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_DATE1");
    private final static QName _UNIQREQIDENTIFIER_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "UNIQ_REQ_IDENTIFIER");
    private final static QName _RSRVDDATE3_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_DATE3");
    private final static QName _RSRVDDATE2_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "RSRVD_DATE2");
    private final static QName _AMT_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "AMT");
    private final static QName _INSTRUMENTID_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "INSTRUMENT_ID");
    private final static QName _BANKREF_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "BANKREF");
    private final static QName _BENNM_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "BEN_NM");
    private final static QName _SNDRACNT_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "SNDR_ACNT");
    private final static QName _VRTLACNTNUM_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "VRTL_ACNT_NUM");
    private final static QName _ACNTREF_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "ACNT_REF");
    private final static QName _EXECDATE_QNAME = new QName("urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", "EXEC_DATE");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: http.com_tcs_bancs.mo_inp_vrtl_acnt_dtl
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link MOINPVRTLACNTDTL }
     * 
     */
    public MOINPVRTLACNTDTL createMOINPVRTLACNTDTL() {
        return new MOINPVRTLACNTDTL();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_STR1")
    public JAXBElement<String> createRSRVDSTR1(String value) {
        return new JAXBElement<String>(_RSRVDSTR1_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_STR2")
    public JAXBElement<String> createRSRVDSTR2(String value) {
        return new JAXBElement<String>(_RSRVDSTR2_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_STR3")
    public JAXBElement<String> createRSRVDSTR3(String value) {
        return new JAXBElement<String>(_RSRVDSTR3_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_NUM2")
    public JAXBElement<BigInteger> createRSRVDNUM2(BigInteger value) {
        return new JAXBElement<BigInteger>(_RSRVDNUM2_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_NUM3")
    public JAXBElement<BigInteger> createRSRVDNUM3(BigInteger value) {
        return new JAXBElement<BigInteger>(_RSRVDNUM3_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_NUM1")
    public JAXBElement<BigInteger> createRSRVDNUM1(BigInteger value) {
        return new JAXBElement<BigInteger>(_RSRVDNUM1_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_DATE1")
    public JAXBElement<String> createRSRVDDATE1(String value) {
        return new JAXBElement<String>(_RSRVDDATE1_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "UNIQ_REQ_IDENTIFIER")
    public JAXBElement<String> createUNIQREQIDENTIFIER(String value) {
        return new JAXBElement<String>(_UNIQREQIDENTIFIER_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_DATE3")
    public JAXBElement<String> createRSRVDDATE3(String value) {
        return new JAXBElement<String>(_RSRVDDATE3_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "RSRVD_DATE2")
    public JAXBElement<String> createRSRVDDATE2(String value) {
        return new JAXBElement<String>(_RSRVDDATE2_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "AMT")
    public JAXBElement<BigDecimal> createAMT(BigDecimal value) {
        return new JAXBElement<BigDecimal>(_AMT_QNAME, BigDecimal.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "INSTRUMENT_ID")
    public JAXBElement<BigInteger> createINSTRUMENTID(BigInteger value) {
        return new JAXBElement<BigInteger>(_INSTRUMENTID_QNAME, BigInteger.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "BANKREF")
    public JAXBElement<String> createBANKREF(String value) {
        return new JAXBElement<String>(_BANKREF_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "BEN_NM")
    public JAXBElement<String> createBENNM(String value) {
        return new JAXBElement<String>(_BENNM_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "SNDR_ACNT")
    public JAXBElement<String> createSNDRACNT(String value) {
        return new JAXBElement<String>(_SNDRACNT_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "VRTL_ACNT_NUM")
    public JAXBElement<String> createVRTLACNTNUM(String value) {
        return new JAXBElement<String>(_VRTLACNTNUM_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "ACNT_REF")
    public JAXBElement<String> createACNTREF(String value) {
        return new JAXBElement<String>(_ACNTREF_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL", name = "EXEC_DATE")
    public JAXBElement<String> createEXECDATE(String value) {
        return new JAXBElement<String>(_EXECDATE_QNAME, String.class, null, value);
    }

}
