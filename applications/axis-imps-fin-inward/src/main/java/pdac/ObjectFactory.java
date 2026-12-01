
package pdac;


import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import olivecrypto.imps.axisbank.efkon.ProcessDataCI;
import pdci.ProcessDataCIResult;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the tem package. 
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

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: tem
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ProcessDataCI }
     * 
     */
    public ProcessDataCIResponse createProcessDataCIResponse() {
        return new ProcessDataCIResponse();
    }
    
    @XmlElementDecl(namespace = "ProcessDataCIResultIMPS", name = "ProcessDataCIResult", scope = ProcessDataCIResponse.class)
    public JAXBElement<ProcessDataCIResult> createProcessDataCIResponseProcessDataCIResult(ProcessDataCIResult value) {
        return new JAXBElement<ProcessDataCIResult>(_ProcessDataCIResult_QNAME, ProcessDataCIResult.class, ProcessDataCIResponse.class, value);
    }
}
