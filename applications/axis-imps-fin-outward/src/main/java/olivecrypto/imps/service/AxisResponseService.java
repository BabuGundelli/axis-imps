
package olivecrypto.imps.service;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.jpos.iso.ISOMsg;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.TransactionDetailsVo;
import olivecrypto.imps.dao.service.CBSResponseCodeService;
import olivecrypto.imps.dao.service.CumulativeLimitsService;
import olivecrypto.imps.dao.service.CumulativeMccsService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.CumulativeLimits;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class AxisResponseService {

    private PropertyService propertyService;
    private TranLogService tranLogService;
    private CumulativeLimitsService cumulativeLimitsService;
   // private CumulativeMccsService cumulativeMccsService;
    private CumulativeMccValidationsEnableService cumulativeMccValidationsEnableService;
    CBSResponseCodeService cbsResponseCodeService;
    
    public AxisResponseService(PropertyService propertyService,TranLogService tranLogService,CBSResponseCodeService cbsResponseCodeService,
			CumulativeLimitsService cumulativeLimitsService, CumulativeMccsService cumulativeMccsService,
			CumulativeMccValidationsEnableService cumulativeMccValidationsEnableService, Gson gson) {
		this.propertyService = propertyService;
		this.tranLogService = tranLogService;
		this.cumulativeLimitsService = cumulativeLimitsService;
		//this.cumulativeMccsService = cumulativeMccsService;
		this.cumulativeMccValidationsEnableService = cumulativeMccValidationsEnableService;
		this.cbsResponseCodeService = cbsResponseCodeService;
	}

	public void processAxisResponse(String responseCode, IMPSReqTrace impsReqTrace, String type, ISOMsg response) {
        try {
            TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
            ServiceProvider sp = (ServiceProvider) impsReqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
            CBSResponseCode cbsResponse = cbsResponseCodeService.findByCbsrc(responseCode);
            impsReqTrace.contextMap.put("CBSRESPONSECODE", cbsResponse);
            String rc = "";
            if (response != null) {
                if (response.hasField(39)) {
                	if(cbsResponse!=null) {
                		rc=cbsResponse.getImpsrc();
                	}else {
                		rc=ResultCode.TIMEOUT;
                		impsReqTrace.addNewEntry("CBS_RESPONSE_CODE_NOT_FOUND");
                		log.warn("{} No mapping found in tbl_cbs_response_code for CBS response code: {}. Setting RC as 91", tranLog.getTxnid(), responseCode);
                	}
                    if ("p2aoutward".equals(type) || "p2aonus".equals(type)) {
                        if ("51".equals(rc)) rc = "R51";
                        if ("91".equals(rc)) rc = "R91";
                         if(type.equals("p2aonus")){
                             if("91".equals(rc)||"R91".equals(rc)) rc="A91";
                         }
                        if (sp != null && "1".equals(sp.getCbsResponseOverride())) {
                            if ("M3".equals(rc)) {
                                if ("GOOGLE".equals(sp.getMspId()) && "cbs-google-pool-mux".equals(tranLog.getCbsMuxName())) {
                                    rc = "R51";
                                } else if (response.hasField(127) && (!"GOOGLE".equals(sp.getMspId()) || ("GOOGLE".equals(sp.getMspId()) && "cbs-pool-mux".equals(tranLog.getCbsMuxName())))) {
                                    String errReason = response.getString(127).toUpperCase().trim();
                                    String rc127 = propertyService.getValue("CBS127", errReason);      
                                    if (rc127!=null &&  !("P2AO".equals(tranLog.getTraninfo()) || type.equals("p2aoutward") )) {
                                       if (rc127!= null && !rc127.isEmpty()) {
                                       rc = rc127;
                                   	   }
                                    }else {
                                   	 log.warn("{}::{} 127 reason :{} not found in propertyConfiguration",impsReqTrace.txnId,impsReqTrace.apiName,errReason);
                                    }
                                }
                            }
                        }
                    }
                    tranLog.setAuxrc(rc);
                    if ("A91".equals(rc)) {
                        rc = "91";
                    }
                    if (response.hasField(127) && ("00".equalsIgnoreCase(rc) || "000".equalsIgnoreCase(rc))) {
                    	String chargeAmount = "0";
                        if ("FEEAPPLIED".equalsIgnoreCase(response.getString(127)) && response.hasField(46)) {
                             impsReqTrace.contextMap.put(ReqTraceFields.SERVICECHARGE, response.getString(46));
                             impsReqTrace.contextMap.put(ReqTraceFields.CHARGESAPPLIEDORNOT, "FEEAPPLIED");
                            String[] split = response.getString(46).split("D|INR");
                            if (split.length >= 3) {
                            	chargeAmount = split[3].trim();
                            	 tranLog.setServicechargeamount(String.valueOf(Integer.parseInt(chargeAmount)));
                            }	
                        } else if("NOFEE".equalsIgnoreCase(response.getString(127))) {
                            impsReqTrace.contextMap.put(ReqTraceFields.CHARGESAPPLIEDORNOT, "NOFEE");
                            tranLog.setServicechargeamount("0");
                        }
                        log.info("{}::{}->{} applied for this Transaction; CBS46 field : {}; in tranlog updating charges as: {}",impsReqTrace.apiName, impsReqTrace.txnId, response.getString(127), response.getString(46), chargeAmount);
                    }
                    // OC-120 Start
                    String oc120enable = propertyService.findBySourceAndPropertyName("CumulativeLimits", "enable").getPropertyValue();
                    boolean enable = StringUtils.hasText(oc120enable) && Boolean.parseBoolean(oc120enable);
                    if (enable) {
                        if (("00".equalsIgnoreCase(rc) || "000".equalsIgnoreCase(rc)) && ("P2AO".equals(tranLog.getTraninfo()) || "P2PO".equals(tranLog.getTraninfo()))) {
                            log.info("Started Cumulative Inserts based on  Acc Number for TranInfo:{} and rc:{}", tranLog.getTraninfo(), rc);
                             Boolean cumulativelimitsenbale = cumulativeMccValidationsEnableService.cumulativeMccValidations(tranLog);
                             if (cumulativelimitsenbale) {
                                 log.info("Cumulative limits enabled and Started Cumulative Inserts based on  Acc Number for TranInfo:{} and rc:{}", tranLog.getTraninfo(), rc);
                            cumulativeAmountLimits(tranLog, rc, impsReqTrace);
                             }
                        }
                    } else {
                        log.info("{}::{} cumulativeLimits disabled :{} ",impsReqTrace.txnId, impsReqTrace.apiName, enable);
                    } // OC-120 End
                }
                else {
                	log.warn("{}::{} null response code is received from the CBS:{}", impsReqTrace.txnId, impsReqTrace.apiName, response.getString(39));
                }
                if (response.hasField(126)) {
                    log.info("{} CIF keeping in Context for RRN {}", response.getString(126), tranLog.getRrn());
                    impsReqTrace.contextMap.put(ReqTraceFields.CIFNUM, response.getString(126));
                }
            } else {
                if ("p2aoutward".equals(type))
                    rc = "R91";
                else
                    rc = "91";
            }
            if ("P2PO".equals(tranLog.getTraninfo())) {
                log.info("{}::{} P2PO Transaction updating in tranlog ",impsReqTrace.txnId, impsReqTrace.apiName);
                tranLogService.save(tranLog);
            }
            impsReqTrace.contextMap.put(ReqTraceFields.RC, rc);
        } catch (Exception e) {
            log.error("{}::{} Exception in process AxisResponse::{}",impsReqTrace.apiName,impsReqTrace.apiName, e);
        }
    }

    public void cumulativeAmountLimits(TranLog tranLog, String rc, IMPSReqTrace impsReqTrace) {
        try {
            CumulativeLimits cumulativeLimits = cumulativeLimitsService.findByAccountnumber(tranLog.getRemittoraccountnumber());
            List<TransactionDetailsVo> transactionDetailsList = new ArrayList<>();
            if (cumulativeLimits != null) {
                Type type = new TypeToken<List<TransactionDetailsVo>>() {}.getType();
                if (cumulativeLimits.getTxndata() != null && !cumulativeLimits.getTxndata().isEmpty()) {
                    transactionDetailsList =GsonUtil.getGson().fromJson(cumulativeLimits.getTxndata(), type);
                    log.info("{}: Available TxnData:{} for Account Number:{}",tranLog.getTxnid(),GsonUtil.getGson().toJson(transactionDetailsList), tranLog.getRemittoraccountnumber());
                }
                
                transactionDetailsList.removeIf(txn -> {
                    long currentTime = System.currentTimeMillis();
                    SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy h:mm:ss a");
                    Date txnDate = null;
					try {
						txnDate = sdf.parse(txn.txnDate);
					} catch (ParseException e) {
						log.error("{} Exception while converting date error :{}",tranLog.getTxnid(),e);
					}
                    long txnTime = txnDate.getTime();
                    long timeDifference = currentTime - txnTime;
                    return TimeUnit.MILLISECONDS.toHours(timeDifference) > 24;
                });
                TransactionDetailsVo targetTransaction = transactionDetailsList.stream()
                        .filter(txn -> tranLog.getRrn().equals(txn.rrn))
                        .findFirst()
                        .orElse(null);
                if (targetTransaction != null) {
                    targetTransaction.amount = BigDecimal.valueOf(tranLog.getAmount());
                    targetTransaction.cbsRc = rc;
                } else {
                    log.info("{}::{} Record Not Available,So updating record with new Json",impsReqTrace.apiName,impsReqTrace.txnId);
                    TransactionDetailsVo txndata = new TransactionDetailsVo();
                    txndata.mccCode = tranLog.getMcc();
                    txndata.rrn = tranLog.getRrn(); 
                    SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy h:mm:ss a");
                    txndata.txnDate =sdf.format(new Date());
                    txndata.amount = BigDecimal.valueOf(tranLog.getAmount());
                    txndata.cbsRc = rc;
                    transactionDetailsList.add(txndata);
                }
                String updatedTxndataJson = Log.toJson(transactionDetailsList);
                cumulativeLimits.setTxndata(updatedTxndataJson);
                cumulativeLimitsService.save(cumulativeLimits);
            } else {
                log.info("{} Record Not Available in tbl_cumulative_limits with Account Number:{} So inserting a new Record in tbl_cumulative_limits", tranLog.getTxnid(),tranLog.getRemittoraccountnumber());
                CumulativeLimits cumulativelimit = new CumulativeLimits();
                cumulativelimit.setAccountnumber(tranLog.getRemittoraccountnumber());
                cumulativelimit.setMobilenumber(tranLog.getRemittorMobileNumber());
                TransactionDetailsVo txndata = new TransactionDetailsVo();
                txndata.mccCode = tranLog.getMcc();
                txndata.rrn = tranLog.getRrn();
                SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy h:mm:ss a");
                txndata.txnDate =sdf.format(new Date());
                txndata.amount = BigDecimal.valueOf(tranLog.getAmount());
                txndata.cbsRc = rc;
                transactionDetailsList.add(txndata);
                String insertTxndataJson = GsonUtil.getGson().toJson(transactionDetailsList);
                cumulativelimit.setTxndata(insertTxndataJson);
                cumulativeLimitsService.save(cumulativelimit);
                log.info("{}: after saving in tbl_cumulative_limits Data :{} ",tranLog.getTxnid() ,Log.toJson(cumulativeLimits));
            }
        }
        catch (Exception e) {
            log.error("{}::{} Exception occurred while processing cumulative amount limits::{}",impsReqTrace.apiName,impsReqTrace.txnId,e);
            throw new RuntimeException(e);
        }
    }

    public String translateResponseCode(String code) {
        if ("000".equals(code)) return "00";
        if ("114".equals(code)) return "52";
        if ("115".equals(code)) return "12";
        if ("116".equals(code)) return "51";
        if ("119".equals(code)) return "M3";
        if ("121".equals(code)) return "M2";
        if ("180".equals(code)) return "M2";
        if ("184".equals(code)) return "M5";
        if ("185".equals(code)) return "13";
        if ("800".equals(code)) return "21";
        if ("902".equals(code)) return "12";
        if ("904".equals(code)) return "30";
        if ("906".equals(code)) return "91";
        if ("907".equals(code)) return "91";
        if ("909".equals(code)) return "91";
        if ("911".equals(code)) return "91";
        if ("913".equals(code)) return "00";
        // For Testing
        // if ("222".equals(code)) return "M4";
        // if ("221".equals(code)) return "ML";
        // if ("249".equals(code)) return "MK";
        // if ("999".equals(code)) return "MF";
        // if ("223".equals(code)) return "MA";
        // Need to change as CBS
        if ("333".equals(code)) return "M1";
        if ("331".equals(code)) return "91";
        if ("332".equals(code)) return "54";
        if ("334".equals(code)) return "41";
        if ("335".equals(code)) return "14";
        return "91";
    }

}