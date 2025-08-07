package com.amazonaws.internal.keyvaluestore;

import android.content.SharedPreferences;
import com.amazonaws.logging.Log;
import com.amazonaws.util.Base64;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

class KeyProvider10 implements KeyProvider {
    private static final String AES_KEY_ALGORITHM;
    private static final int CIPHER_AES_GCM_NOPADDING_KEY_LENGTH_IN_BITS;
    static final String KEY_ALIAS;
    private static final Log logger;
    private SharedPreferences sharedPreferences;

    static {
    }

    KeyProvider10(SharedPreferences sharedPreferences0) {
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
            if(!this.sharedPreferences.contains(s)) {
                throw new KeyNotFoundException("SharedPreferences does not have the key for keyAlias: " + s);
            }
            KeyProvider10.logger.debug("Loading the encryption key from SharedPreferences");
            String s1 = this.sharedPreferences.getString(s, null);
            if(s1 == null) {
                throw new KeyNotFoundException("SharedPreferences does not have the key for keyAlias: " + s);
            }
            byte[] arr_b = Base64.decode(s1);
            if(arr_b == null || arr_b.length == 0) {
                throw new KeyNotFoundException("Error in Base64 decoding the AES encryption key identified by the keyAlias: " + s);
            }
            key0 = new SecretKeySpec(arr_b, "AES");
        }
        catch(Exception exception0) {
            throw new KeyNotFoundException("Error occurred while retrieving key for keyAlias: " + s, exception0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return key0;
    }
}

