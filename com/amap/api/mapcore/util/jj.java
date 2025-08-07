package com.amap.api.mapcore.util;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class jj {
    private static jj a;
    private ExecutorService b;
    private ConcurrentHashMap c;
    private a d;

    static {
    }

    private jj(int v) {
        this.c = new ConcurrentHashMap();
        this.d = new a() {
            final jj a;

            @Override  // com.amap.api.mapcore.util.jk$a
            public void a(jk jk0) {
            }

            @Override  // com.amap.api.mapcore.util.jk$a
            public void b(jk jk0) {
            }

            @Override  // com.amap.api.mapcore.util.jk$a
            public void c(jk jk0) {
            }
        };
        try {
            this.b = new ThreadPoolExecutor(v, v, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(0x100));
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "TPool", "ThreadPool");
            throwable0.printStackTrace();
        }
    }

    public static jj a(int v) {
        jj jj0;
        Class class0 = jj.class;
        synchronized(class0) {
            if(jj.a == null) {
                jj.a = new jj(v);
            }
            jj0 = jj.a;
        }
        return jj0;
    }

    public static void a() {
    }

    static void a(jj jj0, jk jk0, boolean z) {
    }

    private void a(jk jk0, Future future0) {
    }

    private void a(jk jk0, boolean z) {
    }

    public void a(jk jk0) throws gb {
        Future future0;
        try {
            if(this.b(jk0)) {
                return;
            }
            if(this.b != null && !this.b.isShutdown()) {
                jk0.e = this.d;
                try {
                    future0 = this.b.submit(jk0);
                }
                catch(RejectedExecutionException unused_ex) {
                    return;
                }
                if(future0 == null) {
                    return;
                }
                this.a(jk0, future0);
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            hd.c(throwable0, "TPool", "addTask");
            throw new gb("thread pool has exception");
        }
    }

    public static jj b(int v) {
    }

    private void b() {
    }

    private boolean b(jk jk0) {
    }
}

