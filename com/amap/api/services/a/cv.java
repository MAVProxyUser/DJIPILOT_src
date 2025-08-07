package com.amap.api.services.a;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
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

public final class cv implements Closeable {
    public final class a {
        class com.amap.api.services.a.cv.a.a extends FilterOutputStream {
            final a a;

            private com.amap.api.services.a.cv.a.a(OutputStream outputStream0) {
                super(outputStream0);
            }

            com.amap.api.services.a.cv.a.a(a cv$a0, OutputStream outputStream0, com.amap.api.services.a.cv.1 cv$10) {
            }

            @Override
            public void close() {
            }

            @Override
            public void flush() {
                try {
                    this.out.flush();
                }
                catch(IOException unused_ex) {
                    a.this.d = true;
                }
            }

            @Override
            public void write(int v) {
            }

            @Override
            public void write(byte[] arr_b, int v, int v1) {
            }
        }

        final cv a;
        private final c b;
        private final boolean[] c;
        private boolean d;
        private boolean e;

        private a(cv cv0, c cv$c0) {
        }

        a(c cv$c0, com.amap.api.services.a.cv.1 cv$10) {
            this(cv0, cv$c0);
        }

        static c a(a cv$a0) {
        }

        public OutputStream a(int v) throws IOException {
        }

        public void a() throws IOException {
        }

        static boolean[] b(a cv$a0) {
        }

        public void b() throws IOException {
        }
    }

    public final class b implements Closeable {
        final cv a;
        private final String b;
        private final long c;
        private final InputStream[] d;
        private final long[] e;

        private b(cv cv0, String s, long v, InputStream[] arr_inputStream, long[] arr_v) {
        }

        b(cv cv0, String s, long v, InputStream[] arr_inputStream, long[] arr_v, com.amap.api.services.a.cv.1 cv$10) {
        }

        public InputStream a(int v) {
        }

        @Override
        public void close() {
        }
    }

    final class c {
        final cv a;
        private final String b;
        private final long[] c;
        private boolean d;
        private a e;
        private long f;

        private c(cv cv0, String s) {
        }

        c(cv cv0, String s, com.amap.api.services.a.cv.1 cv$10) {
        }

        static long a(c cv$c0, long v) {
        }

        static a a(c cv$c0) {
        }

        static a a(c cv$c0, a cv$a0) {
        }

        static void a(c cv$c0, String[] arr_s) throws IOException {
        }

        private void a(String[] arr_s) throws IOException {
        }

        public File a(int v) {
        }

        public String a() throws IOException {
        }

        private IOException b(String[] arr_s) throws IOException {
        }

        static long[] b(c cv$c0) {
        }

        public File b(int v) {
        }

        static String c(c cv$c0) {
        }

        static boolean d(c cv$c0) {
            return cv$c0.d;
        }

