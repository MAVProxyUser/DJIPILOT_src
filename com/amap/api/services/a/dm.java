package com.amap.api.services.a;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;

public class dm {
    static boolean a;
    static int b;
    private static int c;
    private static WeakReference d;

    static {
    }

    static WeakReference a() {
    }

    public static void a(Context context0) {
        cf.c().submit(new Runnable(context0) {
            final Context a;

            @Override
            public void run() {
                try {
                    di di0 = dn.a(dm.a());
                    dn.a(this.a, di0, "e", 1000, 0x4B000, "2");
                    if(di0.g == null) {
                        dp dp0 = new dp(new dt(new dv()));
                        di0.g = new do(new ds(this.a, dp0));
                    }
                    di0.h = 3600000;
                    if(TextUtils.isEmpty(di0.i)) {
                        di0.i = "cKey";
                    }
                    if(di0.f == null) {
                        int v = di0.h;
                        String s = di0.i;
                        dw dw0 = new dw(30, di0.a, new dx(this.a, dm.a, 0x5000, dm.b * 0x400, "staticUpdate"));
                        di0.f = new dz(this.a, v, s, dw0);
                    }
                    dj.a(di0);
                }
                catch(Throwable throwable0) {
                    cf.c(throwable0, "stm", "usd");
                }
            }
        });
    }

    static void a(Context context0, byte[] arr_b) throws IOException {
    }

    public static void a(dl dl0, Context context0) {

        final class com.amap.api.services.a.dm.1 implements Runnable {
            final Context a;
            final dl b;

            com.amap.api.services.a.dm.1(Context context0, dl dl0) {
            }

            @Override
            public void run() {
            }
        }

    }

    // String Decryptor: 1 succeeded, 0 failed
    static int b() {
    }

    private static void b(Context context0, byte[] arr_b) throws IOException {
    }
}

