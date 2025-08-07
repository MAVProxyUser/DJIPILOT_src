package com.google.firebase.installations.local;

import android.content.SharedPreferences;
import com.google.firebase.FirebaseApp;
import java.security.PublicKey;

public class IidStore {
    private static final String[] ALLOWABLE_SCOPES;
    private static final String IID_SHARED_PREFS_NAME;
    private static final String JSON_ENCODED_PREFIX;
    private static final String JSON_TOKEN_KEY;
    private static final String STORE_KEY_ID;
    private static final String STORE_KEY_PUB;
    private static final String STORE_KEY_SEPARATOR;
    private static final String STORE_KEY_TOKEN;
    private final String defaultSenderId;
    private final SharedPreferences iidPrefs;

    static {
    }

    public IidStore(SharedPreferences sharedPreferences0, String s) {
    }

    public IidStore(FirebaseApp firebaseApp0) {
        this.iidPrefs = firebaseApp0.getApplicationContext().getSharedPreferences("com.google.android.gms.appid", 0);
        this.defaultSenderId = IidStore.getDefaultSenderId(firebaseApp0);
    }

    private String createTokenKey(String s, String s1) {
    }

    private static String getDefaultSenderId(FirebaseApp firebaseApp0) {
    }

    private static String getIdFromPublicKey(PublicKey publicKey0) {
    }

    private String parseIidTokenFromJson(String s) {
    }

    private PublicKey parseKey(String s) {
    }

    public String readIid() {
    }

    private String readInstanceIdFromLocalStorage() {
    }

    private String readPublicKeyFromLocalStorageAndCalculateInstanceId() {
        SharedPreferences sharedPreferences0 = this.iidPrefs;
        synchronized(sharedPreferences0) {
            String s = this.iidPrefs.getString("|S||P|", null);
            if(s == null) {
                return null;
            }
            PublicKey publicKey0 = this.parseKey(s);
            return publicKey0 == null ? null : IidStore.getIdFromPublicKey(publicKey0);
        }
    }

    public String readToken() {
    }
}

