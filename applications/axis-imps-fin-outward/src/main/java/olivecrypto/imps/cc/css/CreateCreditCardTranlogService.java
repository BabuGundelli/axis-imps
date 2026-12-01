package olivecrypto.imps.cc.css;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CreditCardTranlogService;
import olivecrypto.imps.domain.CreditCardTranlog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/**
 * @author BHARGAVKANDHUKURU
 * Service responsible for creating and saving Credit Card transaction log
 * details based on the CSS Validation API response for audit and tracking
 * purposes.
 *
 * The service maps transaction, card, and CSS response details into the
 * CreditCardTranlog entity and persists the transaction log.
 */

@Slf4j
@Service
public class CreateCreditCardTranlogService {

	CreditCardTranlogService creditcardService;
	
	public CreateCreditCardTranlogService(CreditCardTranlogService creditcardService) {
		this.creditcardService = creditcardService;
	}

	public void saveCreditCardTranLog(TranLog tranLog, CreditAmountValidationResponse response,IMPSReqTrace impsReqTrace, boolean valid) {
		try {
			CreditAmountValidationResponse.Header header = response.getResponse().getHeader();
			CreditAmountValidationResponse.CreditAmountValidation validation = response.getResponse().getBody()
					.getCreditAmountValidationResponse();

			String beneAccount = tranLog.getBeneaccountnumber();
			CreditCardTranlog creditCardTranLog = new CreditCardTranlog();
			Date now = new Date();
			creditCardTranLog.setCreatedate(now);
			creditCardTranLog.setUpdatedate(now);
			creditCardTranLog.setTxnid(tranLog.getTxnid());
			creditCardTranLog.setRrn(tranLog.getRrn());
			creditCardTranLog.setAmount(tranLog.getAmount() != null ? String.valueOf(tranLog.getAmount()) : null);
			if (StringUtils.isNotBlank(beneAccount) && beneAccount.length() == 16 && beneAccount.startsWith("91")) {
				// Virtual Credit Card
				creditCardTranLog.setMobile(beneAccount.substring(2, 12));
				creditCardTranLog.setVirtualnumber(beneAccount);				
				/* Using the card number received in the virtual card response while preparing the payment posting request. */
				impsReqTrace.contextMap.put(ReqTraceFields.VIRTUALCREDITCARDNUM, validation.getMaskedCardNo());
			} else {
				// Normal Credit Card
				creditCardTranLog.setCardnumber(beneAccount);
			}
			creditCardTranLog.setVerifyrc(valid ? ResultCode.TXN_SUCESS : ResultCode.INVALID_MAS);
			if (header != null) {
				if (StringUtils.isNotBlank(header.getResult())) {
					creditCardTranLog.setResult(header.getResult());
				}
				if (StringUtils.isNotBlank(header.getRespDesc())) {
					creditCardTranLog.setRespdescription(header.getRespDesc());
				}
				if (StringUtils.isNotBlank(header.getRespCode())) {
					creditCardTranLog.setResponsecode(header.getRespCode());
				}
			}
			if (validation != null) {
				if (StringUtils.isNotBlank(validation.getIsAllowed())) {
					creditCardTranLog.setAllow(validation.getIsAllowed());
				}

				if (StringUtils.isNotBlank(validation.getCardHolderName())) {
					creditCardTranLog.setCardholdername(validation.getCardHolderName());
				}
			}
			creditcardService.save(creditCardTranLog);
			impsReqTrace.addNewEntry("CREDITCARDTRANLOG_SAVED");
		} catch (Exception e) {
			log.error("{}::{} Exception while saving CSS Validation Response in CreditCard tranlog table",impsReqTrace.txnId, impsReqTrace.apiName, e);
		}
	}
}