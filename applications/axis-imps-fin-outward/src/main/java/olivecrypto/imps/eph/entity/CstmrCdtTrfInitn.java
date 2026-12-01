package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="CstmrCdtTrfInitn")
@XmlType(name="",propOrder={"GrpHdr","PmtInf"})
public class CstmrCdtTrfInitn {
	@XmlElement
	private GrpHdr GrpHdr;

	@XmlElement
	private PmtInf PmtInf;
	
	public PmtInf getPmtInf() {
		return PmtInf;
	}

	public void setPmtInf(PmtInf PmtInf) {
		this.PmtInf = PmtInf;
	}

	public GrpHdr getGrpHdr() {
		return GrpHdr;
	}

	public void setGrpHdr(GrpHdr GrpHdr) {
		this.GrpHdr = GrpHdr;
	}

	@Override
	public String toString() {
		return "ClassPojo [PmtInf = " + PmtInf + ", GrpHdr = " + GrpHdr + "]";
	}
}