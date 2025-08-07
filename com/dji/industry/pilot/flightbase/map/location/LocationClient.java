package com.dji.industry.pilot.flightbase.map.location;

import android.location.Location;
import android.os.Bundle;
import com.dji.industry.pandora.utils.BackgroundUtil;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.DJILocationManager;
import com.dji.mapkit.lbs.listener.DJILocationListener;
import com.dji.mapkit.lbs.listener.FallbackListener;
import java.util.List;

public class LocationClient implements DJILocationListener, FallbackListener {
    private static final boolean DEBUG;
    private static final String TAG;
    private static LocationClient dJN;
    private DJILocationManager dJO;
    private final List dJP;

    static {
        LocationClient.TAG = "LocationClient";
        LocationClient.DEBUG = false;
    }

    public Location Illlllllllllllllllllll() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationChangedListener onLocationChangedListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationClient locationClient0, String s) {
        locationClient0.eW(s);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationChangedListener onLocationChangedListener0) {
    }

    private void ayZ() {
    }

    private void aza() {
    }

    public boolean azb() {
    }

    public boolean azc() {
    }

    public boolean azd() {
    }

    private boolean aze() {
    }

    @Override  // com.dji.mapkit.lbs.listener.FallbackListener
    public void azf() {
    }

    private void eW(String s) {
    }

    public static LocationClient getInstance() {
    }

    public void onEvent3BackgroundThread(BackgroundUtil backgroundUtil0) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onLocationChanged(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onLocationFailed(int v) {
    }

    public void onMapSwitchChanged(Integer integer0) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProcessTypeChanged(int v) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProviderDisabled(String s) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProviderEnabled(String s) {
        this.eW("onProviderEnabled: " + s);
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onStatusChanged(String s, int v, Bundle bundle0) {
    }
}

