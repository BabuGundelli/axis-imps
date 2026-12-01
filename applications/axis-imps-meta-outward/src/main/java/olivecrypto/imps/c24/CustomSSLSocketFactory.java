package olivecrypto.imps.c24;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.KeyStore;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;

import org.jpos.core.Configurable;
import org.jpos.core.Configuration;
import org.jpos.core.ConfigurationException;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOClientSocketFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomSSLSocketFactory implements ISOClientSocketFactory, Configurable {

	private Logger logger = LoggerFactory.getLogger(CustomSSLSocketFactory.class);

	private Configuration cfg;

	@Override
	public void setConfiguration(Configuration cfg) throws ConfigurationException {
		this.cfg = cfg;
		logger.info("CBS SSLHandshake configuration is Started");
	}

	@Override
	public Socket createSocket(String host, int port) throws IOException, ISOException {
		try {
			// Read properties passed from the jPOS XML channel configuration
			String keystorePath = cfg.get("keystore", "");
			String keystorePass = cfg.get("storepass", "");
			String truststorePath = cfg.get("truststore", "");
			String truststorePass = cfg.get("trustpass", "");
			String protocol = cfg.get("enabledProtocols", "TLSv1.3");
			String cipherSuitesStr = cfg.get("enabledCipherSuites", "");

			logger.info("Initializing Custom SSL Socket for {}:{} using protocol {}", host, port, protocol);

			KeyStore identityKeyStore = KeyStore.getInstance("JKS");
			try (FileInputStream identityKeyStoreFile = new FileInputStream(new File(keystorePath))) {
				identityKeyStore.load(identityKeyStoreFile, keystorePass.toCharArray());
			}

			KeyStore trustKeyStore = KeyStore.getInstance("JKS");
			try (FileInputStream trustKeyStoreFile = new FileInputStream(new File(truststorePath))) {
				trustKeyStore.load(trustKeyStoreFile, truststorePass.toCharArray());
			}

			KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
			kmf.init(identityKeyStore, keystorePass.toCharArray());

			TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
			tmf.init(trustKeyStore);

			SSLContext sslContext = SSLContext.getInstance(protocol);
			sslContext.init(kmf.getKeyManagers(), tmf.getTrustManagers(), null);

			SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();
			SSLSocket socket = (SSLSocket) sslSocketFactory.createSocket(host, port);

			socket.setEnabledProtocols(new String[] { protocol });
			if (cipherSuitesStr != null && !cipherSuitesStr.trim().isEmpty()) {
				socket.setEnabledCipherSuites(cipherSuitesStr.split(","));
			}

			socket.startHandshake();
			logger.info("Successfully established SSL handshake with {}:{} using {}", host, port,socket.getSession().getCipherSuite());
			return socket;
		} catch (Exception e) {
			logger.error("{}:Failed to create custom SSL socket", e);
			throw new IOException("Failed to create custom SSL socket", e);
		}
	}
}
