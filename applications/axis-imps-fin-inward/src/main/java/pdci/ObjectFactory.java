
package pdci;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;



/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the generated package. 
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

    private final static QName _ProcessDataCIResult_QNAME = new QName("ProcessDataCIResultIMPS", "ProcessDataCIResult");
    private final static QName _ProcessDataCIResultRESPDESC_QNAME = new QName("ProcessDataCIResultIMPS", "RESP_DESC");
    private final static QName _ProcessDataCIResultTXNREFNO_QNAME = new QName("ProcessDataCIResultIMPS", "TXN_REF_NO");
    private final static QName _ProcessDataCIResultTXNTIME_QNAME = new QName("ProcessDataCIResultIMPS", "TXN_TIME");
    private final static QName _ProcessDataCIResultTXNDATE_QNAME = new QName("ProcessDataCIResultIMPS", "TXN_DATE");
    private final static QName _ProcessDataCIResultTRANSMISSIONDATE_QNAME = new QName("ProcessDataCIResultIMPS", "TRANSMISSION_DATE");
    private final static QName _ProcessDataCIResultCHANNELID_QNAME = new QName("ProcessDataCIResultIMPS", "CHANNEL_ID");
    private final static QName _ProcessDataCIResultAPIVERSION_QNAME = new QName("ProcessDataCIResultIMPS", "API_VERSION");
    private final static QName _ProcessDataCIResultADDITIONALDATA_QNAME = new QName("ProcessDataCIResultIMPS", "ADDITIONAL_DATA");
    private final static QName _ProcessDataCIResultBANKID_QNAME = new QName("ProcessDataCIResultIMPS", "BANK_ID");
    private final static QName _ProcessDataCIResultSTAN_QNAME = new QName("ProcessDataCIResultIMPS", "STAN");
    private final static QName _ProcessDataCIResultLOCALEID_QNAME = new QName("ProcessDataCIResultIMPS", "LOCALE_ID");
    private final static QName _ProcessDataCIResultRESPCODE_QNAME = new QName("ProcessDataCIResultIMPS", "RESP_CODE");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: generated
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ProcessDataCIResponse }
     * 
     */
    

    /**
     * Create an instance of {@link ProcessDataCIResult }
     * 
     */
    public ProcessDataCIResult createProcessDataCIResult() {
        return new ProcessDataCIResult();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProcessDataCIResult }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "ProcessDataCIResult",scope=ProcessDataCIResult.class)
    public JAXBElement<ProcessDataCIResult> createProcessDataCIResult(ProcessDataCIResult value) {
        return new JAXBElement<ProcessDataCIResult>(_ProcessDataCIResult_QNAME, ProcessDataCIResult.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProcessDataCIResult }{@code >}}
     * 
     */
   

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "RESP_DESC", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultRESPDESC(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultRESPDESC_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "TXN_REF_NO", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultTXNREFNO(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultTXNREFNO_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "TXN_TIME", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultTXNTIME(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultTXNTIME_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "TXN_DATE", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultTXNDATE(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultTXNDATE_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "TRANSMISSION_DATE", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultTRANSMISSIONDATE(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultTRANSMISSIONDATE_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "CHANNEL_ID", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultCHANNELID(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultCHANNELID_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "API_VERSION", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultAPIVERSION(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultAPIVERSION_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "ADDITIONAL_DATA", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultADDITIONALDATA(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultADDITIONALDATA_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "BANK_ID", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultBANKID(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultBANKID_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "STAN", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultSTAN(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultSTAN_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "LOCALE_ID", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultLOCALEID(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultLOCALEID_QNAME, String.class, ProcessDataCIResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "RESP_CODE", scope = ProcessDataCIResult.class)
    public JAXBElement<String> createProcessDataCIResultRESPCODE(String value) {
        return new JAXBElement<String>(_ProcessDataCIResultRESPCODE_QNAME, String.class, ProcessDataCIResult.class, value);
    }

}
