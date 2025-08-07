package com.amazonaws.internal.keyvaluestore;

import com.amazonaws.logging.Log;
import java.security.Key;

class KeyProvider23 implements KeyProvider {
    private static final String AES_KEY_ALGORITHM;
    private static final String ANDROID_KEY_STORE_NAME;
    static final String AWS_KEY_VALUE_STORE_VERSION_1_KEY_STORE_ALIAS_FOR_AES_SUFFIX;
    private static final int CIPHER_AES_GCM_NOPADDING_KEY_LENGTH_IN_BITS;
    private static final Log logger;

    static {
    }

    @Override  // com.amazonaws.internal.keyvaluestore.KeyProvider
    public void deleteKey(String s) {
    }

    @Override  // com.amazonaws.internal.keyvaluestore.KeyProvider
    public Key generateKey(String s) throws KeyNotGeneratedException {
    }

    @Override  // com.amazonaws.internal.keyvaluestore.KeyProvider
    public Key retrieveKey(String s) throws KeyNotFoundException {
    }
}

