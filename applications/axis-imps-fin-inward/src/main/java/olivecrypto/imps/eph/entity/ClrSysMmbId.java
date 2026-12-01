package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class ClrSysMmbId
{
	@XmlElement
    private String MmbId;

    public String getMmbId ()
    {
        return MmbId;
    }

    public void setMmbId (String MmbId)
    {
        this.MmbId = MmbId;
    }

    @Override
    public String toString()
    {
        return "ClassPojo [MmbId = "+MmbId+"]";
    }
}