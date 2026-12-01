package olivecrypto.imps.c24;

import org.jpos.core.Configuration;
import org.jpos.iso.ISOException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import javax.net.ssl.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.KeyStore;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomSSLSocketFactoryTest {

	private CustomSSLSocketFactory factory;
	private Configuration cfg;

	@BeforeEach
	void setUp() throws Exception {
		factory = new CustomSSLSocketFactory();
		cfg = mock(Configuration.class);
		factory.setConfiguration(cfg);
	}

	// ✅ Helper to create dummy keystore
	private File createKeyStore(String password) throws Exception {
		File file = File.createTempFile("test", ".jks");
		KeyStore ks = KeyStore.getInstance("JKS");
		ks.load(null, password.toCharArray());

		try (FileOutputStream fos = new FileOutputStream(file)) {
			ks.store(fos, password.toCharArray());
		}
		return file;
	}

	// SUCCESS CASE
	@Test
	void testCreateSocket_success() throws Exception {

		File ks = createKeyStore("pass");

		when(cfg.get("keystore", "")).thenReturn(ks.getAbsolutePath());
		when(cfg.get("storepass", "")).thenReturn("pass");
		when(cfg.get("truststore", "")).thenReturn(ks.getAbsolutePath());
		when(cfg.get("trustpass", "")).thenReturn("pass");
		when(cfg.get("enabledProtocols", "TLSv1.3")).thenReturn("TLSv1.2");
		when(cfg.get("enabledCipherSuites", "")).thenReturn("");

		try (MockedStatic<SSLContext> sslMock = mockStatic(SSLContext.class)) {

			SSLContext ctx = mock(SSLContext.class);
			SSLSocketFactory sf = mock(SSLSocketFactory.class);
			SSLSocket socket = mock(SSLSocket.class);

			sslMock.when(() -> SSLContext.getInstance("TLSv1.2")).thenReturn(ctx);
			when(ctx.getSocketFactory()).thenReturn(sf);
			when(sf.createSocket("localhost", 443)).thenReturn(socket);

			SSLSession session = mock(SSLSession.class);
			when(socket.getSession()).thenReturn(session);
			when(session.getCipherSuite()).thenReturn("TLS_TEST");

			Socket result = factory.createSocket("localhost", 443);

			assertNotNull(result);
			assertTrue(result instanceof SSLSocket);

			verify(socket).setEnabledProtocols(new String[] { "TLSv1.2" });
			verify(socket).startHandshake();
		}
	}

	// SUCCESS WITH CIPHER SUITES
	@Test
	void testCreateSocket_withCipherSuites() throws Exception {

		File ks = createKeyStore("pass");

		when(cfg.get("keystore", "")).thenReturn(ks.getAbsolutePath());
		when(cfg.get("storepass", "")).thenReturn("pass");
		when(cfg.get("truststore", "")).thenReturn(ks.getAbsolutePath());
		when(cfg.get("trustpass", "")).thenReturn("pass");
		when(cfg.get("enabledProtocols", "TLSv1.3")).thenReturn("TLSv1.3");
		when(cfg.get("enabledCipherSuites", "")).thenReturn("TLS_AES_128_GCM_SHA256");

		try (MockedStatic<SSLContext> sslMock = mockStatic(SSLContext.class)) {

			SSLContext ctx = mock(SSLContext.class);
			SSLSocketFactory sf = mock(SSLSocketFactory.class);
			SSLSocket socket = mock(SSLSocket.class);

			sslMock.when(() -> SSLContext.getInstance("TLSv1.3")).thenReturn(ctx);
			when(ctx.getSocketFactory()).thenReturn(sf);
			when(sf.createSocket(anyString(), anyInt())).thenReturn(socket);

			SSLSession session = mock(SSLSession.class);
			when(socket.getSession()).thenReturn(session);
			when(session.getCipherSuite()).thenReturn("TLS_AES_128_GCM_SHA256");

			Socket result = factory.createSocket("host", 123);

			assertNotNull(result);

			verify(socket).setEnabledCipherSuites(new String[] { "TLS_AES_128_GCM_SHA256" });
		}
	}

	// FILE NOT FOUND → EXCEPTION BLOCK
	@Test
	void testCreateSocket_fileNotFound_exception() {

		when(cfg.get(anyString(), anyString())).thenReturn("invalid-file");

		IOException ex = assertThrows(IOException.class, () -> factory.createSocket("localhost", 443));

		assertNotNull(ex);
		assertTrue(ex.getMessage().contains("Failed"));
		assertNotNull(ex.getCause()); // ensures catch block executed
	}

	// INVALID PROTOCOL EXCEPTION
	@Test
	void testCreateSocket_invalidProtocol_exception() throws Exception {

		File ks = createKeyStore("pass");

		when(cfg.get("keystore", "")).thenReturn(ks.getAbsolutePath());
		when(cfg.get("storepass", "")).thenReturn("pass");
		when(cfg.get("truststore", "")).thenReturn(ks.getAbsolutePath());
		when(cfg.get("trustpass", "")).thenReturn("pass");
		when(cfg.get("enabledProtocols", "TLSv1.3")).thenReturn("BAD_PROTOCOL");

		IOException ex = assertThrows(IOException.class, () -> factory.createSocket("localhost", 443));

		assertNotNull(ex);
		assertTrue(ex.getMessage().contains("Failed"));
	}

	// SOCKET CREATION FAILURE EXCEPTION BLOCK
	@Test
	void testCreateSocket_socketFailure_exception() throws Exception {

		File ks = createKeyStore("pass");

		when(cfg.get(anyString(), anyString())).thenAnswer(inv -> {
			String key = inv.getArgument(0);
			if (key.equals("enabledProtocols"))
				return "TLSv1.2";
			return ks.getAbsolutePath();
		});

		try (MockedStatic<SSLContext> sslMock = mockStatic(SSLContext.class)) {

			SSLContext ctx = mock(SSLContext.class);
			SSLSocketFactory sf = mock(SSLSocketFactory.class);

			sslMock.when(() -> SSLContext.getInstance("TLSv1.2")).thenReturn(ctx);
			when(ctx.getSocketFactory()).thenReturn(sf);

			when(sf.createSocket(anyString(), anyInt())).thenThrow(new RuntimeException("Socket error"));

			IOException ex = assertThrows(IOException.class, () -> factory.createSocket("localhost", 443));

			assertNotNull(ex);
			assertNotNull(ex.getCause());
		}
	}

	// CONFIGURATION TEST
	@Test
	void testSetConfiguration() throws Exception {
		Configuration newCfg = mock(Configuration.class);

		factory.setConfiguration(newCfg);

		assertNotNull(factory);
	}
}