package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class TxInfAndSts {
	@XmlElement
	private String OrgnlInstrId;
	@XmlElement
	private OrgnlTxRef OrgnlTxRef;
	@XmlElement
	private String OrgnlEndToEndId;
	@XmlElement
	private String TxSts;

	public String getOrgnlInstrId() {
		return OrgnlInstrId;
	}

	public void setOrgnlInstrId(String OrgnlInstrId) {
		this.OrgnlInstrId = OrgnlInstrId;
	}

	public OrgnlTxRef getOrgnlTxRef() {
		return OrgnlTxRef;
	}

	public void setOrgnlTxRef(OrgnlTxRef OrgnlTxRef) {
		this.OrgnlTxRef = OrgnlTxRef;
	}

	public String getOrgnlEndToEndId() {
		return OrgnlEndToEndId;
	}

	public void setOrgnlEndToEndId(String OrgnlEndToEndId) {
		this.OrgnlEndToEndId = OrgnlEndToEndId;
	}

	public String getTxSts() {
		return TxSts;
	}

	public void setTxSts(String TxSts) {
		this.TxSts = TxSts;
	}

	@Override
	public String toString() {
		return "ClassPojo [OrgnlInstrId = " + OrgnlInstrId + ", OrgnlTxRef = " + OrgnlTxRef + ", OrgnlEndToEndId = "
				+ OrgnlEndToEndId + ", TxSts = " + TxSts + "]";
	}
}