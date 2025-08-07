package com.amap.api.mapcore.util;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Vector;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

public class ig {
    public static class a {
        public HttpURLConnection a;
        public int b;

        public a(HttpURLConnection httpURLConnection0, int v) {
        }
    }

    static class b {
        private Vector a;
        private volatile c b;

        private b() {
        }

        b(com.amap.api.mapcore.util.ig.1 ig$10) {
        }

        public c a() {
        }

        public c a(String s) {
        }

        public void b(String s) {
            if(TextUtils.isEmpty(s)) {
                return;
            }
            this.b.a(s);
        }
    }

    static class c implements HostnameVerifier {
        private String a;
        private String b;

        private c() {
        }

        c(com.amap.api.mapcore.util.ig.1 ig$10) {
        }

        public String a() {
        }

        public void a(String s) {
        }

        public void b(String s) {
        }

        @Override  // javax.net.ssl.HostnameVerifier
        public boolean verify(String s, SSLSession sSLSession0) {
            HostnameVerifier hostnameVerifier0 = HttpsURLConnection.getDefaultHostnameVerifier();
            if(!TextUtils.isEmpty(this.a)) {
                return this.a.equals(s);
            }
            return TextUtils.isEmpty(this.b) ? hostnameVerifier0.verify(s, sSLSession0) : hostnameVerifier0.verify(this.b, sSLSession0);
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
    private com.amap.api.mapcore.util.id.a k;

    ig(int v, int v1, Proxy proxy0, boolean z) {
    }

    ig(int v, int v1, Proxy proxy0, boolean z, com.amap.api.mapcore.util.id.a id$a0) {
    }

    public static int a(int v, ii ii0) {
    }

    private ik a(a ig$a0, boolean z) throws gb, IOException {
    }

    private String a(int v, String s, Map map0) {
    }

    private String a(String s, String s1, int v) {
    }

    private String a(String s, Map map0) {
    }

    private String a(HttpURLConnection httpURLConnection0) {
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

    private void a(a ig$a0) {
    }

    private void a(a ig$a0, boolean z, long v, long v1) {
    }

    private void a(Map map0, HttpURLConnection httpURLConnection0) {
    }

    public static boolean a(int v) {
    }

    a a(String s, String s1, boolean z, String s2, Map map0, boolean z1, int v) throws IOException {
    }

    ik a(String s, String s1, boolean z, String s2, Map map0, byte[] arr_b, boolean z1, int v) throws gb {
    }

    Map a(String s, String s1, boolean z, String s2, Map map0, Map map1, boolean z1, int v) throws gb {
        Map map2;
        long v2;
        a ig$a0;
        String s4;
        String s3;
        int v1 = 1;
        HttpURLConnection httpURLConnection0 = null;
        try {
            s3 = this.a(s, map1);
            s4 = this.a(s1, map1);
        }
        catch(ConnectException unused_ex) {
            try {
                ig$a0 = null;
                v1 = 0;
                throw new gb("http连接失败 - ConnectionException");
            }
            catch(Throwable throwable1) {
                goto label_106;
            }
        }
        catch(MalformedURLException unused_ex) {
            ig$a0 = null;
            v1 = 0;
            throw new gb("url异常 - MalformedURLException");
        }
        catch(UnknownHostException unused_ex) {
            ig$a0 = null;
            v1 = 0;
            throw new gb("未知主机 - UnKnowHostException");
        }
        catch(SocketException unused_ex) {
            ig$a0 = null;
            v1 = 0;
            throw new gb("socket 连接异常 - SocketException");
        }
        catch(SocketTimeoutException unused_ex) {
            ig$a0 = null;
            v1 = 0;
            throw new gb("socket 连接超时 - SocketTimeoutException");
        }
        catch(InterruptedIOException unused_ex) {
            ig$a0 = null;
            v1 = 0;
            throw new gb("未知的错误");
        }
        catch(IOException unused_ex) {
            ig$a0 = null;
            v1 = 0;
            throw new gb("IO 操作异常 - IOException");
        }
        catch(gb gb0) {
            ig$a0 = null;
            v1 = 0;
            throw gb0;
        }
        catch(Throwable throwable0) {
            ig$a0 = null;
            v1 = 0;
            goto label_103;
        }
        try {
            v2 = System.currentTimeMillis();
            ig$a0 = this.a(s3, s4, z, s2, map0, false, v);
            goto label_48;
        }
        catch(ConnectException unused_ex) {
        }
        catch(MalformedURLException unused_ex) {
            ig$a0 = null;
            throw new gb("url异常 - MalformedURLException");
        }
        catch(UnknownHostException unused_ex) {
            ig$a0 = null;
            throw new gb("未知主机 - UnKnowHostException");
        }
        catch(SocketException unused_ex) {
            ig$a0 = null;
            throw new gb("socket 连接异常 - SocketException");
        }
        catch(SocketTimeoutException unused_ex) {
            ig$a0 = null;
            throw new gb("socket 连接超时 - SocketTimeoutException");
        }
        catch(InterruptedIOException unused_ex) {
            ig$a0 = null;
            throw new gb("未知的错误");
        }
        catch(IOException unused_ex) {
            ig$a0 = null;
            throw new gb("IO 操作异常 - IOException");
        }
        catch(gb gb0) {
            ig$a0 = null;
            throw gb0;
        }
        catch(Throwable throwable0) {
            ig$a0 = null;
            goto label_103;
        }
        ig$a0 = null;
        throw new gb("http连接失败 - ConnectionException");
        try {
        label_48:
            httpURLConnection0 = ig$a0.a;
            if(httpURLConnection0.getResponseCode() < 400) {
                goto label_50;
            }
            throw new gb("http读取header失败");
        }
        catch(ConnectException unused_ex) {
            throw new gb("http连接失败 - ConnectionException");
        }
        catch(MalformedURLException unused_ex) {
            throw new gb("url异常 - MalformedURLException");
        }
        catch(UnknownHostException unused_ex) {
            throw new gb("未知主机 - UnKnowHostException");
        }
        catch(SocketException unused_ex) {
            throw new gb("socket 连接异常 - SocketException");
        }
        catch(SocketTimeoutException unused_ex) {
            throw new gb("socket 连接超时 - SocketTimeoutException");
        }
        catch(InterruptedIOException unused_ex) {
            throw new gb("未知的错误");
        }
        catch(IOException unused_ex) {
            throw new gb("IO 操作异常 - IOException");
        }
        catch(gb gb0) {
            throw gb0;
        }
        catch(Throwable throwable0) {
            goto label_103;
        }
        try {
        label_50:
            this.a(ig$a0, false, v2, System.currentTimeMillis());
            map2 = new HashMap();
            int v3 = 0;
            while(true) {
                if(v3 >= 50) {
                    goto label_82;
                }
                String s5 = httpURLConnection0.getHeaderFieldKey(v3);
                if(s5 == null) {
                    goto label_82;
                }
                map2.put(s5.toLowerCase(), httpURLConnection0.getHeaderField(s5));
                ++v3;
            }
        }
        catch(ConnectException unused_ex) {
        }
        catch(MalformedURLException unused_ex) {
            v1 = 0;
            throw new gb("url异常 - MalformedURLException");
        }
        catch(UnknownHostException unused_ex) {
            v1 = 0;
            throw new gb("未知主机 - UnKnowHostException");
        }
        catch(SocketException unused_ex) {
            v1 = 0;
            throw new gb("socket 连接异常 - SocketException");
        }
        catch(SocketTimeoutException unused_ex) {
            v1 = 0;
            throw new gb("socket 连接超时 - SocketTimeoutException");
        }
        catch(InterruptedIOException unused_ex) {
            v1 = 0;
            throw new gb("未知的错误");
        }
        catch(IOException unused_ex) {
            v1 = 0;
            throw new gb("IO 操作异常 - IOException");
        }
        catch(gb gb0) {
            v1 = 0;
            throw gb0;
        }
        catch(Throwable throwable0) {
            v1 = 0;
            goto label_103;
        }
        try {
            v1 = 0;
            throw new gb("http连接失败 - ConnectionException");
        }
        catch(Throwable throwable1) {
            goto label_106;
        }
        v1 = 0;
        goto label_103;
    label_82:
        if(httpURLConnection0 != null) {
            try {
                httpURLConnection0.disconnect();
                return map2;
            }
            catch(Throwable throwable2) {
            }
            ha.a(throwable2, "hth", "mgr");
            return map2;
        }
        return map2;
        try {
            throw new gb("http读取header失败");
        }
        catch(ConnectException unused_ex) {
        }
        catch(MalformedURLException unused_ex) {
            throw new gb("url异常 - MalformedURLException");
        }
        catch(UnknownHostException unused_ex) {
            throw new gb("未知主机 - UnKnowHostException");
        }
        catch(SocketException unused_ex) {
            throw new gb("socket 连接异常 - SocketException");
        }
        catch(SocketTimeoutException unused_ex) {
            throw new gb("socket 连接超时 - SocketTimeoutException");
        }
        catch(InterruptedIOException unused_ex) {
            throw new gb("未知的错误");
        }
        catch(IOException unused_ex) {
            throw new gb("IO 操作异常 - IOException");
        }
        catch(gb gb0) {
            throw gb0;
        }
        catch(Throwable throwable0) {
            goto label_103;
        }
        try {
            throw new gb("http连接失败 - ConnectionException");
        label_103:
            throwable0.printStackTrace();
            throw new gb("未知的错误");
        }
        catch(Throwable throwable1) {
        }
    label_106:
        if(v1 != 0) {
            try {
                this.a(ig$a0);
                this.b(ig$a0);
            }
            catch(Throwable unused_ex) {
            }
        }
        if(httpURLConnection0 != null) {
            try {
                httpURLConnection0.disconnect();
                throw throwable1;
            }
            catch(Throwable throwable3) {
            }
            ha.a(throwable3, "hth", "mgr");
        }
        throw throwable1;
    }

    void a() {
    }

    void a(long v) {
        this.h = v;
    }

    void a(String s, String s1, boolean z, String s2, Map map0, Map map1, byte[] arr_b, com.amap.api.mapcore.util.if.a if$a0, int v) {
    }

    public static int b(int v) {
    }

    private void b() {
    }

    private void b(a ig$a0) {
    }

    ik b(String s, String s1, boolean z, String s2, Map map0, Map map1, boolean z1, int v) throws gb {
    }

    void b(long v) {
    }

    private void c(int v) {
    }

    class com.amap.api.mapcore.util.ig.1 {
    }

}

