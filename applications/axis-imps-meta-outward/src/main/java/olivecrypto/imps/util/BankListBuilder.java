package olivecrypto.imps.util;
import java.util.ArrayList;
import java.util.List;

import olivecrypto.imps.msg.ActiveType;
import olivecrypto.imps.msg.RespListAccPvd;

public class BankListBuilder {

    public static void main(String[] args) {
        RespListAccPvd respList = new RespListAccPvd();
        RespListAccPvd.AccPvdList accPvdList = new RespListAccPvd.AccPvdList();
        List<RespListAccPvd.AccPvdList.AccPvd> accPvdEntries = new ArrayList<>();

        // Bank 1
        RespListAccPvd.AccPvdList.AccPvd bank1 = new RespListAccPvd.AccPvdList.AccPvd();
        bank1.setName("510 ARMY BASE W S CREDIT CO OP PRIMARY BANK LTD");
        bank1.setIin("897200");
        bank1.setIfsc("ICIC00ABWCC");
        bank1.setActive(ActiveType.Y);
        bank1.setUrl("");
        bank1.setSpocName("");
        bank1.setSpocEmail("");
        bank1.setSpocPhone("");
        bank1.setProds("IMPS");
        bank1.setLastModifedTs("2025-07-23T16:16:51+05:30");
        accPvdEntries.add(bank1);

        // Bank 2
        RespListAccPvd.AccPvdList.AccPvd bank2 = new RespListAccPvd.AccPvdList.AccPvd();
        bank2.setName("ABASAHEB PATIL RENDAL SAHAKARI BANK LIMITED RENDAL");
        bank2.setIin("894200");
        bank2.setIfsc("IBKL0116RSB");
        bank2.setActive(ActiveType.Y);
        bank2.setUrl("");
        bank2.setSpocName("");
        bank2.setSpocEmail("");
        bank2.setSpocPhone("");
        bank2.setProds("IMPS");
        bank2.setLastModifedTs("2025-07-18T11:37:59+05:30");
        accPvdEntries.add(bank2);

        // Bank 3
        RespListAccPvd.AccPvdList.AccPvd bank3 = new RespListAccPvd.AccPvdList.AccPvd();
        bank3.setName("ABHINANDAN URBAN CO OP BANK AMRAVATI");
        bank3.setIin("815400");
        bank3.setIfsc("HDFC0CACH05|HDFC0CBAD03|HDFC0CCBB06|HDFC0CDRB07|HDFC0CMAN01|HDFC0CNAG08|HDFC0CNCMO4|HDFC0CPWD02");
        bank3.setActive(ActiveType.Y);
        bank3.setUrl("");
        bank3.setSpocName("");
        bank3.setSpocEmail("");
        bank3.setSpocPhone("");
        bank3.setProds("IMPS");
        bank3.setLastModifedTs("2025-07-17T10:02:18+05:30");

        RespListAccPvd.AccPvdList.AccPvd.VersionSupported vs3 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported();
        RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version v3 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version();
        v3.setNo("2.0");
        v3.setDescription("ITS A 2.0 BASE VERSION");
        v3.setMandatory(true);
        vs3.getVersion().add(v3);
        bank3.setVersionSupported(vs3);
        accPvdEntries.add(bank3);

        // Bank 4
        RespListAccPvd.AccPvdList.AccPvd bank4 = new RespListAccPvd.AccPvdList.AccPvd();
        bank4.setName("ABHYUDAYA CO-OP BANK LTD");
        bank4.setIin("965000");
        bank4.setIfsc("ABHY|ABHY0650001");
        bank4.setActive(ActiveType.Y);
        bank4.setUrl("");
        bank4.setSpocName("");
        bank4.setSpocEmail("");
        bank4.setSpocPhone("");
        bank4.setProds("IMPS");
        bank4.setLastModifedTs("2022-09-14T22:47:19+05:30");

        RespListAccPvd.AccPvdList.AccPvd.VersionSupported vs4 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported();
        RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version v4 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version();
        v4.setNo("2.0");
        v4.setDescription("ITS A 2.0 BASE VERSION");
        v4.setMandatory(true);
        vs4.getVersion().add(v4);
        bank4.setVersionSupported(vs4);
        accPvdEntries.add(bank4);

        // Bank 5
        RespListAccPvd.AccPvdList.AccPvd bank5 = new RespListAccPvd.AccPvdList.AccPvd();
        bank5.setName("ACE CO OP BANK LTD");
        bank5.setIin("795900");
        bank5.setIfsc("HDFC0CAUBL1|HDFC0CAUBL2|HDFC0CAUBL3|HDFC0CAUBL4");
        bank5.setActive(ActiveType.Y);
        bank5.setUrl("");
        bank5.setSpocName("");
        bank5.setSpocEmail("");
        bank5.setSpocPhone("");
        bank5.setProds("IMPS");
        bank5.setLastModifedTs("2025-07-23T16:16:56+05:30");

        RespListAccPvd.AccPvdList.AccPvd.VersionSupported vs5 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported();
        RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version v5 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version();
        v5.setNo("2.0");
        v5.setDescription("ITS A 2.0 BASE VERSION");
        v5.setMandatory(true);
        vs5.getVersion().add(v5);
        bank5.setVersionSupported(vs5);
        accPvdEntries.add(bank5);

        // Bank 6
        RespListAccPvd.AccPvdList.AccPvd bank6 = new RespListAccPvd.AccPvdList.AccPvd();
        bank6.setName("ZILA SAHKARI BANK LTD MORADABAD");
        bank6.setIin("891900");
        bank6.setIfsc("YESB0ZSB218|YESB0ZSB219|YESB0ZSB220|YESB0ZSB221");
        bank6.setActive(ActiveType.Y);
        bank6.setUrl("");
        bank6.setSpocName("");
        bank6.setSpocEmail("");
        bank6.setSpocPhone("");
        bank6.setProds("IMPS");
        bank6.setLastModifedTs("2022-11-04T13:30:58+05:30");

        RespListAccPvd.AccPvdList.AccPvd.VersionSupported vs6 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported();
        RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version v6 = new RespListAccPvd.AccPvdList.AccPvd.VersionSupported.Version();
        v6.setNo("2.0");
        v6.setDescription("ITS A 2.0 BASE VERSION");
        v6.setMandatory(true);
        vs6.getVersion().add(v6);
        bank6.setVersionSupported(vs6);
        accPvdEntries.add(bank6);

        accPvdList.getAccPvd().addAll(accPvdEntries);
        respList.setAccPvdList(accPvdList);

        System.out.print(Log.toXml(respList));
    }
}
