package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.lang.ref.WeakReference;

public class i extends Thread {
    static class a implements Runnable {
        private WeakReference a;
        private WeakReference b;
        private j c;

        public a(IAMapDelegate iAMapDelegate0, Context context0) {
        }

        private void a() {

            class com.amap.api.mapcore.util.i.a.1 implements Runnable {
                final IAMapDelegate a;
                final a b;

                com.amap.api.mapcore.util.i.a.1(IAMapDelegate iAMapDelegate0) {
                    a.this = i$a0;
                    this.a = iAMapDelegate0;
                    super();
                }

                @Override
                public void run() {
                    if(this.a != null && this.a.getMapConfig() != null) {
                        MapConfig mapConfig0 = this.a.getMapConfig();
                        mapConfig0.setProFunctionAuthEnable(false);
                        if(mapConfig0.isUseProFunction()) {
                            this.a.setMapCustomEnable(mapConfig0.isCustomStyleEnable(), true);
                            this.a.reloadMapCustomStyle();
                            ds.a((a.this.b == null ? null : ((Context)a.this.b.get())));
                        }
                    }
                }
            }

        }

        @Override
        public void run() {
        }
    }

    private WeakReference a;
    private IAMapDelegate b;
    private static int c;
    private static int d;
    private static long e;
    private a f;
    private static boolean g;
    private Handler h;

    static {
    }

    public i(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    static a a(i i0) {
    }

    static a a(i i0, a i$a0) {
    }

    public static void a() {
    }

    static boolean a(boolean z) {
        i.g = z;
        return z;
    }

    static IAMapDelegate b(i i0) {
    }

    static boolean b() {
        return i.g;
    }

    static int c() {
    }

    static WeakReference c(i i0) {
    }

    static int d() {
        return i.c;
    }

    static int e() {
        return i.d;
    }

    private void f() {
        if(!i.g) {
            int v = 0;
            while(v <= i.d) {
                ++v;
                this.h.sendEmptyMessageDelayed(0, ((long)v) * i.e);
            }
        }
    }

    @Override
    public void interrupt() {
    }

    @Override
    public void run() {
    }

    class com.amap.api.mapcore.util.i.1 extends Handler {
        final i a;

        com.amap.api.mapcore.util.i.1(i i0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

