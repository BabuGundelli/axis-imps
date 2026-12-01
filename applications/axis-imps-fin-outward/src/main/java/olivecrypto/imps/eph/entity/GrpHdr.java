package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="GrpHdr")
@XmlType(name="",propOrder={"MsgId","CreDtTm","NbOfTxs","CtrlSum","InitgPty"})
public class GrpHdr {
	@XmlElement
    private String MsgId;
	@XmlElement
    private String CreDtTm;
	@XmlElement
    private String NbOfTxs;
	@XmlElement
    private String CtrlSum;
	@XmlElement
    private InitgPty InitgPty;
	

    public String getMsgId ()
    {
        return MsgId;
    }

    public void setMsgId (String MsgId)
    {
        this.MsgId = MsgId;
    }

    public String getCreDtTm ()
    {
        return CreDtTm;
    }

    public void setCreDtTm (String CreDtTm)
    {
        this.CreDtTm = CreDtTm;
    }

    public String getCtrlSum ()
    {
        return CtrlSum;
    }

    public void setCtrlSum (String CtrlSum)
    {
        this.CtrlSum = CtrlSum;
    }

    public InitgPty getInitgPty ()
    {
        return InitgPty;
    }

    public void setInitgPty (InitgPty InitgPty)
    {
        this.InitgPty = InitgPty;
    }

    public String getNbOfTxs ()
    {
        return NbOfTxs;
    }

    public void setNbOfTxs (String NbOfTxs)
    {
        this.NbOfTxs = NbOfTxs;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [MsgId = "+MsgId+", CreDtTm = "+CreDtTm+", CtrlSum = "+CtrlSum+", InitgPty = "+InitgPty+", NbOfTxs = "+NbOfTxs+"]";
    }
}
			