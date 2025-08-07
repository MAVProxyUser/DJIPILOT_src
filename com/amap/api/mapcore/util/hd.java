package com.amap.api.mapcore.util;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class hd extends ha implements Thread.UncaughtExceptionHandler {
    public interface a {
        void a(Thread arg1, Throwable arg2);
    }

    private Context d;
    private static ExecutorService e;
    private static Set f;
    private static WeakReference g;
    private static final ThreadFactory h;
    private List i;

    static {
    }

    private hd(Context context0, gm gm0) {
    }

    static Context a(hd hd0) {
    }

    public static hd a(Context context0, gm gm0) throws gb {
    }

    public static void a(Context context0) {
        if(context0 == null) {
            return;
        }
        try {
            hd.g = new WeakReference(context0.getApplicationContext());
        }
        catch(Throwable unused_ex) {
        }
    }

    public static void a(Context context0, gm gm0, String s, String s1, String s2) {
    }

    public static void a(gm gm0, String s, gb gb0) {
    }

    public static void a(gm gm0, String s, String s1, String s2, String s3, String s4) {
        try {
            if(ha.a != null) {
                ha.a.a(gm0, "path:" + s + ",type:" + s1 + ",gsid:" + s2 + ",csid:" + s3 + ",code:" + s4, "networkError");
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    private void a(Thread thread0, Throwable throwable0) {
    }

    @Override  // com.amap.api.mapcore.util.ha
    protected void a() {
        hb.a(this.d);
    }

    @Override  // com.amap.api.mapcore.util.ha
    protected void a(Context context0, gm gm0, boolean z) {

        class com.amap.api.mapcore.util.hd.1 implements Runnable {
            final Context a;
            final gm b;
            final boolean c;
            final hd d;

            com.amap.api.mapcore.util.hd.1(hd hd0, Context context0, gm gm0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.mapcore.util.ha
    protected void a(gm gm0, String s, String s1) {
    }

    @Override  // com.amap.api.mapcore.util.ha
    protected void a(Throwable throwable0, int v, String s, String s1) {
    }

    public static void b() {
    }

    public static void b(Context context0, gm gm0, String s, String s1, String s2) {
    }

    public static void b(gm gm0, String s, String s1) {
    }

    public void b(Throwable throwable0, String s, String s1) {
    }

    public static void c() {
    }

    public static void c(Throwable throwable0, String s, String s1) {
    }

    public static ExecutorService d() {
    }

    public static hd e() {
    }

    private void f() {
    }

    @Override
    public void uncaughtException(Thread thread0, Throwable throwable0) {
        this.a(thread0, throwable0);
        if(throwable0 == null) {
            return;
        }
        this.a(throwable0, 0, null, null);
        if(this.b != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(this.b);
            }
            catch(Throwable unused_ex) {
            }
            this.b.uncaughtException(thread0, throwable0);
        }
    }

    final class com.amap.api.mapcore.util.hd.2 implements ThreadFactory {
        private final AtomicInteger a;

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

