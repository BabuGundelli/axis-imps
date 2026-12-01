
package olivecrypto.imps.benelookup.esb.vo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;

@Service
public class ESBPostService {
	
	private final Logger logger = LoggerFactory.getLogger("ESB");
	
	public String jsonPost(String json,String desturl) {
			logger.debug("ESB Request body:{}",json); 
			StringBuffer response = null;
		try {
			URL url = new URL(desturl);
			
		if(desturl.toLowerCase().contains("https")) {
			HttpsURLConnection 	conn=(HttpsURLConnection) url.openConnection();

			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Content-Type", "application/json");
//			conn.setRequestProperty("Authorization", "key=" + apikey);

			conn.setDoOutput(true);
			conn.setConnectTimeout(3*1000);
			conn.setReadTimeout(5*1000);
			OutputStream os = conn.getOutputStream();
			os.write(json.getBytes());
			os.flush();
			os.close();

			int responseCode = conn.getResponseCode();
			logger.debug("HTTPS SERVICE RESPONSE CODE ::{}" , responseCode);
			logger.debug("Data from ESB :{}",new Gson().toJson(conn.getInputStream()));
			BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
			String inputLine;
			 response = new StringBuffer();
			 logger.debug("read from ESB data :{}",in.readLine());
			while ((inputLine = in.readLine()) != null) {
			    response.append(inputLine);
			}
			in.close();
			 logger.debug("response from ESB :{}",response.toString());
			return response.toString();

			} else {
				HttpURLConnection conn = (HttpURLConnection) url.openConnection();

				conn.setDoOutput(true);
				conn.setRequestMethod("POST");
				conn.setRequestProperty("Content-Type", "application/json");
				conn.setDoOutput(true);
				conn.setConnectTimeout(3*1000);
				conn.setReadTimeout(5*1000);
				
				OutputStream os = conn.getOutputStream();
				os.write(json.getBytes());
				os.flush();
				os.close();

				int responseCode = conn.getResponseCode();
				logger.debug("HTTP SERVICE RESPONSE CODE ::{}" , responseCode);
				BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
		//		String inputLine;
				
				
				int input;
				while ((input = in.read()) != -1) {
					response.append((char)input);
				} 
				
				in.close();
				logger.debug("response from ESB :{}",response.toString());
				return response.toString();

			}
		}catch (Exception e) {
			logger.error("Error in esb service ",e);
		}
        logger.debug("Finall calling >>>>>>>>>>>>>>>>");
        logger.debug("response from ESB :{}",response.toString());
		return response.toString();
	}


	public String jsonPost1(String json, String desturl) {
		logger.debug("ESB Request body:{}", json);
		StringBuffer response = new StringBuffer();
		try {
			URL url = new URL(desturl);
			HttpURLConnection conn;
			if (desturl.toLowerCase().contains("https")) {
				conn = (HttpsURLConnection) url.openConnection();
			} else {
				conn = (HttpURLConnection) url.openConnection();
			}

			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Content-Type", "application/json");
			conn.setConnectTimeout(3 * 1000);
			conn.setReadTimeout(5 * 1000);
			try (OutputStream os = conn.getOutputStream()) {
				os.write(json.getBytes());
				os.flush();
			}
			int responseCode = conn.getResponseCode();
			logger.debug("SERVICE RESPONSE CODE ::{}", responseCode);
			try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
				String inputLine;
				while ((inputLine = in.readLine()) != null) {
					response.append(inputLine);
				}
			} catch (IOException e) {
				try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getErrorStream()))) {
					String inputLine;
					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
				}
			}

			logger.debug("Response from ESB :{}", response.toString());
			return response.toString();

		} catch (Exception e) {
			logger.error("Error in esb service ", e);
		}
		logger.debug("Final calling >>>>>>>>>>>>>>>>");
		logger.debug("Response from ESB :{}", response.toString());
		return response.toString();
	}
}