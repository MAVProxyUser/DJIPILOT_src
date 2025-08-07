package com.loc;

import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URLEncoder;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Vector;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

public final class ay {
    public static final class a {
        public HttpURLConnection a;
        public int b;

        public a(HttpURLConnection httpURLConnection0, int v) {
        }
    }

    static final class b {
        private Vector a;
        private volatile c b;

        private b() {
        }

        b(byte b) {
        }

        public final c a() {
        }

        public final c a(String s) {
        }

        public final void b(String s) {
            if(TextUtils.isEmpty(s)) {
                return;
            }
            this.b.a(s);
        }
    }

    static final class c implements HostnameVerifier {
        private String a;
        private String b;

        private c() {
        }

        c(byte b) {
        }

        public final String a() {
            return this.b;
        }

        public final void a(String s) {
        }

        public final void b(String s) {
        }

        @Override  // javax.net.ssl.HostnameVerifier
        public final boolean verify(String s, SSLSession sSLSession0) {
        }
    }

    private int a;
    private int b;
    private boolean c;
    private SSLContext d;
    private Proxy e;
    private volatile boolean f;
    private long g;
    private long h;
    private String i;
    private b j;
    private com.loc.aw.a k;

    ay(int v, int v1, Proxy proxy0, boolean z) {
    }

    private ay(int v, int v1, Proxy proxy0, boolean z, byte b) {
    }

    public static int a(az az0) {
    }

    private ba a(a ay$a0) throws j, IOException {
    }

    private static String a(String s, String s1, int v) {
    }

    static String a(Map map0) {
        if(map0 != null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            for(Object object0: map0.entrySet()) {
                String s = (String)((Map.Entry)object0).getKey();
                String s1 = (String)((Map.Entry)object0).getValue();
                if(s1 == null) {
                    s1 = "";
                }
                if(stringBuilder0.length() > 0) {
                    stringBuilder0.append("&");
                }
                stringBuilder0.append(URLEncoder.encode(s));
                stringBuilder0.append("=");
                stringBuilder0.append(URLEncoder.encode(s1));
            }
            return stringBuilder0.toString();
        }
        return null;
    }

    private void a(Map map0, HttpURLConnection httpURLConnection0) {
    }

    public static boolean a(int v) {
    }

    final ba a(String s, String s1, boolean z, String s2, Map map0, byte[] arr_b, int v) throws j {
    }
}

