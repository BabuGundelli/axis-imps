package olivecrypto.imps.json.controller;

import java.lang.reflect.Field;
import java.util.List;

import org.springframework.stereotype.Service;

import olivecrypto.imps.config.MandatoryFieldConfig;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.vo.OutwardRequest;

@Service
public class ValidateJsonRequest {

	MandatoryFieldConfig mandatoryFieldConfig;

	ValidateJsonRequest(MandatoryFieldConfig mandatoryFieldConfig) {
		this.mandatoryFieldConfig = mandatoryFieldConfig;
	}

	public void validateParameters(OutwardRequest req, String type)
			throws IMPSException, NoSuchFieldException, IllegalArgumentException, IllegalAccessException {

		List<String> fields = mandatoryFieldConfig.getMandatoryFields(type, req.requesttype);

		if (fields == null) {
			throw new IMPSException("RMP", "RequestType_Mismatch");
		}

		for (String fieldName : fields) {

			Field field = OutwardRequest.class.getDeclaredField(fieldName);
			field.setAccessible(true);

			Object value = field.get(req);

			if (value == null || value.toString().trim().isEmpty()) {
				throw new IMPSException("RMP", fieldName + " is Mandatory in the Request");
			}
		}
	}
}
