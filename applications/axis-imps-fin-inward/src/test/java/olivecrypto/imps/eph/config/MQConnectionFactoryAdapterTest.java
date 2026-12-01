package olivecrypto.imps.eph.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ibm.mq.jakarta.jms.MQQueueConnectionFactory;

import jakarta.jms.Connection;
import jakarta.jms.JMSContext;
import jakarta.jms.JMSException;

/**
 * Unit tests for MQConnectionFactoryAdapter
 */
class MQConnectionFactoryAdapterTest {

    private MQQueueConnectionFactory mqQueueConnectionFactory;
    private MQConnectionFactoryAdapter adapter;

    @BeforeEach
    void setUp() {
        mqQueueConnectionFactory = mock(MQQueueConnectionFactory.class);
        adapter = new MQConnectionFactoryAdapter(mqQueueConnectionFactory);
    }

    // ---------------------------------------------------
    // createConnection() without credentials
    // ---------------------------------------------------

    @Test
    void createConnection_success_shouldReturnConnection() throws Exception {
        Connection connection = mock(Connection.class);

        when(mqQueueConnectionFactory.createConnection())
                .thenReturn(connection);

        Connection result = adapter.createConnection();

        assertNotNull(result);
        assertEquals(connection, result);
        verify(mqQueueConnectionFactory).createConnection();
    }

    @Test
    void createConnection_exception_shouldReturnNull() throws Exception {
        when(mqQueueConnectionFactory.createConnection())
                .thenThrow(new JMSException("MQ down"));

        Connection result = adapter.createConnection();

        assertNull(result);
        verify(mqQueueConnectionFactory).createConnection();
    }

    // ---------------------------------------------------
    // createConnection(username, password)
    // ---------------------------------------------------

    @Test
    void createConnection_withCredentials_success_shouldReturnConnection() throws Exception {
        Connection connection = mock(Connection.class);

        when(mqQueueConnectionFactory.createConnection("user", "pass"))
                .thenReturn(connection);

        Connection result = adapter.createConnection("user", "pass");

        assertNotNull(result);
        assertEquals(connection, result);
        verify(mqQueueConnectionFactory).createConnection("user", "pass");
    }

    @Test
    void createConnection_withCredentials_exception_shouldReturnNull() throws Exception {
        when(mqQueueConnectionFactory.createConnection("user", "pass"))
                .thenThrow(new JMSException("Auth failed"));

        Connection result = adapter.createConnection("user", "pass");

        assertNull(result);
        verify(mqQueueConnectionFactory).createConnection("user", "pass");
    }

    // ---------------------------------------------------
    // createContext() methods (currently unimplemented)
    // ---------------------------------------------------

    @Test
    void createContext_shouldReturnNull() {
        JMSContext context = adapter.createContext();
        assertNull(context);
    }

    @Test
    void createContext_withCredentials_shouldReturnNull() {
        JMSContext context = adapter.createContext("user", "pass");
        assertNull(context);
    }

    @Test
    void createContext_withCredentialsAndSession_shouldReturnNull() {
        JMSContext context = adapter.createContext("user", "pass", 1);
        assertNull(context);
    }

    @Test
    void createContext_withSession_shouldReturnNull() {
        JMSContext context = adapter.createContext(1);
        assertNull(context);
    }
}
