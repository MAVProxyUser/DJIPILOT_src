package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.List;

public final class gq {
    static final class a extends Handler {
        private final WeakReference a;

        a(Looper looper0, gq gq0) {
            super(looper0);
            this.a = new WeakReference(gq0);
        }

        a(gq gq0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public static final String a;
    private List b;
    private String c;
    private final Context d;
    private final Handler e;
    private static gq f;

    static {
    }

    private gq(Context context0) {
    }

    static Context a(gq gq0) {
    }

    public static gq a(Context context0) {
    }

    static void a(gq gq0, String s, int v) {
    }

    private void a(String s, int v) {

        class com.amap.api.mapcore.util.gq.1 extends Thread {
            final String a;
            final int b;
            final gq c;

            com.amap.api.mapcore.util.gq.1(gq gq0, String s, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void a(String s) {
    }

    static String b(gq gq0) {
    }

    public void b(String s) {
        List list0 = this.b;
        if(list0 != null) {
            list0.clear();
            this.b.add(s);
        }
        this.a(s, 273);
    }
}

