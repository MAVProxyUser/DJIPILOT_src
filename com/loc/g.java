package com.loc;

import android.content.Context;
import android.location.GpsStatus.Listener;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption.AMapLocationMode;
import com.amap.api.location.AMapLocationClientOption.GeoLanguage;
import com.amap.api.location.AMapLocationClientOption;

public final class g {
    static final class a implements LocationListener {
        private g a;

        a(g g0) {
        }

        final void a() {
            this.a = null;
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

    private long A;
    private int B;
    private int C;
    private GpsStatus D;
    private GpsStatus.Listener E;
    private String F;
    private boolean G;
    private int H;
    private boolean I;
    Handler a;
    LocationManager b;
    AMapLocationClientOption c;
    long d;
    boolean e;
    dv f;
    int g;
    int h;
    AMapLocation i;
    static AMapLocation j;
    static long k;
    static Object l;
    long m;
    float n;
    Object o;
    Object p;
    static long q;
    GeoLanguage r;
    boolean s;
    static boolean t;
    static boolean u;
    long v;
    int w;
    LocationListener x;
    public AMapLocation y;
    private Context z;

    static {
    }

    public g(Context context0, Handler handler0) {
    }

    static GpsStatus a(g g0) {
    }

    static GpsStatus a(g g0, GpsStatus gpsStatus0) {
        g0.D = gpsStatus0;
        return gpsStatus0;
    }

    private void a(int v, int v1, String s, long v2) {
    }

    private void a(AMapLocation aMapLocation0) {
        if(aMapLocation0.getErrorCode() == 15 && !AMapLocationMode.Device_Sensors.equals(this.c.getLocationMode())) {
            return;
        }
        if((this.c.getLocationMode().equals(AMapLocationMode.Device_Sensors)) && ((this.c.getDeviceModeDistanceFilter() > 0.0f))) {
            this.b(aMapLocation0);
            return;
        }
        if(et.b() - this.v >= this.c.getInterval() - 200L) {
            this.v = et.b();
            this.b(aMapLocation0);
        }
    }

    static void a(g g0, int v) {
    }

    static void a(g g0, Location location0) {
    }

    static void a(g g0, String s) {
    }

    private static boolean a(LocationManager locationManager0) {
    }

    private boolean a(String s) {
    }

    public final AMapLocation a(AMapLocation aMapLocation0, String s) {
    }

    public final void a() {
        LocationManager locationManager0 = this.b;
        if(locationManager0 == null) {
            return;
        }
        try {
            if(this.x != null) {
                locationManager0.removeUpdates(this.x);
                ((a)this.x).a();
                this.x = null;
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(this.E != null) {
                this.b.removeGpsStatusListener(this.E);
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(this.a != null) {
                this.a.removeMessages(8);
            }
        }
        catch(Throwable unused_ex) {
        }
        this.C = 0;
        this.A = 0L;
        this.v = 0L;
        this.d = 0L;
        this.B = 0;
        this.w = 0;
        this.f.a();
        this.i = null;
        this.m = 0L;
        this.n = 0.0f;
        this.F = null;
        this.I = false;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption0) {
    }

    static int b(g g0, int v) {
    }

    private void b(AMapLocation aMapLocation0) {
        if(this.a != null) {
            Message message0 = Message.obtain();
            message0.obj = aMapLocation0;
            message0.what = 2;
            this.a.sendMessage(message0);
        }
    }

    public final boolean b() {
    }

    public final int c() {
    }

    public final int d() {
        return this.C;
    }

    private static boolean e() {
        try {
            return ((Boolean)eq.a("com.amap.api.navi.AMapNavi", "isNaviStarted", null, null)).booleanValue();
        }
        catch(Throwable unused_ex) {
            return false;
        }
    }

    private AMapLocation f() {
    }

    final class com.loc.g.1 implements GpsStatus.Listener {
        final g a;

        com.loc.g.1(g g0) {
        }

        @Override  // android.location.GpsStatus$Listener
        public final void onGpsStatusChanged(int v) {
        }
    }

}

