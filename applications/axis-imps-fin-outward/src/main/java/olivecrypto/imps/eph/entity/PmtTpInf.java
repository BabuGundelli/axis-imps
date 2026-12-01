package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="PmtTpInf")
@XmlType(name="",propOrder={"InstrPrty","LclInstrm","CtgyPurp","ClrChanl"})
public class PmtTpInf {
	@XmlElement
	private String ClrChanl;
	@XmlElement
    private String InstrPrty;
	@XmlElement
    private LclInstrm LclInstrm;
	@XmlElement
    private CtgyPurp CtgyPurp;


	public String getClrChanl() {
		return ClrChanl;
	}

	public CtgyPurp getCtgyPurp() {
		return CtgyPurp;
	}

	public String getInstrPrty() {
		return InstrPrty;
	}

	public LclInstrm getLclInstrm() {
		return LclInstrm;
	}

	public void setClrChanl(String ClrChanl) {
		this.ClrChanl = ClrChanl;
	}

	public void setCtgyPurp(CtgyPurp ctgyPurp) {
		CtgyPurp = ctgyPurp;
	}

	public void setInstrPrty(String instrPrty) {
		InstrPrty = instrPrty;
	}

	public void setLclInstrm(LclInstrm lclInstrm) {
		LclInstrm = lclInstrm;
	}

	
}