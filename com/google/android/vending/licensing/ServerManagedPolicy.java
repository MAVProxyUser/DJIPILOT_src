package com.google.android.vending.licensing;

import android.content.Context;
import android.util.Log;
import java.util.Map;

public class ServerManagedPolicy implements Policy {
    private static final String DEFAULT_MAX_RETRIES;
    private static final String DEFAULT_RETRY_COUNT;
    private static final String DEFAULT_RETRY_UNTIL;
    private static final String DEFAULT_VALIDITY_TIMESTAMP;
    private static final long MILLIS_PER_MINUTE;
    private static final String PREFS_FILE;
    private static final String PREF_LAST_RESPONSE;
    private static final String PREF_MAX_RETRIES;
    private static final String PREF_RETRY_COUNT;
    private static final String PREF_RETRY_UNTIL;
    private static final String PREF_VALIDITY_TIMESTAMP;
    private static final String TAG;
    private int mLastResponse;
    private long mLastResponseTime;
    private long mMaxRetries;
    private PreferenceObfuscator mPreferences;
    private long mRetryCount;
    private long mRetryUntil;
    private long mValidityTimestamp;

    public ServerManagedPolicy(Context context0, Obfuscator obfuscator0) {
    }

    @Override  // com.google.android.vending.licensing.Policy
    public boolean allowAccess() {
    }

    private Map decodeExtras(String s) {
    }

    public long getMaxRetries() {
    }

    public long getRetryCount() {
    }

    public long getRetryUntil() {
        return this.mRetryUntil;
    }

    public long getValidityTimestamp() {
    }

    @Override  // com.google.android.vending.licensing.Policy
    public void processServerResponse(int v, ResponseData responseData0) {
        if(v == 291) {
            this.setRetryCount(this.mRetryCount + 1L);
        }
        else {
            this.setRetryCount(0L);
        }
        switch(v) {
            case 0x100: {
                Map map0 = this.decodeExtras(responseData0.extra);
                this.mLastResponse = 0x100;
                this.setValidityTimestamp(((String)map0.get("VT")));
                this.setRetryUntil(((String)map0.get("GT")));
                this.setMaxRetries(((String)map0.get("GR")));
                this.setLastResponse(v);
                this.mPreferences.commit();
                return;
            }
            case 561: {
                this.setValidityTimestamp("0");
                this.setRetryUntil("0");
                this.setMaxRetries("0");
                this.setLastResponse(v);
                this.mPreferences.commit();
                return;
            }
            default: {
                this.setLastResponse(v);
                this.mPreferences.commit();
                return;
            }
        }
    }

    private void setLastResponse(int v) {
    }

    private void setMaxRetries(String s) {
    }

    private void setRetryCount(long v) {
    }

    private void setRetryUntil(String s) {
    }

    private void setValidityTimestamp(String s) {
        Long long0;
        try {
            long0 = Long.parseLong(s);
        }
        catch(NumberFormatException unused_ex) {
            Log.w("ServerManagedPolicy", "License validity timestamp (VT) missing, caching for a minute");
            long0 = (long)(System.currentTimeMillis() + 60000L);
            s = Long.toString(long0.longValue());
        }
        this.mValidityTimestamp = (long)long0;
        this.mPreferences.putString("validityTimestamp", s);
    }
}

