//package olivecrypto.imps.eph.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
//import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
//
//import http.com_tcs_bancs.mo_inp_vrtl_acnt_dtl.MOINPVRTLACNTDTL;
//import jakarta.xml.soap.SOAPException;
//import olivecrypto.imps.eph.bancs.tcs.com.ptsbt0022crdtacntdervtnwsserviceinterface.PTSBT0022CrdtAcntDervtnResponse;
//
//public class EPHClient extends WebServiceGatewaySupport {
//
//	@Autowired
//	SaajSoapMessageFactory saajSoapMessageFactory;
//
//	public PTSBT0022CrdtAcntDervtnResponse getPassword(MOINPVRTLACNTDTL moINPVRTLACNTDTL, String url, String action)
//			throws SOAPException {
//
//		getWebServiceTemplate().setMessageFactory(saajSoapMessageFactory);
//		EPFHeader callBack = new EPFHeader(action);
//
//		PTSBT0022CrdtAcntDervtnResponse response = (PTSBT0022CrdtAcntDervtnResponse) getWebServiceTemplate()
//				.marshalSendAndReceive(url, moINPVRTLACNTDTL, callBack);
//		return response;
//	}
//
//}