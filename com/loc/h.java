package com.loc;

import android.content.Context;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;

public final class h {
    final class a implements AMapLocationListener {
        final h a;

        a(h h0) {
        }

        @Override  // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation0) {
        }
    }

    Object a;
    AMapLocationClientOption b;
    a c;
    private Context d;
    private AMapLocationClient e;
    private WebView f;
    private String g;
    private volatile boolean h;

    public h(Context context0, WebView webView0) {
    }

    static String a(AMapLocation aMapLocation0) {
        return h.b(aMapLocation0);
    }

    static String a(h h0) {
        return h0.g;
    }

    static void a(h h0, String s) {
    }

    public final void a() {
    }

    static WebView b(h h0) {
        return h0.f;
    }

    private static String b(AMapLocation aMapLocation0) {
    }

    public final void b() {
        Object object0 = this.a;
        synchronized(object0) {
            this.h = false;
            if(this.e != null) {
                this.e.unRegisterLocationListener(this.c);
                this.e.stopLocation();
                this.e.onDestroy();
                this.e = null;
            }
            this.b = null;
            return;
        }
    }

    static boolean c(h h0) {
    }

    public final void getLocation(String s) {
    }

    public final void stopLocation() {
    }

    final class com.loc.h.1 implements ValueCallback {
        final h a;

        com.loc.h.1(h h0) {
        }

        @Override  // android.webkit.ValueCallback
        public final void onReceiveValue(Object object0) {
        }
    }


    final class com.loc.h.2 implements Runnable {
        final String a;
        final h b;

        com.loc.h.2(String s) {
            h.this = h0;
            this.a = s;
            super();
        }

        @Override
        public final void run() {
        }
    }

}

