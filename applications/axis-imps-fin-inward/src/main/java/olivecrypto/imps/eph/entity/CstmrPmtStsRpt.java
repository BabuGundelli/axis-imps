package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class CstmrPmtStsRpt {
	@XmlElement
	private GrpHdr GrpHdr;
	@XmlElement
	private OrgnlPmtInfAndSts OrgnlPmtInfAndSts;

	public GrpHdr getGrpHdr() {
		return GrpHdr;
	}

	public void setGrpHdr(GrpHdr GrpHdr) {
		this.GrpHdr = GrpHdr;
	}

	public OrgnlPmtInfAndSts getOrgnlPmtInfAndSts() {
		return OrgnlPmtInfAndSts;
	}

	public void setOrgnlPmtInfAndSts(OrgnlPmtInfAndSts OrgnlPmtInfAndSts) {
		this.OrgnlPmtInfAndSts = OrgnlPmtInfAndSts;
	}

	@Override
	public String toString() {
		return "ClassPojo [GrpHdr = " + GrpHdr + ", OrgnlPmtInfAndSts = " + OrgnlPmtInfAndSts + "]";
	}
}