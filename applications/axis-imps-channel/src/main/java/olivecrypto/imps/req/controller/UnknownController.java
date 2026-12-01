package olivecrypto.imps.req.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import olivecrypto.imps.util.CommonResp;

/*
 * @Author SIVA M.
 */
@RestController
@RequestMapping("/mSwitch")
public class UnknownController  extends CommonResp {

	
	 /*
	  *  Request Type other than R,N,C and E will decline with BR Response code for all Type of Transactions P2A,P2P and P2AFir.
	  */
	 @RequestMapping(value = "/impsp2afir")
		public @ResponseBody String unknownFirRequest(@RequestParam String REQUEST_TYPE) {
			return sendError("BR", "Invalid Request Type " + REQUEST_TYPE);
		}
	 
	 @RequestMapping(value = "/impsp2a")
		public @ResponseBody String unknownP2ARequest(@RequestParam String REQUEST_TYPE) {
			return sendError("BR", "Invalid Request Type " + REQUEST_TYPE);
		}
	 @RequestMapping(value="/impsp2p")
		public  @ResponseBody String unknownP2PRequest(@RequestParam String REQUEST_TYPE){
			return sendError("BR","Invalid Request Type "+REQUEST_TYPE);
		}
}
