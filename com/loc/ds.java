package com.loc;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import android.os.Handler;
import java.util.ArrayList;
import java.util.List;

public final class ds implements do {
    static final class a implements LocationListener {
        private ds a;

        a(ds ds0) {
        }

        final void a() {
            this.a = null;
        }

        final void a(ds ds0) {
        }

        @Override  // android.location.LocationListener
        public final void onLocationChanged(Location location0) {
        }

        @Override  // android.location.LocationListener
        public final void onProviderDisabled(String s) {
        }

        @Override  // android.location.LocationListener
        public final void onProviderEnabled(String s) {
        }

        @Override  // android.location.LocationListener
        public final void onStatusChanged(String s, int v, Bundle bundle0) {
        }
    }

    Context a;
    eb b;
    ea c;
    cy d;
    bb e;
    private ArrayList f;
    private Handler g;
    private LocationManager h;
    private a i;
    private volatile boolean j;
    private static long k;

    static {
    }

    ds(Context context0) {
    }

    static long a(long v) {
        ds.k = v;
        return v;
    }

    static ArrayList a(ds ds0) {
    }

    static List a(as as0, bb bb0, List list0, byte[] arr_b) {
        return ds.b(as0, bb0, list0, arr_b);
    }

    static void a(as as0, List list0) {
    }

    private static byte[] a(int v) {
    }

    @Override  // com.loc.do
    public final dn a(dm dm0) {
    }

    final void a() {
    }

    public final void a(ea ea0, eb eb0, Handler handler0) {
    }

    private static List b(as as0, bb bb0, List list0, byte[] arr_b) {
    }

    static void b(ds ds0) {
    }

    private static byte[] b(int v) {
    }

    public final void b() {
        try {
            if(this.d != null && this.b != null) {
                cy.b(this.b.a());
                return;
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "cl", "upw");
            return;
        }
    }

    public final void c() {
    }

    public final void d() {

        final class com.loc.ds.2 implements Runnable {
            final ds a;

            com.loc.ds.2(ds ds0) {
            }

            @Override
            public final void run() {
            }
        }

    }

    static byte[] e() {
    }

    private void f() {
    }

    final class com.loc.ds.1 implements Runnable {
        final Location a;
        final ds b;

        com.loc.ds.1(ds ds0, Location location0) {
        }

        @Override
        public final void run() {
            try {
                Bundle bundle0 = this.a.getExtras();
                int v = bundle0 == null ? 0 : bundle0.getInt("satellites");
                if(et.a(this.a, v)) {
                    return;
                }
                if(this.b.b != null && !this.b.b.r) {
                    this.b.b.f();
                }
                ArrayList arrayList0 = this.b.b.a();
                List list0 = this.b.c.a();
                com.loc.cc.a cc$a0 = new com.loc.cc.a();
                dg dg0 = new dg();
                dg0.i = this.a.getAccuracy();
                dg0.f = this.a.getAltitude();
                dg0.d = this.a.getLatitude();
                dg0.h = this.a.getBearing();
                dg0.e = this.a.getLongitude();
                dg0.j = this.a.isFromMockProvider();
                dg0.a = this.a.getProvider();
                dg0.g = this.a.getSpeed();
                dg0.l = (byte)v;
                dg0.b = System.currentTimeMillis();
                dg0.c = this.a.getTime();
                dg0.k = this.a.getTime();
                cc$a0.a = dg0;
                cc$a0.b = arrayList0;
                WifiInfo wifiInfo0 = this.b.b.c();
                if(wifiInfo0 != null) {
                    cc$a0.c = dh.a(wifiInfo0.getBSSID());
                }
                cc$a0.d = eb.w;
                cc$a0.f = this.a.getTime();
                cc$a0.g = (byte)n.q(this.b.a);
                cc$a0.h = n.v(this.b.a);
                cc$a0.e = this.b.b.q;
                cc$a0.j = et.a(this.b.a);
                cc$a0.i = list0;
                ce ce0 = cy.a(cc$a0);
                if(ce0 == null) {
                    return;
                }
                ds.a(this.b).add(ce0);
                if(ds.a(this.b).size() >= 5) {
                    ds.b(this.b);
                }
                this.b.d();
            }
            catch(Throwable throwable0) {
                en.a(throwable0, "cl", "coll");
            }
        }
    }

}

