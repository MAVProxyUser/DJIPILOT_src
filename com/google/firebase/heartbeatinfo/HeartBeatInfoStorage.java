package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;

class HeartBeatInfoStorage {
    private static final String GLOBAL;
    private static HeartBeatInfoStorage instance;
    private static final String preferencesName;
    private final SharedPreferences sharedPreferences;

    static {
    }

    private HeartBeatInfoStorage(Context context0) {
    }

    HeartBeatInfoStorage(SharedPreferences sharedPreferences0) {
    }

    static HeartBeatInfoStorage getInstance(Context context0) {
    }

    boolean shouldSendGlobalHeartBeat(long v) {
    }

    boolean shouldSendSdkHeartBeat(String s, long v) {
        synchronized(this) {
            if(this.sharedPreferences.contains(s)) {
                if(v - this.sharedPreferences.getLong(s, -1L) < 86400000L) {
                    return false;
                }
                this.sharedPreferences.edit().putLong(s, v).apply();
                return true;
            }
            goto label_8;
        }
        return true;
        try {
        label_8:
            this.sharedPreferences.edit().putLong(s, v).apply();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return true;
    }
}

