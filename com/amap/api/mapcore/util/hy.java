package com.amap.api.mapcore.util;

import java.io.Closeable;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

public final class hy implements Closeable {
    public final class a {
        class com.amap.api.mapcore.util.hy.a.a extends FilterOutputStream {
            final a a;

            private com.amap.api.mapcore.util.hy.a.a(a hy$a0, OutputStream outputStream0) {
            }

            com.amap.api.mapcore.util.hy.a.a(a hy$a0, OutputStream outputStream0, com.amap.api.mapcore.util.hy.1 hy$10) {
            }

            @Override
            public void close() {
                try {
                    this.out.close();
                }
                catch(IOException unused_ex) {
                    this.a.d = true;
                }
            }

            @Override
            public void flush() {
            }

            @Override
            public void write(int v) {
            }

            @Override
            public void write(byte[] arr_b, int v, int v1) {
            }
        }

        final hy a;
        private final c b;
        private final boolean[] c;
        private boolean d;
        private boolean e;

        private a(c hy$c0) {
            this.b = hy$c0;
            this.c = c.d(hy$c0) ? null : new boolean[hy0.i];
        }

        a(hy hy0, c hy$c0, com.amap.api.mapcore.util.hy.1 hy$10) {
        }

        static c a(a hy$a0) {
        }

        public OutputStream a(int v) throws IOException {
        }

        public void a() throws IOException {
        }

        static boolean[] b(a hy$a0) {
        }

        public void b() throws IOException {
        }
    }

    public final class b implements Closeable {
        final hy a;
        private final String b;
        private final long c;
        private final InputStream[] d;
        private final long[] e;

        private b(hy hy0, String s, long v, InputStream[] arr_inputStream, long[] arr_v) {
        }

        b(hy hy0, String s, long v, InputStream[] arr_inputStream, long[] arr_v, com.amap.api.mapcore.util.hy.1 hy$10) {
        }

        public InputStream a(int v) {
        }

        @Override
        public void close() {
        }
    }

    final class c {
        final hy a;
        private final String b;
        private final long[] c;
        private boolean d;
        private a e;
        private long f;

        private c(hy hy0, String s) {
        }

        c(hy hy0, String s, com.amap.api.mapcore.util.hy.1 hy$10) {
        }

        static long a(c hy$c0, long v) {
        }

        static a a(c hy$c0) {
        }

        static a a(c hy$c0, a hy$a0) {
        }

        static void a(c hy$c0, String[] arr_s) throws IOException {
            hy$c0.a(arr_s);
        }

        private void a(String[] arr_s) throws IOException {
        }

        static boolean a(c hy$c0, boolean z) {
        }

        public File a(int v) {
        }

        public String a() throws IOException {
            StringBuilder stringBuilder0 = new StringBuilder();
            long[] arr_v = this.c;
            for(int v = 0; v < arr_v.length; ++v) {
                long v1 = arr_v[v];
                stringBuilder0.append(' ');
                stringBuilder0.append(v1);
            }
            return stringBuilder0.toString();
        }

        private IOException b(String[] arr_s) throws IOException {
        }

        static long[] b(c hy$c0) {
        }

        public File b(int v) {
        }

        static String c(c hy$c0) {
        }

        static boolean d(c hy$c0) {
        }

        static long e(c hy$c0) {
        }
    }

    static final Pattern a;
    static ThreadPoolExecutor b;
    private final File c;
    private final File d;
    private final File e;
    private final File f;
    private final int g;
    private long h;
    private final int i;
    private long j;
    private Writer k;
    private int l;
    private final LinkedHashMap m;
    private int n;
    private hz o;
    private long p;
    private static final ThreadFactory q;
    private final Callable r;
    private static final OutputStream s;

    static {
        hy.a = Pattern.compile("[a-z0-9_-]{1,120}");
        hy.q = new ThreadFactory() {
            private final AtomicInteger a;

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        };
        hy.b = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), hy.q);
        hy.s = new OutputStream() {
            @Override
            public void write(int v) throws IOException {
            }
        };
    }

    private hy(File file0, int v, int v1, long v2) {
    }

    static int a(hy hy0, int v) {
        hy0.n = v;
        return v;
    }

    private a a(String s, long v) throws IOException {
    }

    public static hy a(File file0, int v, int v1, long v2) throws IOException {
    }

    static Writer a(hy hy0) {
    }

    public static void a() {
    }

    private void a(a hy$a0, boolean z) throws IOException {
    }

    static void a(hy hy0, a hy$a0, boolean z) throws IOException {
    }

    private static void a(File file0) throws IOException {
    }

    private static void a(File file0, File file1, boolean z) throws IOException {
        if(z) {
            hy.a(file1);
        }
        if(file0.renameTo(file1)) {
            return;
        }
        throw new IOException();
    }

    public b a(String s) throws IOException {
    }

    public void a(int v) {
    }

    public static ThreadPoolExecutor b() {
    }

    static void b(hy hy0) throws IOException {
    }

    public a b(String s) throws IOException {
        return this.a(s, -1L);
    }

    static boolean c(hy hy0) {
    }

    public File c() {
    }

    public boolean c(String s) throws IOException {
        synchronized(this) {
            this.l();
            this.e(s);
            c hy$c0 = (c)this.m.get(s);
            if(hy$c0 != null && c.a(hy$c0) == null) {
                for(int v = 0; v < this.i; ++v) {
                    File file0 = hy$c0.a(v);
                    if((file0.exists()) && !file0.delete()) {
                        throw new IOException("failed to delete " + file0);
                    }
                    this.j -= c.b(hy$c0)[v];
                    c.b(hy$c0)[v] = 0L;
                }
                ++this.n;
                this.k.append("REMOVE " + s + '\n');
                this.m.remove(s);
                if(this.k()) {
                    hy.b().submit(this.r);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public void close() throws IOException {
    }

    static void d(hy hy0) throws IOException {
    }

    private void d(String s) throws IOException {
    }

    public boolean d() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.k == null;
    }

    private void e(String s) {
    }

    public void e() throws IOException {
    }

    static File f(hy hy0) {
    }

    public void f() throws IOException {
    }

    static OutputStream g() {
    }

    private void h() throws IOException {
    }

    private void i() throws IOException {
    }

    private void j() throws IOException {
    }

    private boolean k() {
    }

    private void l() {
    }

    private void m() throws IOException {
    }

    class com.amap.api.mapcore.util.hy.2 implements Callable {
        final hy a;

        com.amap.api.mapcore.util.hy.2(hy hy0) {
        }

        public Void a() throws Exception {
        }

        @Override
        public Object call() throws Exception {
        }
    }

}

