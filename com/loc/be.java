package com.loc;

import android.content.Context;
import java.lang.ref.WeakReference;

public class be {
    static int a;
    static boolean b;
    static int c;
    private static WeakReference d;
    private static int e;

    static {
    }

    static WeakReference a() {
    }

    public static void a(int v, boolean z, int v1) {
        Class class0 = be.class;
        __monitor_enter(class0);
        be.a = v;
        be.b = z;
        if(v1 < 10 || v1 > 100) {
            v1 = 20;
        }
        be.c = v1;
        if(v1 / 5 > be.e) {
            be.e = be.c / 5;
        }
        __monitor_exit(class0);
    }

    public static void a(Context context0) {
        ab.d().submit(new Runnable(context0) {
            final Context a;

            @Override
            public final void run() {
            }
        });
    }

    public static void a(bd bd0, Context context0) {

        final class com.loc.be.1 implements Runnable {
            final Context a;
            final bd b;

            com.loc.be.1(Context context0, bd bd0) {
            }

            @Override
            public final void run() {
            }
        }

    }

    static int b() {
    }
}

