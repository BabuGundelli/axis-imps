package olivecrypto.imps.util;

import java.net.InetAddress;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class ServerInfo {

    private static String ipAddress;
    private static String port;

    @Value("${server.port}")
    private String serverPort;

    @PostConstruct
    public void init() throws Exception {
        InetAddress ipAddr = InetAddress.getLocalHost();
        ipAddress = ipAddr.getHostAddress();
        port = serverPort;
    }

    public static String getIpAddress() {
        return ipAddress;
    }

    public static String getPort() {
        return port;
    }
}
