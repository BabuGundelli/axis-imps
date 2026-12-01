
package ns3;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the ns3 package. 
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

    private final static QName _AccValidationDetailRecord_QNAME = new QName("NS3", "AccValidationDetailRecord");
    private final static QName _AccValidationDetailResponseErrDesc_QNAME = new QName("NS3", "errDesc");
    private final static QName _AccValidationDetailResponseErrCode_QNAME = new QName("NS3", "errCode");
    private final static QName _AccValidationDetailRecordAccountNumber_QNAME = new QName("NS3", "AccountNumber");
    private final static QName _AccValidationDetailRecordCustomerName_QNAME = new QName("NS3", "CustomerName");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: ns3
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AccValidationDetailResponse }
     * 
     */
    public AccValidationDetailResponse createAccValidationDetailResponse() {
        return new AccValidationDetailResponse();
    }

    /**
     * Create an instance of {@link AccValidationDetailRecord }
     * 
     */
    public AccValidationDetailRecord createAccValidationDetailRecord() {
        return new AccValidationDetailRecord();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AccValidationDetailRecord }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "NS3", name = "AccValidationDetailRecord")
    public JAXBElement<AccValidationDetailRecord> createAccValidationDetailRecord(AccValidationDetailRecord value) {
        return new JAXBElement<AccValidationDetailRecord>(_AccValidationDetailRecord_QNAME, AccValidationDetailRecord.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "NS3", name = "errDesc", scope = AccValidationDetailResponse.class)
    public JAXBElement<String> createAccValidationDetailResponseErrDesc(String value) {
        return new JAXBElement<String>(_AccValidationDetailResponseErrDesc_QNAME, String.class, AccValidationDetailResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AccValidationDetailRecord }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "NS3", name = "AccValidationDetailRecord", scope = AccValidationDetailResponse.class)
    public JAXBElement<AccValidationDetailRecord> createAccValidationDetailResponseAccValidationDetailRecord(AccValidationDetailRecord value) {
        return new JAXBElement<AccValidationDetailRecord>(_AccValidationDetailRecord_QNAME, AccValidationDetailRecord.class, AccValidationDetailResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "NS3", name = "errCode", scope = AccValidationDetailResponse.class)
    public JAXBElement<String> createAccValidationDetailResponseErrCode(String value) {
        return new JAXBElement<String>(_AccValidationDetailResponseErrCode_QNAME, String.class, AccValidationDetailResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "NS3", name = "AccountNumber", scope = AccValidationDetailRecord.class)
    public JAXBElement<String> createAccValidationDetailRecordAccountNumber(String value) {
        return new JAXBElement<String>(_AccValidationDetailRecordAccountNumber_QNAME, String.class, AccValidationDetailRecord.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "NS3", name = "CustomerName", scope = AccValidationDetailRecord.class)
    public JAXBElement<String> createAccValidationDetailRecordCustomerName(String value) {
        return new JAXBElement<String>(_AccValidationDetailRecordCustomerName_QNAME, String.class, AccValidationDetailRecord.class, value);
    }

}
