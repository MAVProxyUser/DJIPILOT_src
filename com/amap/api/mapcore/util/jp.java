package com.amap.api.mapcore.util;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

public final class jp {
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

    public jp(Context context0, WifiManager wifiManager0) {
    }

    private static boolean a(int v) {
    }

    public static boolean a(WifiInfo wifiInfo0) {
    }

    public final ArrayList a() {
        if(this.b == null) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList();
        if(!this.b.isEmpty()) {
            arrayList0.addAll(this.b);
        }
        return arrayList0;
    }

    public final void a(boolean z) {
        Context context0 = this.i;
        if((ju.a()) && (this.n) && this.a != null && context0 != null && (z)) {
            if(jz.c() <= 17) {
                return;
            }
            ContentResolver contentResolver0 = context0.getContentResolver();
            try {
                if(((int)(((Integer)jx.a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver0, "wifi_scan_always_enabled"}, new Class[]{ContentResolver.class, String.class})))) != 0) {
                    return;
                }
                jx.a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver0, "wifi_scan_always_enabled", ((int)1)}, new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
            catch(Throwable throwable0) {
                jv.a(throwable0, "WifiManagerWrapper", "enableWifiAlwaysScan");
            }
            return;
        }
    }

    public final boolean a(ConnectivityManager connectivityManager0) {
    }

    public final void b() {
    }

    public final void b(boolean z) {
    }

    public final void c() {
    }

    public final void c(boolean z) {
    }

    private void d(boolean z) {
        if(this.b != null && !this.b.isEmpty()) {
            if(jz.b() - jp.g > 3600000L) {
                this.b();
            }
            if(this.p == null) {
                this.p = new TreeMap(Collections.reverseOrder());
            }
            this.p.clear();
            if((this.r) && (z)) {
                try {
                    this.c.clear();
                }
                catch(Throwable unused_ex) {
                }
            }
            int v = this.b.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ScanResult scanResult0 = (ScanResult)this.b.get(v1);
                if((jz.a((scanResult0 == null ? "" : scanResult0.BSSID))) && (v <= 20 || (jp.a(scanResult0.level)))) {
                    if((this.r) && (z)) {
                        try {
                            ku ku0 = new ku(false);
                            ku0.b = scanResult0.SSID;
                            ku0.d = scanResult0.frequency;
                            ku0.e = scanResult0.timestamp;
                            ku0.a = ku.a(scanResult0.BSSID);
                            ku0.c = (short)scanResult0.level;
                            if(Build.VERSION.SDK_INT >= 17) {
                                long v2 = scanResult0.timestamp / 1000L;
                                ku0.g = (short)(((int)((SystemClock.elapsedRealtime() - v2) / 1000L)));
                                if(ku0.g < 0) {
                                    ku0.g = 0;
                                }
                            }
                            ku0.f = System.currentTimeMillis();
                            this.c.add(ku0);
                        }
                        catch(Throwable unused_ex) {
                        }
                    }
                    if(TextUtils.isEmpty(scanResult0.SSID)) {
                        scanResult0.SSID = "unkwn";
                    }
                    else if(!"<unknown ssid>".equals(scanResult0.SSID)) {
                        scanResult0.SSID = String.valueOf(v1);
                    }
                    this.p.put(Integer.valueOf(scanResult0.level * 25 + v1), scanResult0);
                }
            }
            this.b.clear();
            for(Object object0: this.p.values()) {
                this.b.add(((ScanResult)object0));
            }
            this.p.clear();
        }
    }

    public final void d() {
    }

    private void e(boolean z) {
        this.l = z;
        this.m = true;
        this.n = true;
        this.z = 30000L;
    }

    public final boolean e() {
    }

    public final WifiInfo f() {
        this.y = this.k();
        return this.y;
    }

    public final boolean g() {
    }

    public final void h() {
    }

    public static String i() {
        return "1710882591283";
    }

    private List j() {
    }

    private WifiInfo k() {
        try {
            if(this.a != null) {
                return this.a.getConnectionInfo();
            }
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "WifiManagerWrapper", "getConnectionInfo");
        }
        return null;
    }

    private int l() {
    }

    private boolean m() {
    }

    private boolean n() {
    }

    private boolean o() {
    }

    private void p() {
    }

    private void q() {
    }

    private void r() {
    }

    private boolean s() {
    }
}

