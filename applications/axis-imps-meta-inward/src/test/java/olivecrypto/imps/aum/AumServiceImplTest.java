package olivecrypto.imps.aum;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AumServiceImplTest {

    private final AumServiceImpl aumService = new AumServiceImpl();

//    @Test
//    public void testReadRespons_validXml_returnsAccDetails() {
//        String xml = """
//            <soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
//                <soap:Body>
//                    <Get_AcntDtlResponse>
//                        <return>
//                            <Status>SUCCESS</Status>
//                            <Response_Code>00</Response_Code>
//                            <Account_Number>123456789</Account_Number>
//                            <MobileNumber>9876543210</MobileNumber>
//                        </return>
//                    </Get_AcntDtlResponse>
//                </soap:Body>
//            </soap:Envelope>
//            """;
//
//        AccDetails accDetails = aumService.readRespons(xml);
//
//        assertNotNull(accDetails);
//        assertEquals("SUCCESS", accDetails.getStatus());
//        assertEquals("00", accDetails.getResponseCode());
//        assertEquals("123456789", accDetails.getAccountNumber());
//        assertEquals("9876543210", accDetails.getMobileNumber());
//    }

    @Test
    public void testReadRespons_invalidXml_returnsNull() {
        String invalidXml = "<invalid><xml></xml>";

        AccDetails accDetails = aumService.readRespons(invalidXml);

        assertNull(accDetails);
    }
    
    
    @Test
    public void testGetByMobileNoNbinMas_successResponse() throws Exception {
        AumServiceImpl spyService = Mockito.spy(new AumServiceImpl());

        String channelId = "CH123";
        String url1 = "https://dummy.com/service";
        String mobile = "9876543210";
        String mas = "MAS123";
        String action = "SomeAction";
        String mockRequestXml = "<soap>request</soap>";
        String mockResponseXml = "<soap>response</soap>";

        AccDetails accDetails = new AccDetails();
        accDetails.setStatus("SUCCESS");
        accDetails.setAccountNumber("123456789");
        doReturn(mockRequestXml).when(spyService).createSOAPRequest(channelId, mobile, mas);
        doReturn(mockResponseXml).when(spyService).requestToHost1(mockRequestXml, action, url1);
        doReturn(accDetails).when(spyService).readRespons(mockResponseXml);
//        String channelId, String url1, ReqValAddData reqValAddData, String action
        String result = spyService.getByMobileNoNbinMas(channelId, url1, any(), action);

        assertEquals("123456789", result);
    }

    @Test
    public void testGetByMobileNoNbinMas_failureStatus() throws Exception {
        AumServiceImpl spyService = Mockito.spy(new AumServiceImpl());

        String channelId = "CH001";
        String url1 = "https://fail.com/service";
        String mobile = "9999999999";
        String mas = "FAILMAS";
        String action = "FailAction";

        doReturn("<soap>req</soap>").when(spyService).createSOAPRequest(any(), any(), any());
        doReturn("<soap>res</soap>").when(spyService).requestToHost1(any(), any(), any());

        AccDetails accDetails = new AccDetails();
        accDetails.setStatus("FAILED");
        accDetails.setAccountNumber("0000");
        doReturn(accDetails).when(spyService).readRespons(any());

        String result = spyService.getByMobileNoNbinMas(channelId, url1, any(), action);
        assertNull(result); 
    }

    @Test
    public void testGetByMobileNoNbinMas_nullResponse() throws Exception {
        AumServiceImpl spyService = Mockito.spy(new AumServiceImpl());
        doReturn("<soap>req</soap>").when(spyService).createSOAPRequest(any(), any(), any());
        doReturn("<soap>res</soap>").when(spyService).requestToHost1(any(), any(), any());
        doReturn(null).when(spyService).readRespons(any());

        String result = spyService.getByMobileNoNbinMas(any(), any(), any(),any());
        assertNull(result);
    }
}
