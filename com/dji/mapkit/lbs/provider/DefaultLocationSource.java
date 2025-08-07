package com.dji.mapkit.lbs.provider;

import android.content.Context;
import android.location.GpsStatus.Listener;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import com.dji.mapkit.lbs.helper.UpdateRequest;
import com.dji.mapkit.lbs.helper.continuoustask.ContinuousTask.ContinuousTaskRunner;
import com.dji.mapkit.lbs.helper.continuoustask.ContinuousTask;

class DefaultLocationSource {
    static final String gYg;
    private UpdateRequest gYh;
    private ContinuousTask gYi;
    private LocationManager locationManager;
    private Context mContext;

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationListener locationListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GpsStatus.Listener gpsStatus$Listener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationListener locationListener0) {
        this.gYh = new UpdateRequest(this.locationManager, locationListener0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContinuousTaskRunner continuousTask$ContinuousTaskRunner0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, long v, float f) {
    }

    void bUe() {
    }

    void bUf() {
        this.gYi.stop();
        this.gYi = null;
    }

    boolean bUg() {
    }

    boolean bUh() {
    }

    LocationManager bUi() {
    }

    ContinuousTask bUj() {
    }

    UpdateRequest bUk() {
        return this.gYh;
    }

    void bo(Context context0) {
    }

    Location getLastKnownLocation(String s) {
    }

    boolean isProviderEnabled(String s) {
    }

    void removeGpsStatusListener(GpsStatus.Listener gpsStatus$Listener0) {
    }
}

