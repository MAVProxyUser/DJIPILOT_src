package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

public class ir {
    static int a;
    static boolean b;
    static int c;
    private static WeakReference d;
    private static int e;

    static {
    }

    @Deprecated
    public static void a(int v, boolean z) {
        __monitor_enter(ir.class);
        ir.a = v;
        ir.b = z;
        __monitor_exit(ir.class);
    }

    public static void a(Context context0) {

        final class com.amap.api.mapcore.util.ir.2 implements Runnable {
            final Context a;

            com.amap.api.mapcore.util.ir.2(Context context0) {
            }

            @Override
            public void run() {
                try {
                    in in0 = iu.a(ir.d);
                    iu.a(this.a, in0, hb.i, ir.a, 0x200000, "6");
                    in0.h = 14400000;
                    if(in0.g == null) {
                        hu hu0 = new hu(new hw(new hx()));
                        jc jc0 = new jc();
                        String s = new String(gy.a(10));
                        Object[] arr_object = {gc.f(this.a), gg.w(this.a), gg.n(this.a), gg.i(this.a), gg.a(), Build.MANUFACTURER, Build.DEVICE, gg.y(this.a), gc.c(this.a), Build.MODEL, gc.d(this.a), gc.b(this.a)};
                        in0.g = new iy(new ix(this.a, jc0, hu0, s, arr_object));
                    }
                    if(TextUtils.isEmpty(in0.i)) {
                        in0.i = "fKey";
                    }
                    int v = in0.h;
                    String s1 = in0.i;
                    je je0 = new je(this.a, ir.b, ir.b() * 0x400, ir.c * 0x400, "offLocKey");
                    in0.f = new jg(this.a, v, s1, je0);
                    io.a(in0);
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "ofm", "uold");
                }
            }
        }

    }

    public static void a(iq iq0, Context context0) {

        final class com.amap.api.mapcore.util.ir.1 implements Runnable {
            final Context a;
            final iq b;

            com.amap.api.mapcore.util.ir.1(Context context0, iq iq0) {
                this.a = context0;
                this.b = iq0;
                super();
            }

            @Override
            public void run() {
                Class class0;
                try {
                    class0 = ir.class;
                    __monitor_enter(class0);
                }
                catch(Throwable throwable0) {
                    goto label_13;
                }
                try {
                    in in0 = iu.a(ir.d);
                    iu.a(this.a, in0, "f", ir.a, 0x200000, "6");
                    if(in0.e == null) {
                        in0.e = new hu(new hw(new hx(new hw())));
                    }
                    io.a("1710882386350", this.b.a(), in0);
                    __monitor_exit(class0);
                    return;
                label_10:
                    __monitor_exit(class0);
                }
                catch(Throwable throwable1) {
                    goto label_10;
                }
                try {
                    throw throwable1;
                }
                catch(Throwable throwable0) {
                }
            label_13:
                hd.c(throwable0, "ofm", "aple");
            }
        }

    }

    static int b() {
        return ir.e;
    }
}

