package com.amap.api.mapcore.util;

import android.content.Context;
import android.net.Proxy;
import java.net.URI;

public class gl {
    private static String a() {
        try {
            String s = Proxy.getDefaultHost();
            return s == null ? "null" : s;
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "pu", "gdh");
            return "null";
        }
    }

    public static String a(String s) {
        return gn.c(s);
    }

    public static java.net.Proxy a(Context context0) {
    }

    private static java.net.Proxy a(Context context0, URI uRI0) {
    }

    private static boolean a(String s, int v) {
    }

    private static int b() {
    }

    private static java.net.Proxy b(Context context0) {
    }

    private static boolean c(Context context0) {
        return gg.r(context0) == 0;
    }
}

