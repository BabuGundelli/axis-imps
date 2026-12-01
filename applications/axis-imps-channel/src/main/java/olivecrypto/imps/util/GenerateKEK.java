package olivecrypto.imps.util;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GenerateKEK {

    public static void main(String[] args) throws Exception {

        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);

        SecretKey kek = keyGen.generateKey();

        Files.write(
            Paths.get("kek1.key"),
            kek.getEncoded());

        System.out.println("KEK generated successfully.");
    }
}