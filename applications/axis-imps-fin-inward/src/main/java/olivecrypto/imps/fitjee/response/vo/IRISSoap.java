package olivecrypto.imps.fitjee.response.vo;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.ws.RequestWrapper;
import jakarta.xml.ws.ResponseWrapper;

@WebService(name = "IRISSoap", targetNamespace = "Response")
@XmlSeeAlso({ObjectFactory.class})
public interface IRISSoap {
  @WebMethod(operationName = "OTHSERVREG", action = "Response/OTHSERVREG")
  @WebResult(name = "OTHSERVREGResult", targetNamespace = "Response")
  @RequestWrapper(localName = "OTHSERVREG", targetNamespace = "Response", className = "response.OTHSERVREG")
  @ResponseWrapper(localName = "OTHSERVREGResponse", targetNamespace = "Response", className = "response.OTHSERVREGResponse")
  OTHSERVREGResponse.OTHSERVREGResult othservreg(@WebParam(name = "VACTION", targetNamespace = "Response") String paramString1, @WebParam(name = "VCIF", targetNamespace = "Response") String paramString2, @WebParam(name = "VOTHSERVTYPE", targetNamespace = "Response") String paramString3, @WebParam(name = "VOTHSERVVAL", targetNamespace = "Response") String paramString4, @WebParam(name = "VOTHSERVDTL", targetNamespace = "Response") String paramString5, @WebParam(name = "VPRODTYPE", targetNamespace = "Response") String paramString6, @WebParam(name = "VPRODVAL", targetNamespace = "Response") String paramString7, @WebParam(name = "VPRODDTL", targetNamespace = "Response") String paramString8, @WebParam(name = "VENABLEFLG", targetNamespace = "Response") String paramString9, @WebParam(name = "VOTHSERVIDENTIFIER1", targetNamespace = "Response") String paramString10, @WebParam(name = "VOTHSERVIDENTIFIER2", targetNamespace = "Response") String paramString11, @WebParam(name = "VOTHSERVIDENTIFIER3", targetNamespace = "Response") String paramString12, @WebParam(name = "VOTHSERVIDENTIFIER4", targetNamespace = "Response") String paramString13, @WebParam(name = "VOTHSERVIDENTIFIER5", targetNamespace = "Response") String paramString14, @WebParam(name = "VRCREID", targetNamespace = "Response") String paramString15, @WebParam(name = "VRMODID", targetNamespace = "Response") String paramString16, @WebParam(name = "VREMARKS", targetNamespace = "Response") String paramString17);
  
  @WebMethod(operationName = "VWOTHSERVREG", action = "Response/VWOTHSERVREG")
  @WebResult(name = "VWOTHSERVREGResult", targetNamespace = "Response")
  @RequestWrapper(localName = "VWOTHSERVREG", targetNamespace = "Response", className = "response.VWOTHSERVREG")
  @ResponseWrapper(localName = "VWOTHSERVREGResponse", targetNamespace = "Response", className = "response.VWOTHSERVREGResponse")
  VWOTHSERVREGResponse.VWOTHSERVREGResult vwothservreg(@WebParam(name = "VCHANCODE", targetNamespace = "Response") String paramString1, @WebParam(name = "VSRCHPARAMTYPE", targetNamespace = "Response") String paramString2, @WebParam(name = "VSRCHPARAMVAL", targetNamespace = "Response") String paramString3);
  
  @WebMethod(operationName = "SERVSRCHAX", action = "Response/SERVSRCHAX")
  @WebResult(name = "SERVSRCHAXResult", targetNamespace = "Response")
  @RequestWrapper(localName = "SERVSRCHAX", targetNamespace = "Response", className = "response.SERVSRCHAX")
  @ResponseWrapper(localName = "SERVSRCHAXResponse", targetNamespace = "Response", className = "response.SERVSRCHAXResponse")
  SERVSRCHAXResponse.SERVSRCHAXResult servsrchax(@WebParam(name = "VSEARCHBY", targetNamespace = "Response") String paramString1, @WebParam(name = "VSEARCHVAL", targetNamespace = "Response") String paramString2, @WebParam(name = "VPRODCODE", targetNamespace = "Response") String paramString3, @WebParam(name = "VSERVTYPE", targetNamespace = "Response") String paramString4);
  
  @WebMethod(operationName = "CheckMobilenoReg", action = "Response/CheckMobilenoReg")
  @WebResult(name = "CheckMobilenoRegResult", targetNamespace = "Response")
  @RequestWrapper(localName = "CheckMobilenoReg", targetNamespace = "Response", className = "response.CheckMobilenoReg")
  @ResponseWrapper(localName = "CheckMobilenoRegResponse", targetNamespace = "Response", className = "response.CheckMobilenoRegResponse")
  CheckMobilenoRegResponse.CheckMobilenoRegResult checkMobilenoReg(@WebParam(name = "VMOBNO", targetNamespace = "Response") String paramString1, @WebParam(name = "VCARDNO", targetNamespace = "Response") String paramString2);
  
