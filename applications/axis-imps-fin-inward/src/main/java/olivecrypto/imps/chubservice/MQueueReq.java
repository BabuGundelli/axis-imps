package olivecrypto.imps.chubservice;
import java.util.List;
public class MQueueReq {
	public MQueueAuth auth;
	public MQueueLogInfo logInfo;
	public MQueueContext context;
	public List<MQueueData> collection;
}