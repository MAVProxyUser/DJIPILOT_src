package com.google.firebase.iid;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

final class zzay {
    final String zza;
    private static final long zzb;
    private final String zzc;
    private final long zzd;

    static {
    }

    private zzay(String s, String s1, long v) {
        this.zza = s;
        this.zzc = s1;
        this.zzd = v;
    }

    static zzay zza(String s) {
    }

    static String zza(zzay zzay0) {
        return zzay0 == null ? null : zzay0.zza;
    }

    static String zza(String s, String s1, long v) {
        try {
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("token", s);
            jSONObject0.put("appVersion", s1);
            jSONObject0.put("timestamp", v);
            return jSONObject0.toString();
        }
        catch(JSONException jSONException0) {
            Log.w("FirebaseInstanceId", "Failed to encode token: " + jSONException0);
            return null;
        }
    }

    final boolean zzb(String s) {
        return System.currentTimeMillis() > this.zzd + zzay.zzb || !s.equals(this.zzc);
    }
}

