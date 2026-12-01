package olivecrypto.imps.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOUtil;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.CBSTranlogService;
import olivecrypto.imps.dao.service.PropertyConfigurationService;
import olivecrypto.imps.domain.CBSTranlog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.service.CoreBankReversalService;
import olivecrypto.imps.service.CreditAndReversalService;
import olivecrypto.imps.util.ISOHelper;
import olivecrypto.imps.util.UtilOutward;

/*
 * Service to process reversal of transactions in CBS for failed transactions in Axis. 
 * This will be called from Axis response listener when transaction is failed in Axis after posting to CBS. 
 * This will prepare reversal ISO message and send to CBS through credit and reversal service.
 */
@Service
@Slf4j
public class CoreBankReversalServiceImpl implements CoreBankReversalService {

	CreditAndReversalService creditAndReversalService;
	PropertyConfigurationService propertyService;
	CBSTranlogService cbsTranlogServiceImpl;
	
	// Constructor injection of required services
	public CoreBankReversalServiceImpl(CreditAndReversalService creditAndReversalService,PropertyConfigurationService propertyService,CBSTranlogService cbsTranlogServiceImpl) {
		this.creditAndReversalService = creditAndReversalService;
		this.propertyService=propertyService;
		this.cbsTranlogServiceImpl = cbsTranlogServiceImpl;
	}
	/*
	 *  Method to process reversal of transaction in CBS. 
	 *  This method is annotated with @Async to process reversal asynchronously.
	 */
	@Override
	@Async
	public void processReversal(TranLog tranLog) {
		CBSTranlog cbsTranlog =  cbsTranlogServiceImpl.findByTxnid(tranLog.getTxnid());
		ISOMsg debitReq = null;
		try {
			//checking whether cbsTranlog and cbsdata is null or empty before unpacking the ISO message. If it is null or empty, log a warning and skip the ISO unpacking process.
		    if(cbsTranlog == null || cbsTranlog.getCbsdata() == null || cbsTranlog.getCbsdata().isEmpty()) {
		    	log.warn("{}: CBS transaction log or cbsdata is null/empty, skipping ISO unpacking",tranLog.getTxnid());
				return;
		    }else {
				debitReq = ISOHelper.fromPackedString(cbsTranlog.getCbsdata());
		    }
			ISOMsg revIsoReq = reverseTransaction(tranLog, debitReq);
			// Sending reversal request to CBS through credit and reversal service with a timeout of 30 seconds.
			creditAndReversalService.processDebitReversalReqToCBS(revIsoReq, tranLog.getCbsMuxName(), 30000L);
		} catch (Exception e) {
			log.error("{}: Exception while processing reversal for transaction in CBS error:{}", tranLog.getTxnid(), e);
			return;
		}
	}
	
	// Method to prepare reversal ISO message based on the transaction log details.
	public ISOMsg reverseTransaction(TranLog tranLog,ISOMsg debitReq) {
    log.info("{}: Preparing reversal ISO message for RRN:{}",tranLog.getTxnid(),tranLog.getRrn());
	
	ISOMsg msg = new ISOMsg();
	try {
			msg.setMTI("1420");
			String f56 = "1200" + tranLog.getRrn() + debitReq.getString(12)+ ISOUtil.zeropad(String.valueOf("211".length()), 2) + "211";
			msg.set(4,tranLog.getAmount().toString());
			msg.set(3,"400000");
			msg.set(11,debitReq.getString(11)!=null?debitReq.getString(11):tranLog.getRrn());
			msg.set(12, debitReq.getString(12));
			msg.set(14,debitReq.getString(14));
			msg.set(17, debitReq.getString(17));
			msg.set(24, "400");
			msg.set(30,ISOUtil.zeropad(debitReq.getString(4),16)+ISOUtil.zeropad(debitReq.getString(4),16));
			msg.set(32, debitReq.getString(32));
			msg.set(34, debitReq.getString(34));
			msg.set(39, "   ");
			msg.set(41,debitReq.getString(41));
			msg.set(42,debitReq.getString(42));
			msg.set(43,debitReq.getString(43));
			if(debitReq.hasField(46))
			msg.set(46,debitReq.getString(46).replace("D", "C"));
			msg.set(49,"INR");
			msg.set(56, f56);
			msg.set(102,ISOUtil.strpad("211",11)+ISOUtil.strpad(tranLog.getRemittoraccountnumber().substring(0, 3),8)+ISOUtil.strpad(tranLog.getRemittoraccountnumber(),19));
			msg.set(103,"  "+ISOUtil.strpad("211",11)+ISOUtil.strpad(tranLog.getCreditaccountnumber().substring(0, 3),8)+ISOUtil.strpad(tranLog.getCreditaccountnumber(), 19));
			msg.set(123, debitReq.getString(123));
			String debitAcccountNarration = null, creditAccountNarration = null, transactionRemark = null;
		    SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
		    String date1=sdf.format(new Date());
		    
		    String[] f125 = Optional.ofNullable(tranLog.getAuxremarks()).orElse("").split("\\~");
            debitAcccountNarration = f125.length > 0 ? f125[0] : "";
			creditAccountNarration ="IMPS/"+"P2A"+"/"+tranLog.getRrn()+"/"+tranLog.getRemittoraccountnumber()+"/"+date1;
			transactionRemark = f125.length > 2 ? f125[2] : "";
			
			if (debitAcccountNarration.length() > 49)
				debitAcccountNarration = debitAcccountNarration.substring(0, 49);
			else
				debitAcccountNarration = UtilOutward.padright(debitAcccountNarration, 49, ' ');
			if (creditAccountNarration.length() > 49)
				creditAccountNarration = creditAccountNarration.substring(0, 49);
			else
				creditAccountNarration = UtilOutward.padright(creditAccountNarration, 49, ' ');
			
			String rev125 = debitAcccountNarration+"~"+creditAccountNarration+"~"+transactionRemark;
			msg.set(125,rev125);
			if(debitReq.hasField(126))
				msg.set(126,debitReq.getString(126));
			if(debitReq.hasField(127))
				msg.set(127,debitReq.getString(127));

		} catch (ISOException e) {
			log.error("{}: Exception while preparing reversal ISO message error:{}",tranLog.getTxnid(),e);
		}catch (Exception e) {
			log.error("{}: Exception while preparing reversal ISO message error:{}",tranLog.getTxnid(),e);
		}
		return msg;

	}
}
