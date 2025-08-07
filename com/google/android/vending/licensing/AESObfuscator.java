package com.google.android.vending.licensing;

import com.google.android.vending.licensing.util.Base64;
import com.google.android.vending.licensing.util.Base64DecoderException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class AESObfuscator implements Obfuscator {
    private static final String CIPHER_ALGORITHM;
    private static final byte[] IV;
    private static final String KEYGEN_ALGORITHM;
    private static final String UTF8;
    private static final String header;
    private Cipher mDecryptor;
    private Cipher mEncryptor;

    static {
    }

    public AESObfuscator(byte[] arr_b, String s, String s1) {
        try {
            SecretKeySpec secretKeySpec0 = new SecretKeySpec(SecretKeyFactory.getInstance("PBEWITHSHAAND256BITAES-CBC-BC").generateSecret(new PBEKeySpec((s + s1).toCharArray(), arr_b, 0x400, 0x100)).getEncoded(), "AES");
            this.mEncryptor = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.mEncryptor.init(1, secretKeySpec0, new IvParameterSpec(AESObfuscator.IV));
            this.mDecryptor = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.mDecryptor.init(2, secretKeySpec0, new IvParameterSpec(AESObfuscator.IV));
            return;
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new RuntimeException("Invalid environment", generalSecurityException0);
        }
    }

    @Override  // com.google.android.vending.licensing.Obfuscator
    public String obfuscate(String s, String s1) {
    }

    @Override  // com.google.android.vending.licensing.Obfuscator
    public String unobfuscate(String s, String s1) throws ValidationException {
        if(s == null) {
            return null;
        }
        try {
            String s2 = new String(this.mDecryptor.doFinal(Base64.decode(s)), "UTF-8");
            if(s2.indexOf("com.android.vending.licensing.AESObfuscator-1|" + s1) == 0) {
                return s2.substring(46 + s1.length(), s2.length());
            }
            throw new ValidationException("Header not found (invalid data or key):" + s);
        }
        catch(Base64DecoderException base64DecoderException0) {
            throw new ValidationException(base64DecoderException0.getMessage() + ":" + s);
        }
        catch(IllegalBlockSizeException illegalBlockSizeException0) {
            throw new ValidationException(illegalBlockSizeException0.getMessage() + ":" + s);
        }
        catch(BadPaddingException badPaddingException0) {
            throw new ValidationException(badPaddingException0.getMessage() + ":" + s);
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("Invalid environment", unsupportedEncodingException0);
        }
    }
}

