package com.amap.api.services.a;

import android.text.TextUtils;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Map;
import java.util.Vector;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

public class dc {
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
            this.a = new Vector();
            this.b = new c(null);
        }

        b(com.amap.api.services.a.dc.1 dc$10) {
        }

        public c a() {
            return this.b;
        }

        public c a(String s) {
        }

        public void b(String s) {
        }
    }

    static class c implements HostnameVerifier {
        private String a;
        private String b;

        private c() {
        }

        c(com.amap.api.services.a.dc.1 dc$10) {
        }

        public String a() {
        }

        public void a(String s) {
        }

        public void b(String s) {
        }

        @Override  // javax.net.ssl.HostnameVerifier
        public boolean verify(String s, SSLSession sSLSession0) {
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
    private com.amap.api.services.a.da.a k;

    dc(int v, int v1, Proxy proxy0, boolean z) {
    }

    dc(int v, int v1, Proxy proxy0, boolean z, com.amap.api.services.a.da.a da$a0) {
    }

    public static int a(int v, de de0) {
    }

    private dg a(a dc$a0, boolean z) throws bf, IOException {
    }

    private String a(int v, String s, Map map0) {
        return s;
    }

    private String a(String s, String s1, int v) {
        int v1;
        switch(v) {
            case 2: 
            case 4: {
                v1 = 1;
                break;
            }
            default: {
                v1 = 0;
            }
        }
        if(v1 != 0) {
            try {
                boolean z = TextUtils.isEmpty(s1);
                return z ? s : s1;
            }
            catch(Throwable unused_ex) {
                return s;
            }
        }
        return s;
    }

    private String a(String s, Map map0) {
    }

    static String a(Map map0) {
    }

    private void a() {
    }

    private void a(a dc$a0) {
        this.a(dc$a0, true, 0L, 0L);
    }

    private void a(a dc$a0, boolean z, long v, long v1) {
        boolean z3;
        boolean z2;
        CharSequence charSequence0;
        String s;
        boolean z1 = false;
        try {
            s = dc$a0.a.getURL().toString();
        }
        catch(Throwable unused_ex) {
            charSequence0 = null;
            z2 = false;
            z3 = false;
            goto label_15;
        }
        boolean z4 = dc$a0.b == 3;
        switch(dc$a0.b) {
            case 2: 
            case 4: {
                z1 = true;
            }
        }
        z3 = z1;
        charSequence0 = s;
        z2 = z4;
    label_15:
        if(TextUtils.isEmpty(charSequence0)) {
            return;
        }
        bh.a(((String)charSequence0), z3, z2, z, Math.max(0L, v1 - v));
    }

    private void a(Map map0, HttpURLConnection httpURLConnection0) {
        if(map0 != null) {
            for(Object object0: map0.keySet()) {
                httpURLConnection0.addRequestProperty(((String)object0), ((String)map0.get(((String)object0))));
            }
        }
        try {
            httpURLConnection0.addRequestProperty("csid", this.i);
        }
        catch(Throwable throwable0) {
            cc.a(throwable0, "ht", "adh");
        }
        httpURLConnection0.setConnectTimeout(this.a);
        httpURLConnection0.setReadTimeout(this.b);
    }

    public static boolean a(int v) {
    }

    a a(String s, String s1, boolean z, String s2, Map map0, boolean z1, int v) throws IOException {
    }

    dg a(String s, String s1, boolean z, String s2, Map map0, Map map1, boolean z1, int v) throws bf {
    }

    dg a(String s, String s1, boolean z, String s2, Map map0, byte[] arr_b, boolean z1, int v) throws bf {
        dg dg0;
        a dc$a0;
        HttpURLConnection httpURLConnection0 = null;
        try {
            dc$a0 = this.a(s, s1, z, s2, map0, true, v);
        }
        catch(ConnectException connectException0) {
            try {
                dc$a0 = null;
                goto label_38;
            }
            catch(Throwable throwable1) {
                goto label_70;
            }
        }
        catch(MalformedURLException malformedURLException0) {
            dc$a0 = null;
            goto label_42;
        }
        catch(UnknownHostException unknownHostException0) {
            dc$a0 = null;
            goto label_46;
        }
        catch(SocketException socketException0) {
            dc$a0 = null;
            goto label_50;
        }
        catch(SocketTimeoutException socketTimeoutException0) {
            dc$a0 = null;
            goto label_54;
        }
        catch(InterruptedIOException unused_ex) {
            dc$a0 = null;
            throw new bf("未知的错误");
        }
        catch(IOException iOException0) {
            dc$a0 = null;
            goto label_59;
        }
        catch(bf bf0) {
            dc$a0 = null;
            goto label_63;
        }
        catch(Throwable throwable0) {
            dc$a0 = null;
            goto label_67;
        }
        try {
            httpURLConnection0 = dc$a0.a;
            if(arr_b != null && arr_b.length > 0) {
                DataOutputStream dataOutputStream0 = new DataOutputStream(httpURLConnection0.getOutputStream());
                dataOutputStream0.write(arr_b);
                dataOutputStream0.close();
            }
            dg0 = this.a(dc$a0, z1);
            goto label_81;
        }
        catch(ConnectException connectException0) {
        }
        catch(MalformedURLException malformedURLException0) {
            goto label_42;
        }
        catch(UnknownHostException unknownHostException0) {
            goto label_46;
        }
        catch(SocketException socketException0) {
            goto label_50;
        }
        catch(SocketTimeoutException socketTimeoutException0) {
            goto label_54;
        }
        catch(InterruptedIOException unused_ex) {
            throw new bf("未知的错误");
        }
        catch(IOException iOException0) {
            goto label_59;
        }
        catch(bf bf0) {
            goto label_63;
        }
        catch(Throwable throwable0) {
            goto label_67;
        }
        try {
        label_38:
            connectException0.printStackTrace();
            throw new bf("http连接失败 - ConnectionException");
        label_42:
            malformedURLException0.printStackTrace();
            throw new bf("url异常 - MalformedURLException");
        label_46:
            unknownHostException0.printStackTrace();
            throw new bf("未知主机 - UnKnowHostException");
        label_50:
            socketException0.printStackTrace();
            throw new bf("socket 连接异常 - SocketException");
        label_54:
            socketTimeoutException0.printStackTrace();
            throw new bf("socket 连接超时 - SocketTimeoutException");
        label_59:
            iOException0.printStackTrace();
            throw new bf("IO 操作异常 - IOException");
        label_63:
            cc.a(bf0, "ht", "mPt");
            throw bf0;
        label_67:
            cc.a(throwable0, "ht", "mPt");
            throw new bf("未知的错误");
        }
        catch(Throwable throwable1) {
            try {
            label_70:
                bh.a(v);
                this.a(dc$a0);
            }
            catch(Throwable unused_ex) {
            }
            if(httpURLConnection0 != null) {
                try {
                    httpURLConnection0.disconnect();
                    throw throwable1;
                }
                catch(Throwable throwable2) {
                }
                cc.a(throwable2, "ht", "mPt");
            }
            throw throwable1;
        }
    label_81:
        if(httpURLConnection0 != null) {
            try {
                httpURLConnection0.disconnect();
                return dg0;
            }
            catch(Throwable throwable3) {
            }
            cc.a(throwable3, "ht", "mPt");
            return dg0;
        }
        return dg0;
    }

    public static int b(int v) {
    }

    private void c(int v) {
    }

    class com.amap.api.services.a.dc.1 {
    }

}

