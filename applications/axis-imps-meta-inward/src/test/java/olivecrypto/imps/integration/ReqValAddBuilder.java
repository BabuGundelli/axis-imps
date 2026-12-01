package olivecrypto.imps.integration;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import org.springframework.util.StringUtils;

import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.DeviceTagNameType;
import olivecrypto.imps.msg.DeviceType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.IdentityConstant;
import olivecrypto.imps.msg.IdentityType;
import olivecrypto.imps.msg.InfoType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.PayeeType;
import olivecrypto.imps.msg.PayerConstant;
import olivecrypto.imps.msg.PayerType;
import olivecrypto.imps.msg.RatingType;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.msg.WhiteListedConstant;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSConstants;

public class ReqValAddBuilder {
	private ReqValAdd reqValAdd = new ReqValAdd();

	public ReqValAddBuilder create() {
		return new ReqValAddBuilder();
	}

	public ReqValAddBuilder withHead(Head h) {
		HeadType head = new HeadType();
		head.setVer(IMPSConstants.version);
		head.setTs(DateUtil.getDate().toString());
		head.setOrgId(h.orgId);
		head.setMsgId(h.getMsgId());
		head.setProdType(IMPSConstants.ProdType);
		this.reqValAdd.setHead(head);
		return this;
	}

	public ReqValAddBuilder withTxn(Txn txn) {
//		String bankcode, String note, String rrn, String stan
		PayTrans payTrans = new PayTrans();
		payTrans.setId(txn.id);
		payTrans.setNote(txn.note);
		payTrans.setCustRef(txn.custRef);
		payTrans.setRefId(txn.refId);
		payTrans.setRefUrl("https://www.npci.org.in/");
		payTrans.setTs(DateUtil.getDate(new Date()));
		payTrans.setType(PayConstant.VAL_ADD);
		payTrans.setInitiationMode(IMPSConstants.INITIATIONMODE);
		this.reqValAdd.setTxn(payTrans);
		return this;
	}

	public ReqValAddBuilder withPayer(Payer payer, String remitterIfsc) {
		PayerType payerType = new PayerType();
		payerType.setAddr(payer.getAddr());
		payerType.setName(payer.getName());
		payerType.setSeqNum(payer.seqNum);
		payerType.setType(PayerConstant.valueOf(payer.getType()));
		payerType.setCode(payer.getCode());
		InfoType info = new InfoType();
		IdentityType idType = new IdentityType();
		idType.setId(payer.getIdentityId());
		idType.setType(IdentityConstant.BANK);
		idType.setVerifiedName(payer.getIdentityVerifiedName());
		info.setIdentity(idType);
		RatingType ratingType = new RatingType();
		ratingType.setVerifiedAddress(WhiteListedConstant.TRUE);
		info.setRating(ratingType);
		payerType.setInfo(info);
		DeviceType deviceType = new DeviceType();
		DeviceType.Tag dtMobile = new DeviceType.Tag();
		dtMobile.setName(DeviceTagNameType.MOBILE);
		dtMobile.setValue(payer.device.mobile);
		deviceType.getTag().add(dtMobile);
		DeviceType.Tag dtLocation = new DeviceType.Tag();
		dtLocation.setName(DeviceTagNameType.LOCATION);
		dtLocation.setValue(payer.device.location);
		deviceType.getTag().add(dtLocation);
		DeviceType.Tag dtType = new DeviceType.Tag();
		dtType.setName(DeviceTagNameType.TYPE);
		dtType.setValue(payer.device.type);
		deviceType.getTag().add(dtType);
		DeviceType.Tag dtCardId = new DeviceType.Tag();
		dtCardId.setName(DeviceTagNameType.CARD_ACCP_TR_ID);
		dtCardId.setValue(payer.device.cardAccTrId);
		deviceType.getTag().add(dtCardId);
		DeviceType.Tag dtCardCode = new DeviceType.Tag();
		dtCardCode.setName(DeviceTagNameType.CARD_ACC_ID_CODE);
		dtCardCode.setValue(payer.device.cardAccIdCode);
		deviceType.getTag().add(dtCardCode);
		payerType.setDevice(deviceType);
		AccountType accountType = new AccountType();
		if(payer.acAddrType.equals(AddressType.ACCOUNT.name())) {
			accountType.setAddrType(AddressType.ACCOUNT);
			List<Detail> listdetail = new LinkedList<Detail>();
			Detail detail = new AccountType.Detail();
			detail.setName(AccountDetailType.ACTYPE);
			detail.setValue(payer.getActype());
			listdetail.add(detail);
			Detail detail1 = new Detail();
			detail1.setName(AccountDetailType.ACNUM);
			detail1.setValue(payer.getAcnum());
			listdetail.add(detail1);
			Detail detail2 = new Detail();
			detail2.setName(AccountDetailType.IFSC);
			detail2.setValue(payer.getAcifsc());
			listdetail.add(detail2);
			accountType.getDetail().addAll(listdetail);
		}
		else {
			accountType.setAddrType(AddressType.MOBILE);
			List<Detail> listdetail = new LinkedList<Detail>();
			Detail detail1 = new Detail();
			detail1.setName(AccountDetailType.MMID);
			detail1.setValue(payer.getMmid());
			listdetail.add(detail1);
			Detail detail2 = new Detail();
			detail2.setName(AccountDetailType.MOBNUM);
			detail2.setValue(payer.getMobnum());
			listdetail.add(detail2);
			accountType.getDetail().addAll(listdetail);
		}
		
		payerType.setAc(accountType);
		this.reqValAdd.setPayer(payerType);
		return this;
	}

