package olivecrypto.imps.benelookup.esb.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public  class Response {
        public Header header;
        public Error error;
        public ESBEncyBody body;
        
		public Error getError() {
			return error;
		}
		
		public ESBEncyBody getBody() {
			return body;
		}
		
    }
