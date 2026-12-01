package olivecrypto.imps.benelookup.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.data.RespBeneDetailsData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.RespBeneDetails;

@ExtendWith(MockitoExtension.class)
public class RespBeneDetailsServiceImplTest {
	@InjectMocks
	RespBeneDetailsServiceImpl service;

	@Mock
	ImpsErrorCodeService impsErrorCodeService;
	@Mock
	ImpsProperties impsProperties;

	@BeforeEach
	public void setup() {
		 MockitoAnnotations.openMocks(this);
		    impsProperties = mock(ImpsProperties.class);
		    when(impsProperties.webclientAddrMeta()).thenReturn("http://mockurl.com");
		    when(impsProperties.webclientCodecMaxInMemorySize()).thenReturn(30);
		    service = new RespBeneDetailsServiceImpl(impsProperties);
		    service.impsErrorCodeService = impsErrorCodeService;
		    service.init();
	}

	@Test
	public void testProcess_withSuccessResponse() {
		String name = "A".repeat(201);
		RespBeneDetailsData resp = buildSampleResponse("SUCCESS", "00", name);
		service.process(resp);
		assertEquals("00", resp.getRespErrorCode());
	}

	@Test
	public void testProcess_withFailureResponse() {
		String name = "A".repeat(201);
		RespBeneDetailsData resp = buildSampleResponse("FAILURE", "12", name);
		when(impsErrorCodeService.findByNpciRc("12")).thenReturn(null);
		service.process(resp);
		assertEquals("12", resp.getRespErrorCode());
	}

	@Test
	public void testProcess_ThrowsException() {
		String name = "A".repeat(201);
		RespBeneDetailsData resp = buildSampleResponse("FAILURE", "12", name);
		when(impsErrorCodeService.findByNpciRc("12")).thenThrow(new RuntimeException("Simulated DB failure"));
		service.process(resp);
	}

	@Test
	public void testProcess_withBenenameLengthAbove199() {
		String name = "B".repeat(200);
		RespBeneDetailsData resp = buildSampleResponse("SUCCESS", "00", "name");
		resp.setRespBeneName(name);
		service.process(resp);
	}

	@Test
	public void testProcess_withBenenameLengthBelow199() {
		String name = "B".repeat(180);
		RespBeneDetailsData resp = buildSampleResponse("SUCCESS", "00", "name");
		resp.setRespBeneName(name);
		service.process(resp);
	}

	private RespBeneDetailsData buildSampleResponse(String tagResp, String errorCode, String benename) {
		RespBeneDetailsData resp = new RespBeneDetailsData();
		resp.setRespBeneName(benename);
		resp.setImpsReqTrace(new IMPSReqTrace());
		Txn txn = new Txn();
		txn.setId("TXN123");
		resp.setTxn(txn);
		PayTrans pay = new PayTrans();
		pay.setSubProdType("P2A");
		RespBeneDetails respBeneDetails = new RespBeneDetails();
		respBeneDetails.setTxn(pay);
		resp.setRespBeneDetails(respBeneDetails);
		resp.setRespErrorCode(errorCode);
		resp.setResp(tagResp);
		return resp;
	}
}
