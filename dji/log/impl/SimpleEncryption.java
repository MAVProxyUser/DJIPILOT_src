package dji.log.impl;

import android.util.Base64;
import dji.log.IEncryption;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class SimpleEncryption implements IEncryption {
    static final String ALGORITHM;
    static final String CHARSET_NAME;
    static final String HEX_STR;
    static final int ITERATION_COUNT;
    static final String IV_PARAMETER;
    private SecretKey KEY;
    static final String KEY_ALGORITHM;
    static final int KEY_LENGTH;
    private final String KEY_STR;
    static final String SALT;
    static final String TRANSFORMATION;

    public static String binaryToHexString(byte[] arr_b) {
    }

    private boolean check() {
        if(this.KEY == null) {
            try {
                this.KEY = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(this.KEY_STR.toCharArray(), new byte[]{-56, 87, 10, -55, (byte)0x8C, -58, 21, -86, 106, 107, -105, -77, -14, 15, 27, 65}, 1000, 0x80)).getEncoded(), "AES");
                return true;
            }
            catch(NoSuchAlgorithmException | InvalidKeySpecException invalidKeySpecException0) {
                invalidKeySpecException0.printStackTrace();
                return false;
            }
        }
        return true;
    }

    @Override  // dji.log.IEncryption
    public String decrypt(String s) throws Exception {
        if(this.check()) {
            Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher0.init(2, this.KEY, new IvParameterSpec(new byte[]{-99, 108, 92, -85, 91, 2, (byte)0x81, 37, 90, 34, 45, 28, (byte)0x86, 29, -33, -33}));
            return new String(cipher0.doFinal(Base64.decode(s.getBytes("UTF-8"), 2)), "UTF-8");
        }
        return s;
    }

    @Override  // dji.log.IEncryption
    public String encrypt(String s) throws Exception {
    }

    // String Decryptor: 2 succeeded, 0 failed
    public static byte[] hexStringToBinary(String s) {
    }
}

