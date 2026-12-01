package olivecrypto.imps.exception;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class IMPSExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(IMPSExceptionHandler.class);

    /**
     * Handles missing request parameters
     */
    @ExceptionHandler(IMPSException.class)
	 public @ResponseBody String handleMissingParamterException(IMPSException ex) throws IOException {
      return ex.getCode()+"|" + ex.getDescription()+"|"+ " |    |   |";
  }

}