        static long e(c cv$c0) {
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
    private cw o;
    private long p;
    private static final ThreadFactory q;
    private final Callable r;
    private static final OutputStream s;

    static {
    }

    private cv(File file0, int v, int v1, long v2) {
    }

    static int a(cv cv0, int v) {
    }

    private a a(String s, long v) throws IOException {
        a cv$a0;
        c cv$c0;
        synchronized(this) {
            this.j();
            this.e(s);
            cv$c0 = (c)this.m.get(s);
            if(v != -1L && (cv$c0 == null || c.e(cv$c0) != v)) {
                return null;
            }
            goto label_7;
        }
        return null;
        try {
        label_7:
            if(cv$c0 == null) {
                cv$c0 = new c(this, s, null);
                this.m.put(s, cv$c0);
            }
            else if(c.a(cv$c0) != null) {
                return null;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return null;
        try {
        label_14:
            cv$a0 = new a(this, cv$c0, null);
            c.a(cv$c0, cv$a0);
            this.k.write("DIRTY " + s + '\n');
            this.k.flush();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return cv$a0;
    }

    public static cv a(File file0, int v, int v1, long v2) throws IOException {
    }

    static Writer a(cv cv0) {
    }

    public static ThreadPoolExecutor a() {
    }

    private void a(a cv$a0, boolean z) throws IOException {
        int v1;
        c cv$c0;
        synchronized(this) {
            cv$c0 = a.a(cv$a0);
            if(c.a(cv$c0) != cv$a0) {
                throw new IllegalStateException();
            }
            if(!((int)z) || (c.d(cv$c0))) {
                goto label_16;
            }
            v1 = 0;
            while(true) {
            label_6:
                if(v1 >= this.i) {
                    goto label_16;
                }
                if(!a.b(cv$a0)[v1]) {
                    goto label_14;
                }
                if(cv$c0.b(v1).exists()) {
                    ++v1;
                    goto label_6;
                }
                cv$a0.b();
                break;
            }
        }
        return;
        try {
            ++v1;
            goto label_6;
        label_14:
            cv$a0.b();
            throw new IllegalStateException("Newly created entry didn\'t create value for index " + v1);
        label_16:
            for(int v = 0; v < this.i; ++v) {
                File file0 = cv$c0.b(v);
                if(!((int)z)) {
                    cv.a(file0);
                }
                else if(file0.exists()) {
                    File file1 = cv$c0.a(v);
                    file0.renameTo(file1);
                    long v2 = c.b(cv$c0)[v];
                    long v3 = file1.length();
                    c.b(cv$c0)[v] = v3;
                    this.j = this.j - v2 + v3;
                }
            }
            ++this.n;
            c.a(cv$c0, null);
            if((c.d(cv$c0) | ((int)z)) == 0) {
                this.m.remove(c.c(cv$c0));
                this.k.write("REMOVE " + c.c(cv$c0) + '\n');
            }
            else {
                cv$c0.d = true;
                this.k.write("CLEAN " + c.c(cv$c0) + cv$c0.a() + '\n');
                if(((int)z) != 0) {
                    long v4 = this.p;
                    this.p = 1L + v4;
                    c.a(cv$c0, v4);
                }
            }
            this.k.flush();
            if(this.j > this.h || (this.i())) {
                cv.a().submit(this.r);
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    static void a(cv cv0, a cv$a0, boolean z) throws IOException {
    }

    private static void a(File file0) throws IOException {
    }

    private static void a(File file0, File file1, boolean z) throws IOException {
    }

    public b a(String s) throws IOException {
    }

    public void a(int v) {
    }

    static void b(cv cv0) throws IOException {
    }

    public a b(String s) throws IOException {
    }

    public File b() {
    }

    static boolean c(cv cv0) {
    }

    public void c() throws IOException {
    }

    public boolean c(String s) throws IOException {
        synchronized(this) {
            this.j();
            this.e(s);
            c cv$c0 = (c)this.m.get(s);
            if(cv$c0 != null && c.a(cv$c0) == null) {
                for(int v = 0; v < this.i; ++v) {
                    File file0 = cv$c0.a(v);
                    if((file0.exists()) && !file0.delete()) {
                        throw new IOException("failed to delete " + file0);
                    }
                    this.j -= c.b(cv$c0)[v];
                    c.b(cv$c0)[v] = 0L;
                }
                ++this.n;
                this.k.append("REMOVE " + s + '\n');
                this.m.remove(s);
                if(this.i()) {
                    cv.a().submit(this.r);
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

    static void d(cv cv0) throws IOException {
    }

    private void d(String s) throws IOException {
    }

    public void d() throws IOException {
        this.close();
        cy.a(this.c);
    }

    static int e(cv cv0) {
    }

    static OutputStream e() {
    }

    private void e(String s) {
    }

    static File f(cv cv0) {
    }

    private void f() throws IOException {
        cx cx0 = new cx(new FileInputStream(this.d), cy.a);
        try {
            String s = cx0.a();
            String s1 = cx0.a();
            String s2 = cx0.a();
            String s3 = cx0.a();
            String s4 = cx0.a();
            if(!"libcore.io.DiskLruCache".equals(s) || !"1".equals(s1) || !Integer.toString(this.g).equals(s2) || !Integer.toString(this.i).equals(s3)) {
                throw new IOException("unexpected journal header: [" + s + ", " + s1 + ", " + s3 + ", " + s4 + "]");
            }
            boolean z = "".equals(s4);
            if(!z) {
                throw new IOException("unexpected journal header: [" + s + ", " + s1 + ", " + s3 + ", " + s4 + "]");
            }
            int v = 0;
            try {
                while(true) {
                    this.d(cx0.a());
                    ++v;
                }
            }
            catch(EOFException unused_ex) {
            }
            this.n = v - this.m.size();
        }
        catch(Throwable throwable0) {
            cy.a(cx0);
            throw throwable0;
        }
        cy.a(cx0);
    }

    private void g() throws IOException {
    }

    private void h() throws IOException {
    }

    private boolean i() {
    }

    private void j() {
    }

    private void k() throws IOException {
        while(this.j > this.h || this.m.size() > this.l) {
            Object object0 = this.m.entrySet().iterator().next();
            String s = (String)((Map.Entry)object0).getKey();
            this.c(s);
            cw cw0 = this.o;
            if(cw0 == null) {
                continue;
            }
            cw0.a(s);
        }
    }

    final class com.amap.api.services.a.cv.1 implements ThreadFactory {
        private final AtomicInteger a;

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }


    class com.amap.api.services.a.cv.2 implements Callable {
        final cv a;

        com.amap.api.services.a.cv.2(cv cv0) {
        }

        public Void a() throws Exception {
        }

        @Override
        public Object call() throws Exception {
            return this.a();
        }
    }


    final class com.amap.api.services.a.cv.3 extends OutputStream {
        com.amap.api.services.a.cv.3() {
            super();
        }

        @Override
        public void write(int v) throws IOException {
        }
    }

}

