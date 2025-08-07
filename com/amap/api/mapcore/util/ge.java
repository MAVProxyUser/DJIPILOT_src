package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

public class ge {
    public static int a;
    public static String b;
    private static gm c;
    private static String d;
    private static String e;

    static {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private static String a() {
    }

    private static Map a(Context context0) {
    }

    @Deprecated
    public static boolean a(Context context0, gm gm0) {
        boolean z;
        Class class0 = ge.class;
        synchronized(class0) {
            z = ge.a(context0, gm0, false);
        }
        return z;
    }

    private static boolean a(Context context0, gm gm0, boolean z) {
        ge.c = gm0;
        try {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap0.put("Accept-Encoding", "gzip");
            hashMap0.put("Connection", "Keep-Alive");
            hashMap0.put("User-Agent", ge.c.d());
            hashMap0.put("X-INFO", gf.b(context0));
            hashMap0.put("logversion", "2.1");
            hashMap0.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", ge.c.b(), ge.c.a()));
            id id0 = id.a();
            go go0 = new go();
            go0.setProxy(gl.a(context0));
            go0.a(hashMap0);
            go0.b(ge.a(context0));
            go0.a("http://apiinit.amap.com/v3/log/init");
            return ge.a(id0.b(go0));
        }
        catch(Throwable throwable0) {
            ha.a(throwable0, "Auth", "getAuth");
            return true;
        }
    }

    private static boolean a(byte[] arr_b) {
    }
}

