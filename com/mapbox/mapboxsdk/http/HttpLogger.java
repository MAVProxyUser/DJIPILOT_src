package com.mapbox.mapboxsdk.http;

import com.mapbox.mapboxsdk.log.Logger;

public class HttpLogger {
    private static final String TAG;
    public static boolean ibc;
    public static boolean ibd;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1) {
    }

    public static void log(int v, String s) {
        if(HttpLogger.ibd) {
            Logger.log(v, "Mbgl-HttpRequest", s);
        }
    }
}

