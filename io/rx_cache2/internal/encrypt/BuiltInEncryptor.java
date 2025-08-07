package io.rx_cache2.internal.encrypt;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

public final class BuiltInEncryptor implements Encryptor {
    private static final int KEY_LENGTH;
    private static final int nsX;
    private Cipher nsY;
    private Cipher nsZ;

    private void CK(String s) {
    }

    private SecretKeySpec CL(String s) throws Exception {
        SecureRandom secureRandom0 = SecureRandom.getInstance("SHA1PRNG");
        secureRandom0.setSeed(s.getBytes("UTF-8"));
        KeyGenerator keyGenerator0 = KeyGenerator.getInstance("AES");
        keyGenerator0.init(0x80, secureRandom0);
        return new SecretKeySpec(keyGenerator0.generateKey().getEncoded(), "AES");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0) {
    }

    @Override  // io.rx_cache2.internal.encrypt.Encryptor
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0, File file1) {
    }

    @Override  // io.rx_cache2.internal.encrypt.Encryptor
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0, File file1) {
    }
}