	public ReqValAddBuilder withPayee(Payee payee) {
		PayeeType payeeType = new PayeeType();
		payeeType.setSeqNum("1");
		payeeType.setCode(payee.getCode());
		payeeType.setType(PayerConstant.PERSON);
		InfoType info = new InfoType();
		IdentityType idType = new IdentityType();
		idType.setId(payee.getIdentityId());
		idType.setType(IdentityConstant.ACCOUNT);
		idType.setVerifiedName(payee.getIdentityVerifiedName());
		info.setIdentity(idType);
		AccountType accountType = new AccountType();
		if (!StringUtils.hasText(payee.mmid)) {
			accountType.setAddrType(AddressType.ACCOUNT);
			List<Detail> listdetail = new LinkedList<Detail>();
			Detail detail = new AccountType.Detail();
			detail.setName(AccountDetailType.ACTYPE);
			detail.setValue(payee.getActype());
			listdetail.add(detail);
			Detail detail1 = new Detail();
			detail1.setName(AccountDetailType.ACNUM);
			detail1.setValue(payee.getAcnum());
			listdetail.add(detail1);
			Detail detail2 = new Detail();
			detail2.setName(AccountDetailType.IFSC);
			detail2.setValue(payee.getAcifsc());
			listdetail.add(detail2);
			accountType.getDetail().addAll(listdetail);
		} else {
			accountType.setAddrType(AddressType.MOBILE);
			List<Detail> listdetail = new LinkedList<Detail>();
			Detail detail1 = new Detail();
			detail1.setName(AccountDetailType.MMID);
			detail1.setValue(payee.getMmid());
			listdetail.add(detail1);
			Detail detail2 = new Detail();
			detail2.setName(AccountDetailType.MOBNUM);
			detail2.setValue(payee.getMobileNum());
			listdetail.add(detail2);
			accountType.getDetail().addAll(listdetail);
		}
		payeeType.setAc(accountType);
		this.reqValAdd.setPayee(payeeType);
		return this;
	}

	public ReqValAdd build() throws MessageBuilderException {
		if (this.reqValAdd.getTxn() != null && this.reqValAdd.getHead() != null && this.reqValAdd.getPayee() != null) {
			if (this.reqValAdd.getHead().getVer().equals("2.0")) {
				if (this.reqValAdd.getPayer().getDevice() == null) {
					throw new MessageBuilderException("Device details are needed in v2.0");
				}

				if (this.reqValAdd.getPayer().getInfo() == null) {
					throw new MessageBuilderException("Info details are needed in v2.0");
				}
			}

			return this.reqValAdd;
		} else {
			throw new MessageBuilderException("Unable to create ReqValAdd. Verify all the inputs required.");
		}
	}

}