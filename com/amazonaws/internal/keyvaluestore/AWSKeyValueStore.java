package com.amazonaws.internal.keyvaluestore;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build.VERSION;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class AWSKeyValueStore {
    private static final int ANDROID_API_LEVEL_10;
    private static final int ANDROID_API_LEVEL_18;
    private static final int ANDROID_API_LEVEL_23;
    private static final int AWS_KEY_VALUE_STORE_VERSION;
    private static final String CHARSET_NAME;
    private static final String CIPHER_AES_GCM_NOPADDING;
    private static final int CIPHER_AES_GCM_NOPADDING_IV_LENGTH_IN_BYTES;
    private static final int CIPHER_AES_GCM_NOPADDING_TAG_LENGTH_LENGTH_IN_BITS;
    static final String SHARED_PREFERENCES_DATA_IDENTIFIER_SUFFIX;
    static final String SHARED_PREFERENCES_ENCRYPTION_KEY_NAMESPACE_SUFFIX;
    static final String SHARED_PREFERENCES_IV_SUFFIX;
    static final String SHARED_PREFERENCES_STORE_VERSION_SUFFIX;
    private int apiLevel;
    private Map cache;
    static Map cacheFactory;
    Context context;
    private boolean isPersistenceEnabled;
    KeyProvider keyProvider;
    private static final Log logger;
    private SecureRandom secureRandom;
    SharedPreferences sharedPreferencesForData;
    SharedPreferences sharedPreferencesForEncryptionMaterials;
    private final String sharedPreferencesName;

    static {
        AWSKeyValueStore.logger = LogFactory.getLog(AWSKeyValueStore.class);
        AWSKeyValueStore.cacheFactory = new HashMap();
    }

    public AWSKeyValueStore(Context context0, String s, boolean z) {
        this.secureRandom = new SecureRandom();
        this.cache = AWSKeyValueStore.getCacheForKey(s);
        this.sharedPreferencesName = s;
        this.apiLevel = Build.VERSION.SDK_INT;
        this.context = context0;
        this.setPersistenceEnabled(z);
    }

    public void clear() {
    }

    public boolean contains(String s) {
    }

    private String decrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, String s) {
    }

    private String encrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, String s) {
    }

    Key generateEncryptionKey(String s) {
    }

    private byte[] generateInitializationVector() {
    }

    public String get(String s) {
    }

    private AlgorithmParameterSpec getAlgorithmParameterSpecForIV(byte[] arr_b) {
    }

    private static Map getCacheForKey(String s) {
    }

    private String getDataKeyUsedInPersistentStore(String s) {
    }

    private String getEncryptionKeyAlias() {
    }

    private AlgorithmParameterSpec getInitializationVector(String s) throws Exception {
    }

    private void initKeyProviderBasedOnAPILevel() {
    }

    private void onMigrateFromNoEncryption() {
    }

    public void put(String s, String s1) {
    }

    public void remove(String s) {
    }

    private Key retrieveEncryptionKey(String s) {
    }

    public void setPersistenceEnabled(boolean z) {
        __monitor_enter(this);
        try {
            try {
                boolean z1 = this.isPersistenceEnabled;
                this.isPersistenceEnabled = z;
                if((z) && !z1) {
                    this.sharedPreferencesForData = this.context.getSharedPreferences(this.sharedPreferencesName, 0);
                    this.sharedPreferencesForEncryptionMaterials = this.context.getSharedPreferences(this.sharedPreferencesName + ".encryptionkey", 0);
                    this.initKeyProviderBasedOnAPILevel();
                    AWSKeyValueStore.logger.info("Detected Android API Level = " + this.apiLevel);
                    AWSKeyValueStore.logger.info("Creating the AWSKeyValueStore with key for sharedPreferencesForData = " + this.sharedPreferencesName);
                    this.onMigrateFromNoEncryption();
                }
                else if(!z) {
                    AWSKeyValueStore.logger.info("Persistence is disabled. Data will be accessed from memory.");
                }
                if(!z && (z1)) {
                    this.sharedPreferencesForData.edit().clear().apply();
                }
            }
            catch(Exception exception0) {
                AWSKeyValueStore.logger.error("Error in enabling persistence for " + this.sharedPreferencesName, exception0);
                goto label_24;
            label_21:
                __monitor_exit(this);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_21;
        }
    label_24:
        __monitor_exit(this);
    }
}

