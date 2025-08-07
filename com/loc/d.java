package com.loc;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption.AMapLocationMode;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import java.util.ArrayList;

public final class d {
    public final class a extends Handler {
        final d a;

        public a(Looper looper0) {
            super(looper0);
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }
    }

    static final class b extends HandlerThread {
        d a;

        public b(String s, d d0) {
        }

        @Override  // android.os.HandlerThread
        protected final void onLooperPrepared() {
        }

        @Override  // android.os.HandlerThread
        public final void run() {
            try {
                super.run();
            }
            catch(Throwable unused_ex) {
            }
        }
    }

    public final class c extends Handler {
        final d a;

        public c() {
        }

        public c(d d0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }
    }

    private boolean A;
    private volatile boolean B;
    private static boolean C;
    private boolean D;
    private static boolean E;
    private h F;
    private ServiceConnection G;
    AMapLocationClientOption a;
    public c b;
    g c;
    ArrayList d;
    boolean e;
    public boolean f;
    i g;
    Messenger h;
    Messenger i;
    Intent j;
    int k;
    b l;
    boolean m;
    AMapLocationMode n;
    Object o;
    er p;
    boolean q;
    e r;
    String s;
    AMapLocationQualityReport t;
    boolean u;
    boolean v;
    a w;
    String x;
    boolean y;
    private Context z;

    static {
    }

    public d(Context context0, Intent intent0) {
    }

    private a a(Looper looper0) {
        Object object0 = this.o;
        synchronized(object0) {
            this.w = new a(this, looper0);
            return this.w;
        }
    }

    private dw a(dr dr0) {
        if(this.a.isLocationCacheEnable()) {
            try {
                return dr0.g();
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "ALManager", "doFirstCacheLoc");
            }
        }
        return null;
    }

    private void a(int v) {
    }

    private void a(int v, Bundle bundle0) {
    }

    private void a(int v, Object object0, long v1) {
    }

    private void a(Intent intent0, boolean z) {
        if(this.z != null) {
            if(Build.VERSION.SDK_INT >= 26 && (z)) {
                if(!this.o()) {
                    Log.e("amapapi", "-------------调用后台定位服务，缺少权限：android.permission.FOREGROUND_SERVICE--------------");
                    return;
                }
                try {
                    this.z.getClass().getMethod("startForegroundService", Intent.class).invoke(this.z, intent0);
                }
                catch(Throwable unused_ex) {
                label_7:
                    this.z.startService(intent0);
                }
            }
            else {
                goto label_7;
            }
            this.y = true;
        }
    }

    private void a(Bundle bundle0) {
    }

    private void a(AMapLocation aMapLocation0, dq dq0) {
    }

    static void a(d d0) {
    }

    static void a(d d0, int v, long v1) {
    }

    static void a(d d0, int v, Bundle bundle0) {
    }

    static void a(d d0, Bundle bundle0) {
    }

    static void a(d d0, Message message0) {
    }

    static void a(d d0, AMapLocation aMapLocation0) {
    }

    static void a(d d0, AMapLocationListener aMapLocationListener0) {
    }

    private static void a(dr dr0, dw dw0) {
    }

    static boolean a(d d0, boolean z) {
    }

    public final void a(int v, Notification notification0) {
    }

    public final void a(WebView webView0) {
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption0) {
    }

    public final void a(AMapLocationListener aMapLocationListener0) {
    }

    public final void a(boolean z) {
    }

    public final boolean a() {
        return this.A;
    }

    private dw b(dr dr0) {
    }

    static void b(d d0) {
        d0.j();
    }

    static void b(d d0, Message message0) {
    }

    static void b(d d0, AMapLocationListener aMapLocationListener0) {
    }

    static boolean b(d d0, boolean z) {
        d0.D = z;
        return z;
    }

    static boolean b(boolean z) {
        d.E = z;
        return z;
    }

    public final void b() {
    }

    public final void b(AMapLocationListener aMapLocationListener0) {
    }

    static void c(d d0) {
    }

    static void c(d d0, Message message0) {
    }

    public final void c() {
        try {
            this.a(1004, null, 0L);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "ALManager", "stopLocation");
        }
    }

    static void d(d d0) {
    }

    static void d(d d0, Message message0) {
    }

    public final void d() {
    }

    static void e(d d0) {
    }

    public final AMapLocation e() {
    }

    static void f(d d0) {
    }

    public final void f() {
    }

    static void g(d d0) {
    }

    public final void g() {
    }

    static void h(d d0) {
    }

    final void h() {
    }

    private boolean i() {
    }

    private void j() {
    }

    private void k() {
    }

    private void l() {
    }

    private void m() {
    }

    private Intent n() {
    }

    private boolean o() {
    }

    final class com.loc.d.1 implements ServiceConnection {
        final d a;

        com.loc.d.1(d d0) {
        }

        @Override  // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
            try {
                this.a.h = new Messenger(iBinder0);
                d.a(this.a, true);
                this.a.q = true;
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "ALManager", "onServiceConnected");
            }
        }

        @Override  // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName0) {
        }
    }


    final class com.loc.d.2 {
        static final int[] a;

        static {
        }
    }

}

