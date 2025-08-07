package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.List;

public final class bs {
    static final class a extends Handler {
        private final WeakReference a;

        a(Looper looper0, bs bs0) {
        }

        a(bs bs0) {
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
    private static bs f;

    static {
        bs.a = bq.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");
    }

    private bs(Context context0) {
    }

    static Context a(bs bs0) {
    }

    public static bs a(Context context0) {
    }

    static void a(bs bs0, String s, int v) {
        bs0.a(s, v);
    }

    private void a(String s, int v) {

        class com.amap.api.services.a.bs.1 extends Thread {
            final String a;
            final int b;
            final bs c;

            com.amap.api.services.a.bs.1(bs bs0, String s, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void a(String s) {
    }

    static String b(bs bs0) {
    }

    public void b(String s) {
    }
}

