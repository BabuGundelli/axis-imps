package olivecrypto.imps.reqpay.service;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.AccountsTypeConfigService;
import olivecrypto.imps.domain.AccountsTypeConfig;
import olivecrypto.imps.util.ReqTraceFields;

@Component
@Slf4j
public class AccTypeValidationService {
	
	AccountsTypeConfigService accountsTypeConfigService;
	
	public AccTypeValidationService(AccountsTypeConfigService accountsTypeConfigService) {
		this.accountsTypeConfigService=accountsTypeConfigService;
	}

	
	public String accountTypeValidations(String schemeType, IMPSReqTrace reqTrace) {
		try {
			if (StringUtils.hasText(schemeType)) {
				AccountsTypeConfig accconfig = accountsTypeConfigService.findBySchemetype(schemeType);
				if (accconfig != null) {
					return accconfig.getAccounttype();
				} else {
					log.info(
							"{}::{}SchemaType Not Available in the tbl_accounts_configuration table for SchemeType:{} so AccType Setting as SAVINGS",
							reqTrace.txnId, reqTrace.apiName, schemeType);
					return ReqTraceFields.SAVINGS;
				}
			} else {
				log.info("{}::{} SchemeType not Received from CBS so, AccType Setting as SAVINGS", reqTrace.txnId,
						reqTrace.apiName);

			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while accountTypeValidations::{}", reqTrace.apiName, reqTrace.txnId, e);
		}
		return ReqTraceFields.SAVINGS;
	}
}
