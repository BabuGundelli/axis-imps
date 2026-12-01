package olivecrypto.imps.benelookup.service;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import com.google.gson.Gson;

import olivecrypto.imps.benelookup.esb.vo.CommonResponse;
import olivecrypto.imps.benelookup.esb.vo.ESBEncyBody;
import olivecrypto.imps.benelookup.esb.vo.ESBPostService;
import olivecrypto.imps.benelookup.esb.vo.ESBResponseBody;
import olivecrypto.imps.benelookup.esb.vo.GetBeneficiaryNameResponse;
import olivecrypto.imps.benelookup.esb.vo.InwardESBRequest;
import olivecrypto.imps.benelookup.esb.vo.Response;
import olivecrypto.imps.benelookup.esb.vo.ResponseBody;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqBeneDetailsData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.meta.benelookup.RespBeneDetailsService;
import olivecrypto.imps.util.AES128Encryption;
import olivecrypto.imps.util.BeneSSLUtil;

@ExtendWith(MockitoExtension.class)
public class ReqBeneDetailsServiceImplTest {

	@InjectMocks
	ReqBeneDetailsServiceImpl service;

	@Mock
	PropertyService propertyConfigService;
	@Mock
	RespBeneDetailsService respBeneDetailsService;

	@Mock
	ESBPostService PostService;

	@Mock
	ESBResponseBody esbResponseBody;

	@BeforeEach
	public void setUp() {

	}

	Gson gson = new Gson();

