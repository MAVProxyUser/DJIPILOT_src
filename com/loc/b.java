package com.loc;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

public final class b {
    aw a;

    public b(Context context0) {
    }

    private static String a(Context context0, String s, Map map0) {
        byte[] arr_b;
        eh eh0;
        try {
            HashMap hashMap0 = new HashMap(16);
            eh0 = new eh();
            hashMap0.clear();
            hashMap0.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap0.put("Connection", "Keep-Alive");
            hashMap0.put("User-Agent", "AMAP_Location_SDK_Android 4.9.0");
            String s1 = m.a();
            String s2 = m.a(context0, s1, u.b(map0));
            map0.put("ts", s1);
            map0.put("scode", s2);
            eh0.b(map0);
            eh0.a(hashMap0);
            eh0.a(s);
            eh0.a(s.a(context0));
            eh0.a(en.g);
            eh0.b(en.g);
        }
        catch(Throwable unused_ex) {
            return null;
        }
        try {
            if(et.k(context0)) {
                eh0.a(s.replace("http:", "https:"));
                arr_b = aw.a(eh0);
            }
            else {
                arr_b = aw.b(eh0);
            }
            return new String(arr_b, "utf-8");
        }
        catch(Throwable throwable0) {
        }
        try {
            en.a(throwable0, "GeoFenceNetManager", "post");
        }
        catch(Throwable unused_ex) {
        }
        return null;
    }

    public final String a(Context context0, String s, String s1) {
    }

    public final String a(Context context0, String s, String s1, String s2, String s3, String s4) {
    }

    public final String a(Context context0, String s, String s1, String s2, String s3, String s4, String s5, String s6) {
    }

    private static Map b(Context context0, String s, String s1, String s2, String s3, String s4, String s5, String s6) {
    }
}

