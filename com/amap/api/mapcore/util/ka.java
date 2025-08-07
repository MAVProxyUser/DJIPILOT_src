package com.amap.api.mapcore.util;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.amap.api.maps.CoordinateConverter;
import com.autonavi.amap.mapcore.Inner_3dMap_location;

public final class ka {
    Context a;
    LocationManager b;
    volatile long c;
    volatile boolean d;
    boolean e;
    volatile Inner_3dMap_location f;
    Object g;
    boolean h;
    boolean i;
    LocationListener j;

    public ka(Context context0) {
        this.c = 0L;
        this.d = false;
        this.e = false;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.j = new LocationListener() {
            final ka a;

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
        };
        if(context0 == null) {
            return;
        }
        this.a = context0;
        this.e();
        if(this.g == null && !this.i) {
            Object object0 = this.h ? new CoordinateConverter(context0) : Class.forName("com.amap.api.maps2d.CoordinateConverter").getConstructor().newInstance();
            this.g = object0;
            if(context0 == null) {
                this.i = true;
            }
        }
        if(this.b == null) {
            this.b = (LocationManager)this.a.getSystemService("location");
        }
    }

    public final void a() {
    }

    public final void b() {
    }

    public final boolean c() {
    }

    public final Inner_3dMap_location d() {
    }

    private void e() {
    }

    private void f() {
    }

    private void g() {
    }
}

