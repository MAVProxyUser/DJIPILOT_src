package com.loc;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;

public final class e {
    public final class a extends Handler {
        final e a;

        public a(e e0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }
    }

    final class b extends HandlerThread {
        final e a;

        public b(String s) {
            super(s);
        }

        @Override  // android.os.HandlerThread
        protected final void onLooperPrepared() {
        }

        @Override  // android.os.HandlerThread
        public final void run() {
            try {
                super.run();
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "APSManager$ActionThread", "run");
            }
        }
    }

    final class c extends Thread {
        final e a;

        @Override
        public final void run() {
        }
    }

    private i A;
    private List B;
    private boolean C;
    private String D;
    private final int E;
    private String F;
    String a;
    b b;
    AMapLocation c;
    a d;
    Context e;
    dr f;
    static boolean g;
    HashMap h;
    er i;
    long j;
    long k;
    String l;
    AMapLocationClientOption m;
    AMapLocationClientOption n;
    ServerSocket o;
    boolean p;
    Socket q;
    boolean r;
    c s;
    private boolean t;
    private boolean u;
    private long v;
    private long w;
    private dw x;
    private long y;
    private int z;

    static {
    }

    public e(Context context0) {
    }

    private static dw a(int v, String s) {
    }

    static dw a(String s) {
    }

    static i a(e e0, i i0) {
    }

    private void a(Bundle bundle0) {
        try {
            if(this.t) {
                return;
            }
            en.a(this.e);
            if(bundle0 != null) {
                this.n = en.a(bundle0.getBundle("optBundle"));
            }
            this.f.a(this.e);
            this.f.a();
            this.a(this.n);
            this.f.b();
            this.t = true;
            this.C = true;
            this.D = "";
            if(this.B != null && this.B.size() > 0) {
                this.g();
                return;
            }
        }
        catch(Throwable throwable0) {
            this.C = false;
            this.D = throwable0.getMessage();
            en.a(throwable0, "ApsServiceCore", "init");
            return;
        }
    }

    private void a(Messenger messenger0) {
    }

    private static void a(Messenger messenger0, int v, Bundle bundle0) {
    }

    private void a(Messenger messenger0, AMapLocation aMapLocation0, String s, dq dq0) {
    }

    private void a(AMapLocationClientOption aMapLocationClientOption0) {
    }

    static void a(e e0) {
        try {
            if(e0.z < em.b()) {
                ++e0.z;
                e0.f.d();
                e0.d.sendEmptyMessageDelayed(4, 2000L);
                return;
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "ApsServiceCore", "doGpsFusion");
            return;
        }
    }

    static void a(e e0, Bundle bundle0) {
    }

    static void a(e e0, Messenger messenger0) {
    }

    static void a(e e0, Messenger messenger0, Bundle bundle0) {
    }

    static void a(e e0, Messenger messenger0, AMapLocation aMapLocation0, String s, dq dq0) {
        e0.a(messenger0, aMapLocation0, s, dq0);
    }

    static void a(e e0, Socket socket0) {
    }

    private void a(BufferedReader bufferedReader0) throws Exception {
    }

    public final void a() {
    }

    final void a(Messenger messenger0, Bundle bundle0) {
    }

    private AMapLocationClientOption b(Bundle bundle0) {
    }

    static void b(e e0) {
    }

    static void b(e e0, Messenger messenger0) {
    }

    static void b(e e0, Messenger messenger0, Bundle bundle0) {
        AMapLocation aMapLocation1;
        AMapLocation aMapLocation0;
        String s;
        AMapLocationClientOption aMapLocationClientOption0;
        dq dq0;
        if(bundle0 != null) {
            try {
                if(!bundle0.isEmpty()) {
                    dq0 = new dq();
                    dq0.e("conitue");
                    aMapLocationClientOption0 = e0.b(bundle0);
                    if((e0.h.containsKey(messenger0)) && !aMapLocationClientOption0.isOnceLocation()) {
                        long v = (long)(((Long)e0.h.get(messenger0)));
                        if(et.b() - v >= 800L) {
                            goto label_9;
                        }
                        return;
                    }
                label_9:
                    s = null;
                    if(!e0.C) {
                        e0.x = e.a(9, "init error : " + e0.D + "#0901");
                        dq0.f("#0901");
                        e0.a(messenger0, e0.x, e0.x.k(), dq0);
                        er.a(null, 2091);
                        return;
                    }
                    long v1 = et.b();
                    if((et.a(e0.x)) && v1 - e0.w < 600L) {
                        e0.a(messenger0, e0.x, e0.x.k(), dq0);
                    }
                    else {
                        dq0.c(et.b());
                        goto label_21;
                    }
                    goto label_51;
                }
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "ApsServiceCore", "doLocation");
            }
            return;
            try {
            label_21:
                e0.x = e0.f.a(dq0);
                boolean z = e0.x.getLocationType() == 6;
                e0.x = e0.f.a(e0.x);
                goto label_32;
            }
            catch(Throwable throwable1) {
            }
            try {
                er.a(null, 2081);
                dq0.f("#0801");
                e0.x = e.a(8, "loc error : " + throwable1.getMessage() + "#0801");
                en.a(throwable1, "ApsServiceCore", "run part2");
            label_32:
                if(et.a(e0.x)) {
                    e0.w = et.b();
                }
                if(e0.x == null) {
                    e0.x = e.a(8, "loc is null#0801");
                    dq0.f("#0801");
                }
                if(e0.x == null) {
                    goto label_41;
                }
                else {
                    s = e0.x.k();
                    aMapLocation0 = e0.x.clone();
                }
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "ApsServiceCore", "doLocation");
                return;
            }
            goto label_42;
        label_41:
            aMapLocation0 = null;
            try {
            label_42:
                if((aMapLocationClientOption0.isLocationCacheEnable()) && e0.A != null) {
                    aMapLocation1 = e0.A.a(aMapLocation0, s, aMapLocationClientOption0.getLastLocationLifeCycle());
                    goto label_48;
                }
                goto label_50;
            }
            catch(Throwable throwable2) {
            }
            try {
                en.a(throwable2, "ApsServiceCore", "fixLastLocation");
                goto label_50;
            label_48:
                aMapLocation0 = aMapLocation1;
            label_50:
                e0.a(messenger0, aMapLocation0, s, dq0);
            label_51:
                e0.a(messenger0);
                if(em.r()) {
                    e0.e();
                }
                if(!em.a(e0.y) || e0.x == null) {
                    return;
                }
                switch(e0.x.getLocationType()) {
                    case 2: 
                    case 4: 
                    case 9: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                e0.y = et.b();
                e0.f.d();
                return;
            }
            catch(Throwable throwable0) {
            }
            en.a(throwable0, "ApsServiceCore", "doLocation");
            return;
        }
    }

    private void b(String s) throws UnsupportedEncodingException, IOException {
    }

    public final void b() {
    }

    static void c(e e0) {
    }

    public final void c() {
    }

    static List d(e e0) {
    }

    public static void d() {
    }

    private void e() {
    }

    static void e(e e0) {
        e0.g();
    }

    private String f() {
    }

    private void g() {
        try {
            if(this.f != null) {
                this.f.a(this.d);
                this.f.h();
                return;
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "ApsServiceCore", "startColl");
            return;
        }
    }
}

