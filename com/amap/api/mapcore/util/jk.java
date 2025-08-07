package com.amap.api.mapcore.util;

public abstract class jk implements Runnable {
    interface a {
        void a(jk arg1);

        void b(jk arg1);

        void c(jk arg1);
    }

    a e;

    public final void cancelTask() {
    }

    @Override
    public final void run() {
    }

    public abstract void runTask();
}

