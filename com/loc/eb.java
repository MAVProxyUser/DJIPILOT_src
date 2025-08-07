package com.loc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

public final class eb {
    private ds A;
    WifiManager a;
    ArrayList b;
    ArrayList c;
    static long d;
    static long e;
    static long f;
    public static long g;
    static long h;
    Context i;
    boolean j;
    StringBuilder k;
    boolean l;
    boolean m;
    boolean n;
    String o;
    TreeMap p;
    public boolean q;
    public boolean r;
    public static HashMap s;
    public static long t;
    static int u;
    ConnectivityManager v;
    public static long w;
    volatile boolean x;
    private volatile WifiInfo y;
    private long z;

    static {
    }

    public eb(Context context0, WifiManager wifiManager0) {
    }

    private static boolean a(int v) {
    }

    public static boolean a(WifiInfo wifiInfo0) {
    }

    public final ArrayList a() {
    }

    public final void a(ds ds0) {
    }

    public final void a(boolean z) {
    }

    public final void a(boolean z, boolean z1, boolean z2, long v) {
        this.l = z;
        this.m = z1;
        this.n = z2;
        if(v < 10000L) {
            this.z = 10000L;
            return;
        }
        this.z = v;
    }

    public final boolean a(ConnectivityManager connectivityManager0) {
        WifiManager wifiManager0 = this.a;
        if(wifiManager0 == null) {
            return false;
        }
        try {
            if(et.a(connectivityManager0.getActiveNetworkInfo()) == 1) {
                return eb.a(wifiManager0.getConnectionInfo());
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
        return false;
    }

    public static long b() {
    }

    public final void b(boolean z) {
    }

    private void c(boolean z) {
    }

    public final WifiInfo c() {
    }

    public final String d() {
    }

    public final ArrayList e() {
    }

    public final void f() {
    }

    public final void g() {
    }

    public final void h() {
    }

    public final void i() {
    }

    public final void j() {
    }

    public final WifiInfo k() {
    }

    public final boolean l() {
    }

    public final String m() {
    }

    public final void n() {
    }

    public static String o() {
    }

    private List p() {
    }

    private void q() {
    }

    private boolean r() {
    }
}

