package lk.sampath.cas_facility_paper.decryptor;

import lk.sampath.cas_facility_paper.exception.CipheringException;
import lk.sampath.cas_facility_paper.util.CommonParamSetter;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.MapPropertySource;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Log4j2
public class EarlyDecryptListener
        implements ApplicationListener<ApplicationEnvironmentPreparedEvent> {

    @Override
    public void onApplicationEvent(ApplicationEnvironmentPreparedEvent event) {

        ConfigurableEnvironment env = event.getEnvironment();

        log.info("Decryption started");

        try {
            String certPath = getProperty(env, "cert.path", "CERT_PATH");
            String certPassword = getProperty(env, "cert.password", "CERT_PASSWORD");
            String key = getProperty(env, "enc.key", "ENC_KEY");

            validateInputs(certPath, certPassword, key);

            Map<String, Object> decryptedProps = decryptAllProperties(env, key, certPath, certPassword);

            applyDecryptedProperties(env, decryptedProps);

        } catch (CipheringException e) {
            log.error("Decryption failed:", e);
            throw e;
        } catch (Exception e) {
            log.error("Unexpected failure during decryption", e);
            throw new CipheringException("Unexpected failure during environment decryption", e);
        }
    }

    private String getProperty(ConfigurableEnvironment env, String propKey, String envKey) {

        String value = env.getProperty(propKey);

        if (value == null || value.startsWith("${")) {
            value = env.getProperty(envKey);
        }

        if (value == null || value.isBlank()) {
            throw new CipheringException("Missing configuration: " + propKey + " / " + envKey);
        }

        return value;
    }

    private void validateInputs(String certPath, String certPassword, String secret) {

        if (certPath == null || certPassword == null) {
            throw new CipheringException("Certificate configuration missing");
        }

        if (secret == null || secret.isBlank()) {
            throw new CipheringException("enc.key (secret) is missing or empty");
        }
    }

    private Map<String, Object> decryptAllProperties(
            ConfigurableEnvironment env, String secret, String certPath, String certPassword) {

        Map<String, Object> decryptedProps = new HashMap<>();

        env.getPropertySources()
                .forEach(
                        ps -> {
                            if (!(ps instanceof EnumerablePropertySource<?> eps)) {
                                return;
                            }

                            for (String key : eps.getPropertyNames()) {

                                Object value = eps.getProperty(key);

                                String decrypted = decryptIfEncrypted(key, value, secret, certPath, certPassword);

                                if (decrypted != null) {
                                    decryptedProps.put(key, decrypted);
                                }
                            }
                        });

        return decryptedProps;
    }

    private String decryptIfEncrypted(
            String key, Object value, String secret, String certPath, String certPassword) {

        if (!(value instanceof String strValue)) {
            return null;
        }

        if (!strValue.startsWith("ENC(") || !strValue.endsWith(")")) {
            return null;
        }

        try {
            log.debug("Decrypting property: {}", key);

            return performDecryption(strValue, secret, certPath, certPassword);

        } catch (Exception e) {
            log.error("Failed to decrypt property: {}", key, e);
            throw new CipheringException("Failed to decrypt property: " + key, e);
        }
    }

    private void applyDecryptedProperties(
            ConfigurableEnvironment env, Map<String, Object> decryptedProps) {

        if (!decryptedProps.isEmpty()) {

            env.getPropertySources()
                    .addFirst(new MapPropertySource("decryptedProperties", decryptedProps));

            log.info("{} properties decrypted successfully", decryptedProps.size());

        } else {
            log.info("No ENC() properties found");
        }
    }

    private String performDecryption(
            String value, String secret, String certPath, String certPassword) {

        try {

            if (value.length() < 6) {
                throw new CipheringException("Invalid ENC format");
            }

            byte[] decoded = Base64.getDecoder().decode(value.substring(4, value.length() - 1));

            PrivateKey privateKey = CommonParamSetter.getPrivateKeyFromP12(certPath, certPassword);

            ByteBuffer buffer = ByteBuffer.wrap(decoded);

            if (buffer.remaining() < 1) {
                throw new CipheringException("Invalid encrypted payload (missing version)");
            }
            buffer.get();

            if (buffer.remaining() < 256) {
                throw new CipheringException("Invalid encrypted payload (invalid key size)");
            }

            byte[] encryptedKey = new byte[256];
            buffer.get(encryptedKey);

            Cipher rsaCipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");

            rsaCipher.init(Cipher.DECRYPT_MODE, privateKey);

            byte[] aesKeyBytes = rsaCipher.doFinal(encryptedKey);

            byte[] secretBytes = Base64.getDecoder().decode(secret);

            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            sha.update(aesKeyBytes);
            sha.update(secretBytes);

            byte[] finalKeyBytes = sha.digest();
            SecretKey finalKey = new SecretKeySpec(finalKeyBytes, 0, 32, "AES");

            if (buffer.remaining() < 12) {
                throw new CipheringException("Invalid payload (missing IV)");
            }

            byte[] iv = new byte[12];
            buffer.get(iv);

            byte[] cipherText = new byte[buffer.remaining()];
            buffer.get(cipherText);

            Cipher aesCipher = Cipher.getInstance("AES/GCM/NoPadding");
            aesCipher.init(Cipher.DECRYPT_MODE, finalKey, new GCMParameterSpec(128, iv));

            return new String(aesCipher.doFinal(cipherText), StandardCharsets.UTF_8);

        } catch (CipheringException e) {
            throw e;
        } catch (Exception e) {
            throw new CipheringException("Crypto decryption failed", e);
        }
    }
}
