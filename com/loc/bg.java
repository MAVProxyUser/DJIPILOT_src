package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

public class bg {
    static boolean a;
    static int b;
    private static int c;
    private static WeakReference d;

    static {
    }

    static WeakReference a() {
        return bg.d;
    }

    public static void a(Context context0) {
        ab.d().submit(new Runnable(context0) {
            final Context a;

            @Override
            public final void run() {
                try {
                    bb bb0 = bh.a(bg.a());
                    bh.a(this.a, bb0, "e", 1000, 0x4B000, "2");
                    if(bb0.g == null) {
                        bj bj0 = new bj(new bn(new bp()));
                        bb0.g = new bi(new bm(this.a, bj0));
                    }
                    bb0.h = 3600000;
                    if(TextUtils.isEmpty(bb0.i)) {
                        bb0.i = "cKey";
                    }
                    if(bb0.f == null) {
                        int v = bb0.h;
                        String s = bb0.i;
                        bq bq0 = new bq(bb0.a, new br(this.a, bg.a, 0x5000, bg.b * 0x400, "staticUpdate"));
                        bb0.f = new bt(this.a, v, s, bq0);
                    }
                    bc.a(bb0);
                }
                catch(Throwable throwable0) {
                    ab.b(throwable0, "stm", "usd");
                }
            }
        });
    }

    static void a(Context context0, byte[] arr_b) throws IOException {
        bb bb0 = bh.a(bg.d);
        bh.a(context0, bb0, "e", 1000, 0x4B000, "2");
        if(bb0.e == null) {
            bb0.e = new aq();
        }
        Random random0 = new Random();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(Integer.toString(random0.nextInt(100)));
        stringBuilder0.append("572575826425726");
        try {
            bc.a(stringBuilder0.toString(), arr_b, bb0);
        }
        catch(Throwable throwable0) {
            ab.b(throwable0, "stm", "wts");
        }
    }

    public static void a(bf bf0, Context context0) {

        final class com.loc.bg.1 implements Runnable {
            final Context a;
            final bf b;

            com.loc.bg.1(Context context0, bf bf0) {
            }

            @Override
            public final void run() {
            }
        }

    }

    public static void a(List list0, Context context0) {

        final class com.loc.bg.2 implements Runnable {
            final List a;
            final Context b;

            com.loc.bg.2(List list0, Context context0) {
            }

            @Override
            public final void run() {
            }
        }

    }

    public static void a(boolean z) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static int b() {
        return bg.c;
    }
}

