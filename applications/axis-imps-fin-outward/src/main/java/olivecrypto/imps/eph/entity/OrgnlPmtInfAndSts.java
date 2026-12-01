package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class OrgnlPmtInfAndSts {
	@XmlElement
	private String OrgnlPmtInfId;
	@XmlElement
	private TxInfAndSts TxInfAndSts;

	public String getOrgnlPmtInfId() {
		return OrgnlPmtInfId;
	}

	public void setOrgnlPmtInfId(String OrgnlPmtInfId) {
		this.OrgnlPmtInfId = OrgnlPmtInfId;
	}

	public TxInfAndSts getTxInfAndSts() {
		return TxInfAndSts;
	}

	public void setTxInfAndSts(TxInfAndSts TxInfAndSts) {
		this.TxInfAndSts = TxInfAndSts;
	}

	@Override
	public String toString() {
		return "ClassPojo [OrgnlPmtInfId = " + OrgnlPmtInfId + ", TxInfAndSts = " + TxInfAndSts + "]";
	}
}