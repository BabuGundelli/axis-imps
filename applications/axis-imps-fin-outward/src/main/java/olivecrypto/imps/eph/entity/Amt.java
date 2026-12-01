package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="Amt")
public class Amt
{
	@XmlElement(name="InstdAmt")
    private InstdAmt InstdAmt;

    public InstdAmt getInstdAmt ()
    {
        return InstdAmt;
    }

    public void setInstdAmt (InstdAmt InstdAmt)
    {
        this.InstdAmt = InstdAmt;
    }

   
}