package olivecrypto.imps.benelookup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.beneNameLookUp.BeneLookUpRequest;
import olivecrypto.imps.beneNameLookUp.BeneLookUpResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;

@ExtendWith(MockitoExtension.class)
public class BeneLookUpServiceImplTest {

	@InjectMocks
	BeneLookUpServiceImpl service;

	@BeforeEach
	public void setup() {

	}

	@Test
	public void testValidRequest() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456789");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);
	}

	@Test
	public void testValidationRequestIdNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		trace.setApiName("BeneLookup");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> result = (Result<BeneLookUpResponse>) dr.getResult();
		dr.setResult(result);
		service.processRequest(req, dr);
	}

	@Test
	public void testValidationRequestIdLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setAccountnumber("ACC123456");
		req.setRequestid("12345667489256143547585695784645235");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		trace.setApiName("BeneLookup");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> result = (Result<BeneLookUpResponse>) dr.getResult();
		dr.setResult(result);
		service.processRequest(req, dr);
	
	}

	@Test
	public void testValidationRequestIdNotValidFormate() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setAccountnumber("ACC123456");
		req.setRequestid("123$%^");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		trace.setApiName("BeneLookup");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> result = (Result<BeneLookUpResponse>) dr.getResult();
		dr.setResult(result);
		service.processRequest(req, dr);
		
	}

	@Test
	public void testValidationAccountNumberNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		// req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		trace.setApiName("BeneLookup");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		service.processRequest(req, dr);
	}

	@Test
	public void testValidationAccountNumberLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC12345678345678i934567894567845675tyu567567567");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationAccountNumberNotValidFormate() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC1%$#7567567");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationIfscNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		// req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);
	}

	@Test
	public void testValidationIfscLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234sdfghjker");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationIfscNotValidFormat() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("A#$%^");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationSourceChannelIdentifierNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		// req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationSourceChannelIdentifierLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELIDdfghjkertyudfghjxcvbxcvbdfgcv");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationSourceChannelIdentifierNotValidFormat() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("#^&*(");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationMobServiceProviderIdNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		// req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationMobServiceProviderIdLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERIDsdfghjkdfghjsdfghjdfghjdfg");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationMobServiceProviderIdNotValidFormat() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PR#@%^");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationSubProdTypeNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		// req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationSubProdTypeLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENsdfghjkdfghjkfghjkdfghjdfghjdfghE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationSubProdTypeNotValidFormat() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("45^%fg#@");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationRemitterNameNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		// req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationRemitterNameLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		String name = "A".repeat(100);
		req.setRemittername(name);
		req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationRemitterTypeNotFound() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		// req.setRemittertype("PERSON");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationRemitterTypeLengthExceded() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("PERSONdfghjnfghjfghfgh");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationRemitterTypeNotValidFormat() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("RAM");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}

	@Test
	public void testValidationPersonOrEntity() {
		BeneLookUpRequest req = new BeneLookUpRequest();
		req.setRequestid("REQ123456");
		req.setAccountnumber("ACC123456");
		req.setIfsc("AXIS0001234");
		req.setSourcechannelidentifier("CHANNELID");
		req.setMobserviceproviderid("PROVIDERID");
		req.setSubprodtype("BENE");
		req.setRemittername("Bhargav Kandhukuru");
		req.setRemittertype("%^&8");
		req.setPayermcc("1234");
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.setTxnId("TXN123");
		req.setImpsReqTrace(trace);
		DeferredResult<Result<BeneLookUpResponse>>  dr = new DeferredResult<Result<BeneLookUpResponse>>();
		Result<BeneLookUpResponse> re = new Result<BeneLookUpResponse>();
		dr.setResult(re);
		service.processRequest(req, dr);

	}
}
