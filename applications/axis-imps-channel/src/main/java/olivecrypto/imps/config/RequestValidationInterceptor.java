package olivecrypto.imps.config;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.exception.IMPSException;
 
@Component
@Slf4j
public class RequestValidationInterceptor implements HandlerInterceptor {
 
    private final ParamsConfigHolder configHolder;
 
    public RequestValidationInterceptor(ParamsConfigHolder configHolder) {
        this.configHolder = configHolder;
    }
 
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IMPSException {
        String requestType = request.getParameter("REQUEST_TYPE");
        String path = request.getRequestURI();
        Map<String, String[]> params = request.getParameterMap();
 
//        // 1. Duplicate parameter check
//        for (Map.Entry<String, String[]> entry : params.entrySet()) {
//            if (entry.getValue() != null && entry.getValue().length > 1) {
//                log.info("Duplicate parameter: {}", entry.getKey());
//                throw new IMPSException("DRP", entry.getKey());
//            }
//        }
// 
        // 2. Mandatory parameter check
        Map<String, Set<String>> typeToParamsMap = configHolder.getMandatoryParamsPerApi().get(path);
        Set<String> mandatoryParams = (typeToParamsMap != null && requestType != null) ? typeToParamsMap.get(requestType) : null;
        if (mandatoryParams != null) {
            for (String param : mandatoryParams) {
                String[] values = params.get(param);
                if (values == null || values.length == 0 || values[0].isEmpty()) {
                    log.info("Missing mandatory parameter: {}", param);
                    throw new IMPSException("RMP", param);
                }
            }
        }
 
//        // 3. Allowed parameter check
//        Map<String, Set<String>> allowedParamsMap = configHolder.getAllowedParamsPerApi().get(path);
//        Set<String> allowedParams = (allowedParamsMap != null && requestType != null) ? allowedParamsMap.get(requestType) : null;
//        if (allowedParams != null) {
//            for (String param : params.keySet()) {
//                if (!allowedParams.contains(param)) {
//                    log.info("Unexpected parameter: {}", param);
//                    throw new IMPSException("URP", param);
//                }
//            }
//        }
// 
        return true;
    }
}