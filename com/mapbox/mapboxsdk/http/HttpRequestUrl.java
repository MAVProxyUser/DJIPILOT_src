package com.mapbox.mapboxsdk.http;

public class HttpRequestUrl {
    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, boolean z) {
        if(HttpRequestUrl.pS(s)) {
            s1 = v == 0 ? s1 + "?" : s1 + "&";
            return z ? s1 + "offline=true" : s1;
        }
        return s1;
    }

    private static boolean pS(String s) {
        return (s.equals("mapbox.com")) || (s.endsWith(".mapbox.com")) || (s.equals("mapbox.cn")) || (s.endsWith(".mapbox.cn"));
    }
}

