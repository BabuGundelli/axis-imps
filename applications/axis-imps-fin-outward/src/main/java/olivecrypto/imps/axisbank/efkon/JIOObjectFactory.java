
package olivecrypto.imps.axisbank.efkon;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.axisbank package. 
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
public class JIOObjectFactory {

    private final static QName _SubHeader_QNAME = new QName("http://www.axisbank.com", "subHeader");
  //  private final static QName _AccValidationDetailRequestAmount_QNAME = new QName("http://www.axisbank.com", "Amount");
    private final static QName _AccValidationDetailRequestAccountNumber_QNAME = new QName("http://www.axisbank.com", "AccountNumber");
    private final static QName _SubHeaderServiceRequestVersion_QNAME = new QName("http://www.axisbank.com", "ServiceRequestVersion");
    private final static QName _SubHeaderChannelId_QNAME = new QName("http://www.axisbank.com", "ChannelId");
    private final static QName _SubHeaderRequestUUID_QNAME = new QName("http://www.axisbank.com", "RequestUUID");
    private final static QName _SubHeaderServiceRequestId_QNAME = new QName("http://www.axisbank.com", "ServiceRequestId");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.axisbank
     * 
     */
    public JIOObjectFactory() {
    }

    /**
     * Create an instance of {@link AccValidationDetailRequest }
     * 
     */
   /* public AccValidationDetailRequest createAccValidationDetailRequest() {
        return new AccValidationDetailRequest();
    }*/

    /**
     * Create an instance of {@link SubHeader }
     * 
     */
    public JIOHeader createSubHeader() {
        return new JIOHeader();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SubHeader }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.axisbank.com", name = "subHeader")
    public JAXBElement<JIOHeader> createSubHeader(JIOHeader value) {
        return new JAXBElement<JIOHeader>(_SubHeader_QNAME, JIOHeader.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
   /* @XmlElementDecl(namespace = "http://www.axisbank.com", name = "Amount", scope = AccValidationDetailRequest.class)
    public JAXBElement<String> createAccValidationDetailRequestAmount(String value) {
        return new JAXBElement<String>(_AccValidationDetailRequestAmount_QNAME, String.class, AccValidationDetailRequest.class, value);
    }

    *//**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     *//*
    @XmlElementDecl(namespace = "http://www.axisbank.com", name = "AccountNumber", scope = AccValidationDetailRequest.class)
    public JAXBElement<String> createAccValidationDetailRequestAccountNumber(String value) {
        return new JAXBElement<String>(_AccValidationDetailRequestAccountNumber_QNAME, String.class, AccValidationDetailRequest.class, value);
    }*/

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.axisbank.com", name = "ServiceRequestVersion", scope = JIOHeader.class)
    public JAXBElement<String> createSubHeaderServiceRequestVersion(String value) {
        return new JAXBElement<String>(_SubHeaderServiceRequestVersion_QNAME, String.class, JIOHeader.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.axisbank.com", name = "ChannelId", scope = JIOHeader.class)
    public JAXBElement<String> createSubHeaderChannelId(String value) {
        return new JAXBElement<String>(_SubHeaderChannelId_QNAME, String.class, JIOHeader.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.axisbank.com", name = "RequestUUID", scope = JIOHeader.class)
    public JAXBElement<String> createSubHeaderRequestUUID(String value) {
        return new JAXBElement<String>(_SubHeaderRequestUUID_QNAME, String.class, JIOHeader.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.axisbank.com", name = "ServiceRequestId", scope = JIOHeader.class)
    public JAXBElement<String> createSubHeaderServiceRequestId(String value) {
        return new JAXBElement<String>(_SubHeaderServiceRequestId_QNAME, String.class, JIOHeader.class, value);
    }

}
