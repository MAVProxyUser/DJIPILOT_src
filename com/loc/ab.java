package com.loc;

import android.content.Context;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class ab extends y implements Thread.UncaughtExceptionHandler {
    private Context d;
    private static ExecutorService e;
    private static Set f;
    private static WeakReference g;
    private static final ThreadFactory h;
    private List i;

    static {
    }

    private ab(Context context0) {
    }

    public static ab a(Context context0, t t0) throws j {
        ab ab1;
        ab ab0;
        Class class0 = ab.class;
        __monitor_enter(class0);
        if(t0 == null) {
            throw new j("sdk info is null");
        }
        try {
            if(t0.a() == null) {
                throw new j("sdk name is invalid");
            }
            boolean z = "".equals(t0.a());
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        if(z) {
            throw new j("sdk name is invalid");
        }
        try {
            if(ab.f.add(Integer.valueOf(t0.hashCode()))) {
                goto label_10;
            }
            ab0 = (ab)y.a;
        }
        catch(Throwable throwable1) {
            goto label_17;
        }
        __monitor_exit(class0);
        return ab0;
        try {
        label_10:
            if(y.a == null) {
                y.a = new ab(context0);
            }
            else {
                y.a.c = false;
            }
            y.a.a(context0, t0, y.a.c);
            goto label_20;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_17:
            throwable1.printStackTrace();
        label_20:
            ab1 = (ab)y.a;
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return ab1;
    }

    public static void a(t t0, String s, j j0) {
    }

    public static void a(t t0, String s, String s1, String s2, String s3) {
    }

    public static void a(t t0, String s, String s1, String s2, String s3, String s4) {
    }

    @Override  // com.loc.y
    protected final void a() {
    }

    @Override  // com.loc.y
    protected final void a(Context context0, t t0, boolean z) {

        final class com.loc.ab.1 implements Runnable {
            final Context a;
            final t b;
            final boolean c;
            final ab d;

            com.loc.ab.1(ab ab0, Context context0, t t0, boolean z) {
            }

            @Override
            public final void run() {
                Looper looper0;
                try {
                    looper0 = Looper.getMainLooper();
                    __monitor_enter(looper0);
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                try {
                    new ak(this.a, true).a(this.b);
                    __monitor_exit(looper0);
                    goto label_8;
                label_6:
                    __monitor_exit(looper0);
                }
                catch(Throwable throwable1) {
                    goto label_6;
                }
                try {
                    throw throwable1;
                label_8:
                    if(this.c) {
                        ac.a(this.d.d);
                        return;
                    }
                    return;
                }
                catch(Throwable throwable0) {
                }
            label_12:
                throwable0.printStackTrace();
            }
        }

    }

    @Override  // com.loc.y
    protected final void a(t t0, String s, String s1) {
    }

    @Override  // com.loc.y
    protected final void a(Throwable throwable0, int v, String s, String s1) {
    }

    public static void b() {
    }

    public static void b(t t0, String s, String s1) {
    }

    public static void b(Throwable throwable0, String s, String s1) {
    }

    public static void c() {
    }

    public static ExecutorService d() {
    }

    @Override
    public final void uncaughtException(Thread thread0, Throwable throwable0) {
    }

    final class com.loc.ab.2 implements ThreadFactory {
        private final AtomicInteger a;

        @Override
        public final Thread newThread(Runnable runnable0) {
        }
    }

}

