package olivecrypto.imps.reqpay.service;

import static org.mockito.Mockito.lenient;

import org.mockito.Mock;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.util.ResultCode;

class TestUtil {

	@Mock
	static PropertyService propertyService;
    static CBSResponseCode successCbsCode() {
        CBSResponseCode code = new CBSResponseCode();
        code.setCbsrc("00");
        code.setImpsrc(ResultCode.TXN_SUCESS);
        code.setDescription("SUCCESS");
        return code;
    }

    static CBSResponseCode failureCbsCode() {
        CBSResponseCode code = new CBSResponseCode();
        code.setCbsrc("91");
        code.setImpsrc(ResultCode.ISSUER_INOPERATIVE);
        code.setDescription("FAILURE");
        return code;
    }
    
    public static void mockProperty(String source, String name, String value) {
        PropertyConfiguration pc = new PropertyConfiguration();
        pc.setPropertyValue(value);
        lenient().when(propertyService.findBySourceAndPropertyName(source, name))
                .thenReturn(pc);
    }
}
