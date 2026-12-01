package olivecrypto.imps.util;

import java.util.zip.Adler32;
import java.util.zip.Checksum;

import olivecrypto.imps.common.Result;
import olivecrypto.imps.vo.ChannelResp;


public class CommonResp {

	/** 
	 * for new enc json api's
	 */
	protected ChannelResp sendResponse(String code,String reason,String requestId,String rrn,String txnDate,String beneName,String checkSumKey, 
			String beneActype, String remitterActype, String remitterName, String txnId) {
		ChannelResp resp = new ChannelResp();
		resp.responsecode = code;
		resp.beneficiaryname = beneName;
//		resp.benficiaryacctype = beneActype;
		resp.checksum = checkSum(code + reason + requestId+rrn + txnDate + beneName+ checkSumKey);//
		//data
		resp.description = reason;
//		resp.remitteracctype = remitterActype;
//		resp.remittername = remitterName;
		resp.requestid = requestId;
		resp.rrn = rrn;
		resp.txndate = txnDate;
		resp.txnid = txnId;
		return resp;
	}
	public static ChannelResp getDefaultResponse(String responsecode, String description, String requestid) {
		ChannelResp resp = new ChannelResp();
		resp.responsecode = responsecode;
		resp.description= description;
		resp.requestid = requestid;
		return resp;
	}
	
	public static String getDefaultTimeOut(String requestid) {
		return "91" + "|" + "TIMEOUT" + "|" + requestid;
	}
	
	public static String getTechnicalError() {
		String data = "96" + "|" + "SystemError" + "|";
		return data;

	}
	
	public static Result<Object> getSuccess(String result){
		Result<Object> re = new Result<Object>();
		re.setDescription(result);
		re.setCode("00");
		return re;
	}
	
	protected String sendResponse(String code,String reason,String requestId,String rrn,String txnDate,String beneName,String checkSumKey){
		 
		String ldata=chkval(code)+chkval(reason)+chkval(requestId)+chkval(rrn)+chkval(txnDate)+chkval(beneName)+chkval(checkSumKey);
		long l1=checkSum(ldata);
		//add chkval before values to avoid null pointer exception
		String data=chkval(code)+"|"+chkval(reason)+"|"+chkval(requestId)+"|"+chkval(rrn)+"|"+chkval(txnDate)+"|"+chkval(beneName)+"|"+l1;
	    return data;
	}
	
	 private String chkval(String beneName) {
		if(org.springframework.util.StringUtils.hasLength(beneName)) {
			return beneName;
		}
		return "";
	}

	 protected static  long checkSum(String data){
		  byte bytes[] = data.getBytes();
	      Checksum checksum = new Adler32();
	      checksum.update(bytes,0,bytes.length);
	      return checksum.getValue();	
	  }
	
	public String sendError(String code,String reason){
		 
		String data=code+"|"+reason+"|||||";
	    return data;
	}
	public String sendErrorMSP(String code,String reason,String requestId){
		 
		String data=code+"|"+reason+"|"+requestId+"||||";
	    return data;
	}

}