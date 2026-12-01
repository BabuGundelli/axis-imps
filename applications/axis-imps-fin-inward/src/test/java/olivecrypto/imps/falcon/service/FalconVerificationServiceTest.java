
package olivecrypto.imps.falcon.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class FalconVerificationServiceTest {

	@Mock
	private PropertyService propertyService;

	@Mock
	private FalconinwardpostingService falconInwardPosting;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@InjectMocks
	private FalconVerificationService falconVerificationService;

	private ReqChkTxnData data;

	private UdirVo vo;

	@BeforeEach
	void setUp() {

		data = new ReqChkTxnData();

		data.impsReqTrace = new IMPSReqTrace();
		data.impsReqTrace.apiName = "FALCON_INWARD";
		data.impsReqTrace.txnId = "TXN123";

		vo = new UdirVo();
	}

	private void mockFalconProperty(String value) {

		PropertyConfiguration property = new PropertyConfiguration();
		property.setPropertyValue(value);

		when(propertyService.findBySourceAndPropertyName("imps.inward.falcon", "falcon.disable")).thenReturn(property);
	}

	@Test
	void falconVerification_FalconDisabled_ShouldSkipVerification() throws IMPSException {

		mockFalconProperty("true");

		assertDoesNotThrow(() -> falconVerificationService.falconVerification(data, vo));

		verifyNoInteractions(falconInwardPosting);
	}

	@Test
	void falconVerification_FalconDisabledUppercase_ShouldSkipVerification() throws IMPSException {

		mockFalconProperty("TRUE");

		assertDoesNotThrow(() -> falconVerificationService.falconVerification(data, vo));

		verifyNoInteractions(falconInwardPosting);
	}

	@Test
	void falconVerification_FalconEnabledApproved_ShouldPass() throws IMPSException {

		mockFalconProperty("false");

		when(falconInwardPosting.processInwardFalconposting(any())).thenReturn(ResultCode.APPROVED);

		assertDoesNotThrow(() -> falconVerificationService.falconVerification(data, vo));

		verify(falconInwardPosting, times(1)).processInwardFalconposting(any());
	}

	@Test
	void falconVerification_FalconFailureFR_ShouldThrowIMPSException() {

		mockFalconProperty("false");

		when(falconInwardPosting.processInwardFalconposting(any())).thenReturn("FR");

		IMPSException exception = assertThrows(IMPSException.class,
				() -> falconVerificationService.falconVerification(data, vo));

	}

	@Test
	void falconVerification_FalconFailureOtherCode_ShouldThrowIMPSException() {

		mockFalconProperty("false");

		when(falconInwardPosting.processInwardFalconposting(any())).thenReturn("05");

		assertThrows(IMPSException.class, () -> falconVerificationService.falconVerification(data, vo));
	}

	@Test
	void falconVerification_NullFalconResponse_ShouldThrowIMPSException() {

		mockFalconProperty("false");

		when(falconInwardPosting.processInwardFalconposting(any())).thenReturn(null);

		assertThrows(IMPSException.class, () -> falconVerificationService.falconVerification(data, vo));
	}
}
