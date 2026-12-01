package olivecrypto.imps.account.enquiry;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.AccountsTypeConfigService;
import olivecrypto.imps.domain.AccountsTypeConfig;

@Service
@Slf4j
public class AccTypeValidationService {
	
	AccountsTypeConfigService accountsTypeConfigService;
	  
	  public AccTypeValidationService(@Nullable AccountsTypeConfigService accountsTypeConfigService) {
	    this.accountsTypeConfigService = accountsTypeConfigService;
	  }
	  
	  public String accountTypeValidations(String schemeType, IMPSReqTrace reqTrace) {
	    try {
	      String schemtype = (String)reqTrace.contextMap.get("SCHEMTYPE");
	      schemeType = StringUtils.hasText(schemeType) ? schemeType : schemtype;
	      if (StringUtils.hasText(schemeType)) {
	        log.info("{}::{} SchemeType:{} Received from CBS for Account Type Validations",reqTrace.txnId, reqTrace.apiName, schemeType );
	        AccountsTypeConfig accconfig = this.accountsTypeConfigService.findBySchemetype(schemeType);
	        if (accconfig != null) {
	          return accconfig.getAccounttype();
	        } 
	        log.info("{}::{}SchemaType Not Available in the tbl_accounts_configuration table for SchemeType:{} so AccType Setting as SAVINGS", new Object[] { reqTrace.txnId, reqTrace.apiName, schemeType });
	        return "SAVINGS";
	      } 
	      log.info("{}::{} SchemeType not Received from CBS so, AccType Setting as SAVINGS", reqTrace.txnId, reqTrace.apiName);
	      return "SAVINGS";
	    } catch (Exception e) {
	      log.error("{} :: {} Exception while accountTypeValidations", reqTrace.apiName, reqTrace.txnId);
	      return null;
	    } 
	  }
	

}
