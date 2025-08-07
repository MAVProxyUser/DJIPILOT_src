package com.amap.api.mapcore.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class dq {
    static abstract class a implements Callable {
        Object[] b;

        private a() {
        }

        a(com.amap.api.mapcore.util.dq.1 dq$10) {
        }
    }

    static class b {
        final dq a;
        final Object[] b;

        b(dq dq0, Object[] arr_object) {
        }
    }

    static class c extends Handler {
        public c(Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    static class d implements Executor {
        final ArrayDeque a;
        Runnable b;

        private d() {
        }

        d(com.amap.api.mapcore.util.dq.1 dq$10) {
        }

        protected void a() {
        }

        @Override
        public void execute(Runnable runnable0) {

            class com.amap.api.mapcore.util.dq.d.1 implements Runnable {
                final Runnable a;
                final d b;

                com.amap.api.mapcore.util.dq.d.1(d dq$d0, Runnable runnable0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class e extends Enum {
        public static final enum e a;
        public static final enum e b;
        public static final enum e c;
        private static final e[] d;

        static {
        }

        private e(String s, int v) {
        }

        public static e valueOf(String s) {
        }

        public static e[] values() {
        }
    }

    public static final Executor a;
    public static final Executor b;
    public static final Executor c;
    private static final ThreadFactory d;
    private static final BlockingQueue e;
    private static final c f;
    private static volatile Executor g;
    private final a h;
    private final FutureTask i;
    private volatile e j;
    private final AtomicBoolean k;
    private final AtomicBoolean l;

    static {
    }

    static Object a(dq dq0, Object object0) {
    }

    static AtomicBoolean a(dq dq0) {
    }

    public final e a() {
    }

    public final dq a(Executor executor0, Object[] arr_object) {
    }

    protected abstract Object a(Object[] arg1);

    protected void a(Object object0) {
    }

    public final boolean a(boolean z) {
    }

    static FutureTask b(dq dq0) {
    }

    static void b(dq dq0, Object object0) {
        dq0.c(object0);
    }

    protected void b() {
    }

    protected void b(Object object0) {
    }

    protected void b(Object[] arr_object) {
    }

    static void c(dq dq0, Object object0) {
    }

    private void c(Object object0) {
    }

    public final dq c(Object[] arr_object) {
    }

    protected void c() {
    }

    private Object d(Object object0) {
        b dq$b0 = new b(this, new Object[]{object0});
        dq.f.obtainMessage(1, dq$b0).sendToTarget();
        return object0;
    }

    public final boolean d() {
    }

    private void e(Object object0) {
    }

    final class com.amap.api.mapcore.util.dq.1 implements ThreadFactory {
        private final AtomicInteger a;

        com.amap.api.mapcore.util.dq.1() {
            super();
            this.a = new AtomicInteger(1);
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }


    class com.amap.api.mapcore.util.dq.4 {
        static final int[] a;

        static {
        }
    }

}

