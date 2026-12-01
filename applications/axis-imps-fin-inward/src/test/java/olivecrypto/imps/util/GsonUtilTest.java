
package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

import com.google.gson.Gson;

class GsonUtilTest {

    @Test
    void getGson_ShouldReturnSameGsonInstance() {

        Gson firstInstance = GsonUtil.getGson();
        Gson secondInstance = GsonUtil.getGson();

        assertNotNull(firstInstance);
        assertSame(firstInstance, secondInstance);
    }
}
