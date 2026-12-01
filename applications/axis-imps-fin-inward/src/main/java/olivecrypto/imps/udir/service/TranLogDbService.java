package olivecrypto.imps.udir.service;

import java.util.Date;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.MoneyUtil;
@Service
@Slf4j
public class TranLogDbService {
	
	TranLogService tranlogService;
	InwardUtil inwardUtil;
	TranLogDbService(TranLogService tranlogService, InwardUtil inwardUtil){
		this.inwardUtil = inwardUtil;
		this.tranlogService = tranlogService;
		
	}
	
	public TranLog createImpsTranlog(ReqPayData data) {
		TranLog tranlog = new TranLog();
		try {
			tranlog.setTxnid(data.getTxn().getId());
			tranlog.setOriginalTS(data.getTxn().getTs());
			tranlog.setMsgId(data.getHead().getMsgId());
			tranlog.setTxndate(new Date());
			tranlog.setMcc(data.getPayer().getCode());
			tranlog.setMessagetype("0200");
			tranlog.setSource("NPCI");
			tranlog.setSourceIp(inwardUtil.getServerIpPort());
			tranlog.setTid(data.getPayer().getDevice().getCardAccTrId());
			tranlog.setMid(data.getPayer().getDevice().getCardAccIdCode());
			tranlog.setRrn(data.getTxn().getOrgRrn());
			tranlog.setRemittorname(data.getPayer().getName());
			tranlog.setRemittorMobileNumber(data.getPayer().getMobnum());
			tranlog.setRemittormmid(data.getPayer().getMmid());
			tranlog.setBeneaccountnumber(data.getPayee().getAcnum());
			tranlog.setBeneifsc(data.getPayee().getAcifsc());
			String amountInRs = data.getPayer().getAmountValue();
			tranlog.setAmount(Integer.valueOf(Integer.parseInt(MoneyUtil.toPaisa(amountInRs))));
			tranlog = tranlogService.save(tranlog);
		} catch (Exception e) {
			log.error("{}::{}EXCEPTIONl while saving the Tranlog::{}",data.impsReqTrace.apiName, data.impsReqTrace.txnId,e);
		}
		return tranlog;
	}
}
