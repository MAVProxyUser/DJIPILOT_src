package com.google.android.vending.licensing;

import android.content.Context;
import android.util.Log;
import java.util.Map;
import java.util.Vector;

public class APKExpansionPolicy implements Policy {
    private static final String DEFAULT_MAX_RETRIES;
    private static final String DEFAULT_RETRY_COUNT;
    private static final String DEFAULT_RETRY_UNTIL;
    private static final String DEFAULT_VALIDITY_TIMESTAMP;
    public static final int MAIN_FILE_URL_INDEX;
    private static final long MILLIS_PER_MINUTE;
    public static final int PATCH_FILE_URL_INDEX;
    private static final String PREFS_FILE;
    private static final String PREF_LAST_RESPONSE;
    private static final String PREF_MAX_RETRIES;
    private static final String PREF_RETRY_COUNT;
    private static final String PREF_RETRY_UNTIL;
    private static final String PREF_VALIDITY_TIMESTAMP;
    private static final String TAG;
    private Vector mExpansionFileNames;
    private Vector mExpansionFileSizes;
    private Vector mExpansionURLs;
    private int mLastResponse;
    private long mLastResponseTime;
    private long mMaxRetries;
    private PreferenceObfuscator mPreferences;
    private long mRetryCount;
    private long mRetryUntil;
    private long mValidityTimestamp;

    public APKExpansionPolicy(Context context0, Obfuscator obfuscator0) {
    }

    @Override  // com.google.android.vending.licensing.Policy
    public boolean allowAccess() {
    }

    private Map decodeExtras(String s) {
    }

    public String getExpansionFileName(int v) {
        return v >= this.mExpansionFileNames.size() ? null : ((String)this.mExpansionFileNames.elementAt(v));
    }

    public long getExpansionFileSize(int v) {
    }

    public String getExpansionURL(int v) {
        return v >= this.mExpansionURLs.size() ? null : ((String)this.mExpansionURLs.elementAt(v));
    }

    public int getExpansionURLCount() {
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
    }

    public void resetPolicy() {
    }

    public void setExpansionFileName(int v, String s) {
        if(v >= this.mExpansionFileNames.size()) {
            this.mExpansionFileNames.setSize(v + 1);
        }
        this.mExpansionFileNames.set(v, s);
    }

    public void setExpansionFileSize(int v, long v1) {
    }

    public void setExpansionURL(int v, String s) {
    }

    private void setLastResponse(int v) {
    }

    private void setMaxRetries(String s) {
        Long long0;
        try {
            long0 = Long.parseLong(s);
        }
        catch(NumberFormatException unused_ex) {
            Log.w("APKExpansionPolicy", "Licence retry count (GR) missing, grace period disabled");
            long0 = (long)0L;
            s = "0";
        }
        this.mMaxRetries = (long)long0;
        this.mPreferences.putString("maxRetries", s);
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
            Log.w("APKExpansionPolicy", "License validity timestamp (VT) missing, caching for a minute");
            long0 = (long)(System.currentTimeMillis() + 60000L);
            s = "1710882603915";
        }
        this.mValidityTimestamp = (long)long0;
        this.mPreferences.putString("validityTimestamp", s);
    }
}

