package olivecrypto.imps.json.controller;

import org.springframework.core.annotation.Order;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;

import jakarta.servlet.http.HttpServletRequest;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.vo.ChannelResp;

/**
 * @author BabuGundelli This class is a global exception handler for the
 *         application, specifically designed to handle validation exceptions
 *         that occur when method arguments fail validation checks. It uses
 *         Spring's @RestControllerAdvice annotation to intercept exceptions across
 *         the whole application and provides a centralized way to handle them.
 */

@RestControllerAdvice(basePackages = "olivecrypto.imps.json.controller")
@Order(1)
public class ExceptionJsonController {

	@ExceptionHandler({ MethodArgumentNotValidException.class, BindException.class, IMPSException.class,  HttpMessageNotReadableException.class})
	public ChannelResp handleValidation(Exception ex, HttpServletRequest request) {

		String errorMsg = null;

		if (ex instanceof MethodArgumentNotValidException manv) {
			errorMsg = manv.getBindingResult().getFieldError().getDefaultMessage();
		} else if (ex instanceof BindException be) {
			errorMsg = be.getBindingResult().getFieldError().getDefaultMessage();
		} else if (ex instanceof IMPSException impsEx) {
			errorMsg = impsEx.getDescription();
		} else if(ex instanceof UnrecognizedPropertyException hmnr) {
			errorMsg = "UNKNOWN_FIELDS_"+ hmnr.getPropertyName();
		}

		ChannelResp resp = new ChannelResp();
		resp.setResponsecode("RMP");
		resp.setDescription(errorMsg);

		// needed for encryption layer
		request.setAttribute("requestid", request.getParameter("requestid"));

		return resp;
	}
}