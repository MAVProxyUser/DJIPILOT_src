package com.amazonaws.internal.keyvaluestore;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazonaws.logging.Log;
import com.amazonaws.util.Base64;
import java.security.Key;
import java.security.KeyStore.PrivateKeyEntry;
import java.security.KeyStore;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class KeyProvider18 implements KeyProvider {
    static final String ANDROID_KEY_STORE_NAME;
    static final String AWS_KEY_VALUE_STORE_VERSION_1_KEY_STORE_ALIAS_FOR_RSA_SUFFIX;
    static final int CIPHER_AES_GCM_NOPADDING_KEY_LENGTH_IN_BITS;
    static final String CIPHER_PROVIDER_NAME_FOR_RSA;
    static final String CIPHER_RSA_MODE;
    static final String ENCRYPTED_AES_KEY;
    static final String KEY_ALGORITHM_AES;
    static final String KEY_ALGORITHM_RSA;
    private Context context;
    private static final Log logger;
    private SecureRandom secureRandom;
    private SharedPreferences sharedPreferences;

    static {
    }

    KeyProvider18(Context context0, SharedPreferences sharedPreferences0) {
    }

    @Override  // com.amazonaws.internal.keyvaluestore.KeyProvider
    public void deleteKey(String s) {
    }

    @Override  // com.amazonaws.internal.keyvaluestore.KeyProvider
    public Key generateKey(String s) throws KeyNotGeneratedException {
    }

    @Override  // com.amazonaws.internal.keyvaluestore.KeyProvider
    public Key retrieveKey(String s) throws KeyNotFoundException {
        Key key0;
        __monitor_enter(this);
        try {
            KeyStore keyStore0 = KeyStore.getInstance("AndroidKeyStore");
            keyStore0.load(null);
            if(!keyStore0.containsAlias(s)) {
                throw new KeyNotFoundException("The RSA Key identified by the alias: " + s + " cannot be found in " + "AndroidKeyStore");
            }
            if(!this.sharedPreferences.contains("AesGcmNoPadding18-encrypted-encryption-key")) {
                throw new KeyNotFoundException("SharedPreferences does not have the key for keyAlias: AesGcmNoPadding18-encrypted-encryption-key");
            }
            KeyProvider18.logger.debug("Loading the encryption key from SharedPreferences");
            String s1 = this.sharedPreferences.getString("AesGcmNoPadding18-encrypted-encryption-key", null);
            if(s1 == null) {
                throw new KeyNotFoundException("Unable to retrieve the encrypted AES Key identified by AesGcmNoPadding18-encrypted-encryption-key from the SharedPreferences.");
            }
            byte[] arr_b = Base64.decode(s1);
            if(arr_b == null || arr_b.length == 0) {
                throw new KeyNotFoundException("Unable to Base64 decode the encrypted AES key identified by: AesGcmNoPadding18-encrypted-encryption-key");
            }
            byte[] arr_b1 = this.rsaDecrypt(s, arr_b);
            if(arr_b1 == null || arr_b1.length == 0) {
                throw new KeyNotFoundException("Unable to RSA decrypt the encrypted AES key identified by: AesGcmNoPadding18-encrypted-encryption-key using the RSA key identified by keyAlias: " + s);
            }
            key0 = new SecretKeySpec(arr_b1, "AES");
        }
        catch(Exception exception0) {
            throw new KeyNotFoundException("Error occurred while accessing AndroidKeyStore to retrieve the key for keyAlias: " + s, exception0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return key0;
    }

    private byte[] rsaDecrypt(String s, byte[] arr_b) {
        try {
            KeyStore keyStore0 = KeyStore.getInstance("AndroidKeyStore");
            keyStore0.load(null);
            KeyStore.PrivateKeyEntry keyStore$PrivateKeyEntry0 = (KeyStore.PrivateKeyEntry)keyStore0.getEntry(s, null);
            Cipher cipher0 = Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidOpenSSL");
            cipher0.init(2, keyStore$PrivateKeyEntry0.getPrivateKey());
            return cipher0.doFinal(arr_b);
        }
        catch(Exception exception0) {
            KeyProvider18.logger.error("Exception occurred while decrypting the encrypted AES key. ", exception0);
            return null;
        }
    }

    private byte[] rsaEncrypt(String s, byte[] arr_b) {
    }
}

