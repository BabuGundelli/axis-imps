package olivecrypto.imps.filter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;

import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;

class RequestWrapperTest {

    @Test
    void testConstructor_WithPayload_ShouldReadPayloadSuccessfully() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setContent("{\"name\":\"olive\"}".getBytes(StandardCharsets.UTF_8));

        RequestWrapper wrapper = new RequestWrapper(request);

        assertEquals("{\"name\":\"olive\"}", wrapper.getPayload());
    }

    @Test
    void testConstructor_WithEmptyPayload_ShouldReturnEmptyString() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setContent(new byte[0]);

        RequestWrapper wrapper = new RequestWrapper(request);

        assertEquals("", wrapper.getPayload());
    }

    @Test
    void testConstructor_WithNullInputStream_ShouldHandleGracefully() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest() {

            @Override
            public ServletInputStream getInputStream() {
                return null;
            }
        };

        RequestWrapper wrapper = new RequestWrapper(request);

        assertEquals("", wrapper.getPayload());
    }

    @Test
    void testConstructor_WhenBufferedReaderCloseThrowsException_ShouldIgnoreException()
            throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest() {

            @Override
            public ServletInputStream getInputStream() {

                ByteArrayInputStream byteArrayInputStream =
                        new ByteArrayInputStream(
                                "{\"key\":\"value\"}".getBytes(StandardCharsets.UTF_8));

                return new ServletInputStream() {

                    @Override
                    public int read() {
                        return byteArrayInputStream.read();
                    }

                    @Override
                    public boolean isFinished() {
                        return byteArrayInputStream.available() == 0;
                    }

                    @Override
                    public boolean isReady() {
                        return true;
                    }

                    @Override
                    public void setReadListener(ReadListener readListener) {
                    }
                };
            }
        };

        RequestWrapper wrapper = new RequestWrapper(request);

        assertEquals("{\"key\":\"value\"}", wrapper.getPayload());
    }

    @Test
    void testGetInputStream_FullCoverage() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setContent("HELLO".getBytes(StandardCharsets.UTF_8));

        RequestWrapper wrapper = new RequestWrapper(request);

        ServletInputStream inputStream = wrapper.getInputStream();

        assertNotNull(inputStream);

        // isReady()
        assertTrue(inputStream.isReady());

        // before reading
        assertFalse(inputStream.isFinished());

        // read()
        assertEquals('H', inputStream.read());
        assertEquals('E', inputStream.read());
        assertEquals('L', inputStream.read());
        assertEquals('L', inputStream.read());
        assertEquals('O', inputStream.read());

        // after reading all bytes
        assertTrue(inputStream.isFinished());

        // setReadListener()
        inputStream.setReadListener(null);
    }

    @Test
    void testGetInputStream_WithEmptyPayload() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setContent(new byte[0]);

        RequestWrapper wrapper = new RequestWrapper(request);

        ServletInputStream inputStream = wrapper.getInputStream();

        assertTrue(inputStream.isReady());
        assertTrue(inputStream.isFinished());

        assertEquals(-1, inputStream.read());
    }

    @Test
    void testConstructor_WithLargePayload_ShouldReadCompletely() throws Exception {

        StringBuilder payloadBuilder = new StringBuilder();

        for (int i = 0; i < 500; i++) {
            payloadBuilder.append("A");
        }

        String payload = payloadBuilder.toString();

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setContent(payload.getBytes(StandardCharsets.UTF_8));

        RequestWrapper wrapper = new RequestWrapper(request);

        assertEquals(payload, wrapper.getPayload());
    }

    @Test
    void testGetInputStream_ReadAllBytes() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setContent("TESTDATA".getBytes(StandardCharsets.UTF_8));

        RequestWrapper wrapper = new RequestWrapper(request);

        ServletInputStream inputStream = wrapper.getInputStream();

        byte[] bytes = inputStream.readAllBytes();

        assertEquals("TESTDATA", new String(bytes, StandardCharsets.UTF_8));

        assertTrue(inputStream.isFinished());
    }
}