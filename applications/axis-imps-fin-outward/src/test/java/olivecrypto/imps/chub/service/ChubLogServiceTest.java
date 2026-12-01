package olivecrypto.imps.chub.service;


import static org.mockito.Mockito.*;

import com.google.gson.Gson;

import olivecrypto.imps.chubservice.ChubLogData;
import olivecrypto.imps.chubservice.ChubLogService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.slf4j.Logger;

class ChubLogServiceTest {

    private ChubLogService chubLogService;
    private Logger mockLogger;

    @BeforeEach
    void setUp() {
        chubLogService = new ChubLogService();

        // Replace the internal logger with a mock
        mockLogger = mock(Logger.class);
        // Use reflection to set the private logger field
        try {
            var field = ChubLogService.class.getDeclaredField("chublogger");
            field.setAccessible(true);
            field.set(chubLogService, mockLogger);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void chubLogData_shouldCallLoggerWithJson() {
        // Arrange
        ChubLogData logData = new ChubLogData();
        logData.transid="123";
        logData.accountno="Test Message";

        // Optionally, spy on Gson to verify toJson is called
        Gson gsonSpy = spy(new Gson());
        try {
            var field = ChubLogService.class.getDeclaredField("gson");
            field.setAccessible(true);
            field.set(chubLogService, gsonSpy);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Act
        chubLogService.chubLogData(logData);

        // Assert
        verify(mockLogger).debug(eq("Chub LogData Before Posting SMS:{}"), anyString());
        verify(gsonSpy).toJson(logData);
    }
}
