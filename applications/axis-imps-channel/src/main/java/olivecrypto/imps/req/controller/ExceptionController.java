package olivecrypto.imps.req.controller;

import java.io.IOException;

import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.request.WebRequest;

import jakarta.servlet.http.HttpServletResponse;

@ControllerAdvice
public class ExceptionController {

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public @ResponseBody String handleMissingParamterException(MissingServletRequestParameterException ex,
			WebRequest request, HttpServletResponse response) throws IOException {
		return "RMP|" + ex.getParameterName() + "|" + " |    |   |";
	}
}
