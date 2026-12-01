package olivecrypto.imps.serviceImpl;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.dao.service.AccountProvidersService;
import olivecrypto.imps.dao.service.ImpsAuditLogService;
import olivecrypto.imps.data.RespAccPvd;
import olivecrypto.imps.data.RespListAccPvdData;
import olivecrypto.imps.domain.AccountProviders;
import olivecrypto.imps.domain.ImpsAuditLog;
import olivecrypto.imps.meta.RespListAccProviderService;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
@Slf4j
public class RespListAccProviderServiceImpl implements RespListAccProviderService {
	
	AccountProvidersService accountProvidersService;	
	ImpsAuditLogService impsAuditLogService;	
	String ipAddress;
	
	public RespListAccProviderServiceImpl(AccountProvidersService accountProvidersService,
			ImpsAuditLogService impsAuditLogService) {
		this.accountProvidersService = accountProvidersService;
		this.impsAuditLogService = impsAuditLogService;
	}

	@PostConstruct
	public void init() {
		InetAddress ipAddr = null;
		try {
			ipAddr = InetAddress.getLocalHost();
			ipAddress = ipAddr.getHostAddress();
		} catch (UnknownHostException e) {
		}
	}
	
	public void process(RespListAccPvdData data) {
		IMPSReqTrace reqTrace = data.impsReqTrace;
		Result<String> response = new Result<String>();
		try {
			reqTrace.addNewEntry("STORING RESPLISTACCPROVIDER DATA IN ACCOUNTPROVIDERS TABLE");
			log.info("STORING RESPLISTACCPROVIDER DATA IN ACCOUNTPROVIDERS TABLE" +Log.toJson(data)+ Log.toXmlString(data.respListAccPvd));
			log.debug("{} :: {} started storing RespListAccPvd data In accountproviders table", reqTrace.txnId, reqTrace.apiName);
			String api = PayConstant.LIST_ACC_PVD.name();
			api = api!=null?api:"ListAccPvd";
			ImpsAuditLog impsAuditLog=new ImpsAuditLog();
			impsAuditLog.setApi(api);
			int noOfNewRecords = 0;
			int noOfUpdatingRecords = 0;
			List<RespAccPvd> accPvdListData = data.respAccPvdListData.respAccPvd;
			for (RespAccPvd accPvdListData1 : accPvdListData) {
				AccountProviders accProviders = accountProvidersService.findByIfsc(accPvdListData1.getIfsc());
				if (accProviders == null) {
					accProviders = new AccountProviders();
					accProviders.setIin(accPvdListData1.getIin());
					accProviders.setCreatedBy("IMPSSWITCH");
					accProviders.setCreatedDate(new Date());
					accProviders.setUpdatedBy("IMPSSWITCH");
					accProviders.setUrl(accPvdListData1.getUrl());
					accProviders.setSpocEmail(accPvdListData1.getSpocEmail());
					accProviders.setProds(accPvdListData1.getProds());
					accProviders.setSpocName(accPvdListData1.getSpocName());
					accProviders.setActive(accPvdListData1.getActive());
					accProviders.setIfsc(accPvdListData1.getIfsc());
					accProviders.setName(accPvdListData1.getName());
					accProviders.setSpocPhone(accPvdListData1.getSpocPhone());
					accProviders.setNbin(accPvdListData1.getIin().substring(0, 4));
					noOfNewRecords++;
					impsAuditLog.setCreatedDate(new Date());
					accountProvidersService.save(accProviders);
				} else {
					accProviders.setActive(accPvdListData1.getActive());
					accProviders.setNbin(accPvdListData1.getIin().substring(0, 4));
					accProviders.setIfsc(accPvdListData1.getIfsc());
					accProviders.setName(accPvdListData1.getName());
					accProviders.setUpdatedDate(new Date());
					accProviders.setUpdatedBy("IMPSSWITCH");
					noOfUpdatingRecords++;
					impsAuditLog.setUpdatedDate(new Date());
					accountProvidersService.save(accProviders);
				}
			}
			impsAuditLog.setUpdatedrecords(noOfUpdatingRecords);
			impsAuditLog.setNewrecords(noOfNewRecords);
			impsAuditLog.setIpaddress(ipAddress);
			impsAuditLog.setStatus(ReqTraceFields.SUCCESS);
			impsAuditLog.setUpdatedDate(new Date());
			impsAuditLogService.save(impsAuditLog);		
			reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			reqTrace.log();
		} catch (Exception e) {
			reqTrace.addNewEntry("EXCEPTION WHILE STORING RESPLISTACCPROVIDER DATA IN ACCOUNTPROVIDERS TABLE");
			log.error("{} :: {} Exception while storing RespListAccPvd data In accountproviders table", reqTrace.txnId, reqTrace.apiName);
			response.setCode(ResultCode.ISSUER_INOPERATIVE);
			reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	 }

}
