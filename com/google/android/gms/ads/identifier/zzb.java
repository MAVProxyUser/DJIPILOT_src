package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

public final class zzb {
    private SharedPreferences zzs;

    public zzb(Context context0) {
    }

    public final boolean getBoolean(String s, boolean z) {
    }

    final float getFloat(String s, float f) {
        try {
            return this.zzs == null ? 0.0f : this.zzs.getFloat(s, 0.0f);
        }
        catch(Throwable throwable0) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", throwable0);
            return 0.0f;
        }
    }

    final String getString(String s, String s1) {
    }
}