  @WebMethod(operationName = "AXMOBONBOARD", action = "Response/AXMOBONBOARD")
  @WebResult(name = "AXMOBONBOARDResult", targetNamespace = "Response")
  @RequestWrapper(localName = "AXMOBONBOARD", targetNamespace = "Response", className = "response.AXMOBONBOARD")
  @ResponseWrapper(localName = "AXMOBONBOARDResponse", targetNamespace = "Response", className = "response.AXMOBONBOARDResponse")
  AXMOBONBOARDResponse.AXMOBONBOARDResult axmobonboard(@WebParam(name = "VCHANCODE", targetNamespace = "Response") String paramString1, @WebParam(name = "VSEARCHBY", targetNamespace = "Response") String paramString2, @WebParam(name = "VSEARCHVAL", targetNamespace = "Response") String paramString3, @WebParam(name = "VPRODCODE", targetNamespace = "Response") String paramString4, @WebParam(name = "VSERVTYPE", targetNamespace = "Response") String paramString5);
  
  @WebMethod(operationName = "IBANKMOBEMAIL", action = "Response/IBANKMOBEMAIL")
  @WebResult(name = "IBANKMOBEMAILResult", targetNamespace = "Response")
  @RequestWrapper(localName = "IBANKMOBEMAIL", targetNamespace = "Response", className = "response.IBANKMOBEMAIL")
  @ResponseWrapper(localName = "IBANKMOBEMAILResponse", targetNamespace = "Response", className = "response.IBANKMOBEMAILResponse")
  IBANKMOBEMAILResponse.IBANKMOBEMAILResult ibankmobemail(@WebParam(name = "CUST_ID", targetNamespace = "Response") String paramString);
  
  @WebMethod(operationName = "SENDMESSAGE", action = "Response/SENDMESSAGE")
  @WebResult(name = "SENDMESSAGEResult", targetNamespace = "Response")
  @RequestWrapper(localName = "SENDMESSAGE", targetNamespace = "Response", className = "response.SENDMESSAGE")
  @ResponseWrapper(localName = "SENDMESSAGEResponse", targetNamespace = "Response", className = "response.SENDMESSAGEResponse")
  SENDMESSAGEResponse.SENDMESSAGEResult sendmessage(@WebParam(name = "CUST_ID", targetNamespace = "Response") String paramString1, @WebParam(name = "CHANNEL_ID", targetNamespace = "Response") String paramString2, @WebParam(name = "FLAG", targetNamespace = "Response") String paramString3, @WebParam(name = "M_TEXT", targetNamespace = "Response") String paramString4, @WebParam(name = "E_TEXT", targetNamespace = "Response") String paramString5);
  
  @WebMethod(operationName = "ACNTDTLSEARCHMOBILE", action = "Response/ACNTDTLSEARCHMOBILE")
  @WebResult(name = "ACNTDTLSEARCHMOBILEResult", targetNamespace = "Response")
  @RequestWrapper(localName = "ACNTDTLSEARCHMOBILE", targetNamespace = "Response", className = "response.ACNTDTLSEARCHMOBILE")
  @ResponseWrapper(localName = "ACNTDTLSEARCHMOBILEResponse", targetNamespace = "Response", className = "response.ACNTDTLSEARCHMOBILEResponse")
  ACNTDTLSEARCHMOBILEResponse.ACNTDTLSEARCHMOBILEResult acntdtlsearchmobile(@WebParam(name = "VCHANCODE", targetNamespace = "Response") String paramString1, @WebParam(name = "VMOBILENO", targetNamespace = "Response") String paramString2);
  
  @WebMethod(operationName = "ACNTDTLSEARCHMMID", action = "Response/ACNTDTLSEARCHMMID")
  @WebResult(name = "ACNTDTLSEARCHMMIDResult", targetNamespace = "Response")
  @RequestWrapper(localName = "ACNTDTLSEARCHMMID", targetNamespace = "Response", className = "response.ACNTDTLSEARCHMMID")
  @ResponseWrapper(localName = "ACNTDTLSEARCHMMIDResponse", targetNamespace = "Response", className = "response.ACNTDTLSEARCHMMIDResponse")
  ACNTDTLSEARCHMMIDResponse.ACNTDTLSEARCHMMIDResult acntdtlsearchmmid(@WebParam(name = "VCHANCODE", targetNamespace = "Response") String paramString1, @WebParam(name = "VMOBILENO", targetNamespace = "Response") String paramString2, @WebParam(name = "VMMID", targetNamespace = "Response") String paramString3);
}