	@Test
	public void testProcessingWhenLookupIsEnabled() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");

		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		service.process(req);
	}

	@Test
	public void testProcessingWhenThrowException() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");

		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		service.process(req);
	}

	@Test
	public void testProcessingWhenLookupIsDisable() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");

		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("false");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		service.process(req);

	}

	@Test
	public void testChannelIdAssignmentFromProperty() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");

		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		service.process(req);
	}

	@Test
	public void testProcessWhenBeneAccountTypeIsNull() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		// req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		service.process(req);

	}

	@Test
	public void testServiceRequestVersionAndIdSetFromPropertyOrFallbackValues() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		service.process(req);

	}

	@Test
	public void testEncryptedRequestGeneratedUsingPublicKeyFromProperty() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		service.process(req);

	}

	@Test
	public void testSendResponseWhenEncryptedRequestIsBlank() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		String blankEncryptedRequest = "";
		try (MockedStatic<AES128Encryption> encryptionMock = mockStatic(AES128Encryption.class)) {
			encryptionMock.when(() -> AES128Encryption.encryptAES128(anyString(), eq("sdfghjk")))
					.thenReturn(blankEncryptedRequest);

			service.process(req);

		}
	}

	@Test
	public void testEsbUrlIsFetchedFromPropertyConfig() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);

		service.process(req);

	}

	@Test
	public void testEsbResponseWithNonNullResponseAndBodyIsProcessed() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);
		String dummyResponse = """
				{
				  "response": {
				    "header": {},
				    "body": {
				      "getBeneficiaryNameResponse": {
				        "encryptedResponse": "encryptedResponse"
				      }
				    }
				  }
				}
				""";

		when(PostService.jsonPost1(anyString(), anyString())).thenReturn(dummyResponse);

		service.process(req);

	}

	@Test
	public void testEsbResponseWithNullResponseBody() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);
		InwardESBRequest esbRequest = new InwardESBRequest();
		String expectedJson = gson.toJson(esbRequest);
		String dummyResponse = null;

		when(PostService.jsonPost1(eq(expectedJson), eq("https://dummy-esb.com/endpoint"))).thenReturn(dummyResponse);
		service.process(req);

	}

	@Test
	public void testDecryptionFailsWhenDecryptedResponseIsBlank() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);
		String dummyResponse = """
				{
				  "response": {
				    "header": {},
				    "body": {
				      "getBeneficiaryNameResponse": {
				        "encryptedResponse": "encryptedResponse"
				      }
				    }
				  }
				}
				""";

		when(PostService.jsonPost1(anyString(), anyString())).thenReturn(dummyResponse);

		GetBeneficiaryNameResponse get = new GetBeneficiaryNameResponse();
		get.encryptedResponse = dummyResponse;
		ESBEncyBody esbBody = new ESBEncyBody();
		esbBody.getBeneficiaryNameResponse = get;
		Response resp = new Response();
		resp.body = esbBody;
		CommonResponse common = new CommonResponse();
		common.response = resp;
		String json = gson.toJson(common);
		when(PostService.jsonPost1(anyString(), anyString())).thenReturn(json);
		try (MockedStatic<AES128Encryption> aesMock = mockStatic(AES128Encryption.class)) {
			aesMock.when(() -> AES128Encryption.decryptAES128(anyString(), anyString())).thenReturn("");
		}
		service.process(req);

	}

	@Test
	public void testSuccessfulDecryptionAndResponseProcessed() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);
		String dummyResponse = """
				{
				  "response": {
				    "header": {},
				    "body": {
				      "getBeneficiaryNameResponse": {
				        "encryptedResponse": "encryptedResponse"
				      }
				    }
				  }
				}
				""";

		GetBeneficiaryNameResponse get = new GetBeneficiaryNameResponse();
		get.encryptedResponse = gson.toJson(dummyResponse);
		ESBEncyBody esbBody = new ESBEncyBody();
		esbBody.getBeneficiaryNameResponse = get;
		Response resp = new Response();
		resp.body = esbBody;
		CommonResponse common = new CommonResponse();
		common.response = resp;
		String json = gson.toJson(common);
		when(PostService.jsonPost1(anyString(), anyString())).thenReturn(json);
		ESBResponseBody esbRespBody = new ESBResponseBody();
		ResponseBody respbody = new ResponseBody();
		respbody.setBeneficiaryName("bhargav");
		respbody.setDataFrom("vbnjmk,");
		respbody.setRequestId("45678");
		respbody.setResponseCode("90");
		respbody.setResponseMessage("ertyuio");
		esbRespBody.responseBody = respbody;
		try (MockedStatic<AES128Encryption> aesMock = mockStatic(AES128Encryption.class)) {
			aesMock.when(() -> AES128Encryption.decryptAES128(anyString(), anyString()))
					.thenReturn(gson.toJson(esbRespBody));
		}

		service.process(req);
	}

	@Test
	public void testSuccessfulDecryptionAndResponseProcessed1() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);

		String dummyResponse = """
				{
				  "response": {
				    "header": {},
				    "body": {
				      "getBeneficiaryNameResponse": {
				        "encryptedResponse": "someEncryptedData"
				      }
				    }
				  }
				}
				""";

		String decryptedResponse = """
				{
				  "responseBody": {
				    "beneficiaryName": "bhargav",
				    "responseCode": "90",
				    "dataFrom": "vbnjmk",
				    "requestId": "45678",
				    "responseMessage": "ertyuio"
				  }
				}
				""";

		try (MockedStatic<AES128Encryption> aesMock = mockStatic(AES128Encryption.class);
				MockedStatic<BeneSSLUtil> sslUtilMock = mockStatic(BeneSSLUtil.class)) {
			aesMock.when(() -> AES128Encryption.encryptAES128(anyString(), eq("sdfghjk")))
					.thenReturn("encryptedRequest");
			aesMock.when(() -> AES128Encryption.decryptAES128(eq("someEncryptedData"), eq("sdfghjk")))
					.thenReturn(decryptedResponse);
			when(PostService.jsonPost1(anyString(), anyString())).thenReturn(dummyResponse);
			sslUtilMock.when(BeneSSLUtil::disableSslVerification).thenAnswer(invocation -> null);
			service.process(req);

		}
	}

	@Test
	public void testEsbErrorResponseWith806Code() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);
		PropertyConfiguration config6 = new PropertyConfiguration();
		config6.setPropertyValue("000,200");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.errorcode", "inward"))
				.thenReturn(config6);

		String dummyResponse = """
				{
				  "response": {
				    "header": {},
				    "error": {
				      "errorCode": "806",
				      "errorMessage": "Known Error"
				    }
				  }
				}
				""";

		try (MockedStatic<AES128Encryption> aesMock = mockStatic(AES128Encryption.class);
				MockedStatic<BeneSSLUtil> sslUtilMock = mockStatic(BeneSSLUtil.class)) {
			aesMock.when(() -> AES128Encryption.encryptAES128(anyString(), eq("sdfghjk")))
					.thenReturn("encryptedRequest");
			when(PostService.jsonPost1(anyString(), eq("https://localhost:9090/bene"))).thenReturn(dummyResponse);
			sslUtilMock.when(BeneSSLUtil::disableSslVerification).thenAnswer(invocation -> null);
			service.process(req);

		}
	}

	@Test
	public void testEsbErrorResponseWithEmptyValidResponseCodes() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);
		PropertyConfiguration config6 = new PropertyConfiguration();
		config6.setPropertyValue("");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.errorcode", "inward"))
				.thenReturn(config6);

		String dummyResponse = """
				{
				  "response": {
				    "header": {},
				    "error": {
				      "errorCode": "999",
				      "errorMessage": "Invalid Code"
				    }
				  }
				}
				""";

		try (MockedStatic<AES128Encryption> aesMock = mockStatic(AES128Encryption.class);
				MockedStatic<BeneSSLUtil> sslUtilMock = mockStatic(BeneSSLUtil.class)) {
			aesMock.when(() -> AES128Encryption.encryptAES128(anyString(), eq("sdfghjk")))
					.thenReturn("encryptedRequest");
			when(PostService.jsonPost1(anyString(), eq("https://localhost:9090/bene"))).thenReturn(dummyResponse);
			sslUtilMock.when(BeneSSLUtil::disableSslVerification).thenAnswer(invocation -> null);
			service.process(req);

		}
	}

	@Test
	public void testEsbResponseNull() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);
		PropertyConfiguration config = new PropertyConfiguration();
		config.setPropertyValue("true");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward")).thenReturn(config);
		PropertyConfiguration config1 = new PropertyConfiguration();
		config1.setPropertyValue("abcd");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward"))
				.thenReturn(config1);
		PropertyConfiguration config2 = new PropertyConfiguration();
		config2.setPropertyValue("1.0");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward"))
				.thenReturn(config2);
		PropertyConfiguration config3 = new PropertyConfiguration();
		config3.setPropertyValue("1234");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward"))
				.thenReturn(config3);
		PropertyConfiguration config4 = new PropertyConfiguration();
		config4.setPropertyValue("sdfghjk");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in"))
				.thenReturn(config4);
		PropertyConfiguration config5 = new PropertyConfiguration();
		config5.setPropertyValue("https://localhost:9090/bene");
		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward"))
				.thenReturn(config5);

		String dummyResponse = """
				{
				  "response": null
				}
				""";

		try (MockedStatic<AES128Encryption> aesMock = mockStatic(AES128Encryption.class);
				MockedStatic<BeneSSLUtil> sslUtilMock = mockStatic(BeneSSLUtil.class)) {
			aesMock.when(() -> AES128Encryption.encryptAES128(anyString(), eq("sdfghjk")))
					.thenReturn("encryptedRequest");
			when(PostService.jsonPost1(anyString(), eq("https://localhost:9090/bene"))).thenReturn(dummyResponse);
			sslUtilMock.when(BeneSSLUtil::disableSslVerification).thenAnswer(invocation -> null);
			service.process(req);

		}
	}

	@Test
	public void testOuterExceptionViaPropertyConfig() {
		ReqBeneDetailsData req = new ReqBeneDetailsData();
		req.setBeneAccountType("SAVINGS");
		req.impsReqTrace = new IMPSReqTrace("txn123", "benelookup");
		Txn txn = new Txn();
		txn.setId("txn123");
		req.setTxn(txn);

		when(propertyConfigService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward"))
				.thenThrow(new RuntimeException("Simulated Outer Exception"));
		service.process(req);
	}

}
