package olivecrypto.imps.listaccpvd;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.ImpsAuditLogService;
import olivecrypto.imps.domain.ImpsAuditLog;
import olivecrypto.imps.meta.ProcessAccPvdAck;
import olivecrypto.imps.msg.PayConstant;
@Service
@Slf4j
public class ProcessAccPvdAckImpl implements ProcessAccPvdAck {
	
	ImpsAuditLogService auditLogService;
	ProcessAccPvdAckImpl(ImpsAuditLogService auditLogService){
		this.auditLogService = auditLogService;
	}
	
	@Override
	public void processNegativeAck() {
		try {
			ImpsAuditLog auditLog = auditLogService.findByApi(PayConstant.LIST_ACC_PVD.name());
			if(auditLog!=null) {
				auditLog.setStatus("FAILURE");
				auditLog.setNewrecords(0);
				auditLog.setUpdatedrecords(0);
				auditLogService.save(auditLog);
			}
		} catch (Exception e) {
			log.error("EXCEPTION::{}",e);
		}
	}
}
