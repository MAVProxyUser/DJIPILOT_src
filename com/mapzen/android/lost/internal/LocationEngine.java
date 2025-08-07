package com.mapzen.android.lost.internal;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Looper;
import com.mapzen.android.lost.api.LocationAvailability;
import com.mapzen.android.lost.api.LocationRequest;
import java.util.List;

public abstract class LocationEngine {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwww(Location arg1);

        void ss(String arg1);

        void st(String arg1);
    }

    private final Context context;
    private final Callback isf;
    private LocationRequestUnbundled isg;

    public LocationEngine(Context context0, Callback locationEngine$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationRequest locationRequest0) {
    }

    public void cCr() {
    }

    protected Callback cCs() {
    }

    protected LocationRequestUnbundled cCt() {
    }

    protected LocationAvailability cCu() {
        LocationManager locationManager0 = (LocationManager)this.context.getSystemService("location");
        boolean z = locationManager0.isProviderEnabled("gps");
        boolean z1 = locationManager0.isProviderEnabled("network");
        return new LocationAvailability((z) && locationManager0.getLastKnownLocation("gps") != null || (z1) && locationManager0.getLastKnownLocation("network") != null);
    }

    protected abstract void disable();

    public void ec(List list0) {
    }

    protected abstract void enable();

    protected Context getContext() {
    }

    public abstract Location getLastLocation();

    protected Looper getLooper() {
    }

    public abstract boolean isProviderEnabled(String arg1);
}

