package olivecrypto.imps.eph.config;

import com.ibm.mq.jakarta.jms.MQQueueConnectionFactory;

import jakarta.jms.Connection;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.JMSException;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class MQConnectionFactoryAdapter implements ConnectionFactory {
    private final MQQueueConnectionFactory mqConnectionFactory;

    public MQConnectionFactoryAdapter(MQQueueConnectionFactory mqConnectionFactory) {
        this.mqConnectionFactory = mqConnectionFactory;
    }

    @Override
    public Connection createConnection(){
        try {
			return (Connection) mqConnectionFactory.createConnection();
		} catch (JMSException e) {
			log.error("EXCEPTION WHILE MQ CONNCETION CONFIGUARATION:{}", e);
		}
		return null;
    }

    @Override
    public Connection createConnection(String username, String password) throws JMSException {
        try {
			return (Connection) mqConnectionFactory.createConnection(username, password);
		} catch (JMSException e) {
			log.error("EXCEPTION WHILE MQ CONNCETION CONFIGUARATION:{}", e);
		}
		return null;
    }

	@Override
	public JMSContext createContext() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public JMSContext createContext(String userName, String password) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public JMSContext createContext(String userName, String password, int sessionMode) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public JMSContext createContext(int sessionMode) {
		// TODO Auto-generated method stub
		return null;
	}
}