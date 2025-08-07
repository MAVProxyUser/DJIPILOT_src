package com.loc;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

public final class as implements Closeable {
    public final class a {
        final class com.loc.as.a.a extends FilterOutputStream {
            final a a;

            private com.loc.as.a.a(a as$a0, OutputStream outputStream0) {
            }

            com.loc.as.a.a(a as$a0, OutputStream outputStream0, byte b) {
            }

            @Override
            public final void close() {
                try {
                    this.out.close();
                }
                catch(IOException unused_ex) {
                    a.c(this.a);
                }
            }

            @Override
            public final void flush() {
                try {
                    this.out.flush();
                }
                catch(IOException unused_ex) {
                    a.c(this.a);
                }
            }

            @Override
            public final void write(int v) {
            }

            @Override
            public final void write(byte[] arr_b, int v, int v1) {
            }
        }

        final as a;
        private final c b;
        private final boolean[] c;
        private boolean d;
        private boolean e;

        private a(as as0, c as$c0) {
        }

        a(as as0, c as$c0, byte b) {
        }

        static c a(a as$a0) {
        }

        public final OutputStream a() throws IOException {
            FileOutputStream fileOutputStream0;
            if(as.f(this.a) > 0) {
                as as0 = this.a;
                __monitor_enter(as0);
                try {
                    if(c.b(this.b) == this) {
                        if(!c.e(this.b)) {
                            this.c[0] = true;
                        }
                        File file0 = this.b.b(0);
                        try {
                            fileOutputStream0 = new FileOutputStream(file0);
                            goto label_15;
                        }
                        catch(FileNotFoundException unused_ex) {
                        }
                        this.a.c.mkdirs();
                        try {
                            fileOutputStream0 = new FileOutputStream(file0);
                        }
                        catch(FileNotFoundException unused_ex) {
                            __monitor_exit(as0);
                            return as.e();
                        }
                    label_15:
                        __monitor_exit(as0);
                        return new com.loc.as.a.a(this, fileOutputStream0, 0);
                    }
                    throw new IllegalStateException();
                label_19:
                    __monitor_exit(as0);
                }
                catch(Throwable throwable0) {
                    goto label_19;
                }
                throw throwable0;
            }
            throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + as.f(this.a));
        }

        static boolean[] b(a as$a0) {
        }

        public final void b() throws IOException {
        }

        static boolean c(a as$a0) {
        }

        public final void c() throws IOException {
        }
    }

    public final class b implements Closeable {
        final as a;
        private final String b;
        private final long c;
        private final InputStream[] d;
        private final long[] e;

        private b(as as0, String s, long v, InputStream[] arr_inputStream, long[] arr_v) {
        }

        b(as as0, String s, long v, InputStream[] arr_inputStream, long[] arr_v, byte b) {
        }

        public final InputStream a() {
        }

        @Override
        public final void close() {
        }
    }

    final class c {
        final as a;
        private final String b;
        private final long[] c;
        private boolean d;
        private a e;
        private long f;

        private c(as as0, String s) {
        }

        c(as as0, String s, byte b) {
        }

        static long a(c as$c0, long v) {
        }

        static a a(c as$c0, a as$a0) {
        }

        private static IOException a(String[] arr_s) throws IOException {
        }

        static void a(c as$c0, String[] arr_s) throws IOException {
        }

        static boolean a(c as$c0) {
            as$c0.d = true;
            return true;
        }

        public final File a(int v) {
        }

        public final String a() throws IOException {
        }

        static a b(c as$c0) {
        }

        public final File b(int v) {
        }

        static long[] c(c as$c0) {
            return as$c0.c;
        }

        static String d(c as$c0) {
        }

        static boolean e(c as$c0) {
        }

        static long f(c as$c0) {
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
    private long o;
    private static final ThreadFactory p;
    private final Callable q;
    private static final OutputStream r;

    static {
    }

    private as(File file0, long v) {
        this.j = 0L;
        this.l = 1000;
        this.m = new LinkedHashMap(0, 0.75f, true);
        this.o = 0L;
        this.q = new Callable() {
            final as a;

            private Void a() throws Exception {
            }

            @Override
            public final Object call() throws Exception {
                return this.a();
            }
        };
        this.c = file0;
        this.g = 1;
        this.d = new File(file0, "journal");
        this.e = new File(file0, "journal.tmp");
        this.f = new File(file0, "journal.bkp");
        this.i = 1;
        this.h = v;
    }

    public static as a(File file0, long v) throws IOException {
    }

    static Writer a(as as0) {
    }

    public static void a() {
    }

    private void a(a as$a0, boolean z) throws IOException {
    }

    static void a(as as0, a as$a0, boolean z) throws IOException {
    }

    private static void a(File file0) throws IOException {
        if((file0.exists()) && !file0.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file0, File file1, boolean z) throws IOException {
    }

    public final b a(String s) throws IOException {
    }

    public final void a(int v) {
        if(v < 10) {
            v = 10;
        }
        else if(v > 10000) {
            v = 10000;
        }
        this.l = v;
    }

    static void b(as as0) throws IOException {
    }

    public final a b(String s) throws IOException {
    }

    public final File b() {
    }

    static boolean c(as as0) {
    }

    public final void c() throws IOException {
    }

    public final boolean c(String s) throws IOException {
    }

    @Override
    public final void close() throws IOException {
    }

    private a d(String s) throws IOException {
    }

    static void d(as as0) throws IOException {
        as0.i();
    }

    public final void d() throws IOException {
    }

    static int e(as as0) {
    }

    static OutputStream e() {
    }

    private static void e(String s) {
    }

    static int f(as as0) {
    }

    private static ThreadPoolExecutor f() {
    }

    private void g() throws IOException {
    }

    private void h() throws IOException {
    }

    private void i() throws IOException {
    }

    private boolean j() {
    }

    private void k() {
    }

    private void l() throws IOException {
        while(this.j > this.h || this.m.size() > this.l) {
            Object object0 = this.m.entrySet().iterator().next();
            this.c(((String)((Map.Entry)object0).getKey()));
        }
    }

    final class com.loc.as.1 implements ThreadFactory {
        private final AtomicInteger a;

        @Override
        public final Thread newThread(Runnable runnable0) {
        }
    }


    final class com.loc.as.3 extends OutputStream {
        com.loc.as.3() {
            super();
        }

        @Override
        public final void write(int v) throws IOException {
        }
    }

}

