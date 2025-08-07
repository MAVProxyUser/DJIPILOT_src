package com.amap.api.services.a;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class cf extends cc implements Thread.UncaughtExceptionHandler {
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

    private cf(Context context0, bp bp0) {
    }

    static Context a(cf cf0) {
        return cf0.d;
    }

    public static cf a(Context context0, bp bp0) throws bf {
    }

    public static void a(bp bp0, String s, bf bf0) {
        if(bf0 != null) {
            cf.a(bp0, s, bf0.c(), bf0.d(), bf0.e(), bf0.b());
        }
    }

    public static void a(bp bp0, String s, String s1, String s2, String s3) {
        cf.a(bp0, s, s1, s2, "", s3);
    }

    public static void a(bp bp0, String s, String s1, String s2, String s3, String s4) {
    }

    private void a(Thread thread0, Throwable throwable0) {
    }

    @Override  // com.amap.api.services.a.cc
    protected void a() {
    }

    @Override  // com.amap.api.services.a.cc
    protected void a(Context context0, bp bp0, boolean z) {

        class com.amap.api.services.a.cf.1 implements Runnable {
            final Context a;
            final bp b;
            final boolean c;
            final cf d;

            com.amap.api.services.a.cf.1(cf cf0, Context context0, bp bp0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.a.cc
    protected void a(bp bp0, String s, String s1) {
    }

    @Override  // com.amap.api.services.a.cc
    protected void a(Throwable throwable0, int v, String s, String s1) {
    }

    public static void b() {
    }

    public static void b(bp bp0, String s, String s1) {
    }

    public void b(Throwable throwable0, String s, String s1) {
    }

    public static ExecutorService c() {
    }

    public static void c(Throwable throwable0, String s, String s1) {
        try {
            if(cc.a != null) {
                cc.a.a(throwable0, 1, s, s1);
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    public static cf d() {
    }

    private void e() {
    }

    @Override
    public void uncaughtException(Thread thread0, Throwable throwable0) {
    }

    final class com.amap.api.services.a.cf.2 implements ThreadFactory {
        private final AtomicInteger a;

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

