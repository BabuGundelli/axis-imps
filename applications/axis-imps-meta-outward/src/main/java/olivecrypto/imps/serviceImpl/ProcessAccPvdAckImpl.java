package olivecrypto.imps.serviceImpl;

import java.util.Date;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.ImpsAuditLogService;
import olivecrypto.imps.domain.ImpsAuditLog;
import olivecrypto.imps.meta.ProcessAccPvdAck;
import olivecrypto.imps.util.ReqTraceFields;
@Service
@Slf4j
public class ProcessAccPvdAckImpl implements ProcessAccPvdAck {
	
	ImpsAuditLogService auditLogService;
	
	public ProcessAccPvdAckImpl(ImpsAuditLogService auditLogService) {
		this.auditLogService=auditLogService;
	}
	
	@Override
	public void processNegativeAck() {
		try {
			ImpsAuditLog auditLog=new ImpsAuditLog();
				auditLog.setStatus(ReqTraceFields.FAILURE);
				auditLog.setNewrecords(0);
				auditLog.setUpdatedrecords(0);
				auditLog.setCreatedDate(new Date());
				auditLog.setUpdatedDate(new Date());
				auditLogService.save(auditLog);
		} catch (Exception e) {
			log.error("Exception while storing negative ack scenario in auditlog::{}",e);
		}
	}
}
