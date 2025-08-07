package com.loc;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.List;

public class ac {
    private static WeakReference a;
    private static boolean b;
    private static WeakReference c;
    private static WeakReference d;
    private static String[] e;
    private static int f;
    private static boolean g;
    private static int h;
    private static t i;

    static {
        ac.e = new String[10];
    }

    private static t a(Context context0, String s) {
    }

    private static String a(List list0) {
    }

    static WeakReference a() {
    }

    static void a(Context context0) {
    }

    private static void a(Context context0, bu bu0, String s) {

        final class com.loc.ac.1 implements Runnable {
            final Context a;
            final String b;
            final bu c;

            com.loc.ac.1(Context context0, String s, bu bu0) {
            }

            @Override
            public final void run() {
            }
        }

    }

    private static void a(Context context0, t t0, int v, String s, String s1) {
    }

    public static void a(Context context0, Throwable throwable0, int v, String s, String s1) {
    }

    static void a(t t0, Context context0, String s, String s1) {
    }

    private static boolean a(t t0) {
    }

    private static String b() {
    }

    static void b(Context context0) {
    }

    static void c(Context context0) {
    }

    static void d(Context context0) {
        if(ac.d == null || ac.d.get() == null) {
            ac.d = new WeakReference(new bt(context0, 3600000, "gKey", new bv(context0)));
        }
        ac.a(context0, ((bu)ac.d.get()), "b");
    }
}

