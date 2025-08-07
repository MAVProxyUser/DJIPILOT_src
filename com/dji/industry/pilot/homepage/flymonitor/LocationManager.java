package com.dji.industry.pilot.homepage.flymonitor;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;

public class LocationManager {
    public interface CustomLocationListener {
        void onLocationChanged(Location arg1);
    }

    class LocationListener implements android.location.LocationListener {
        final LocationManager eHJ;
        Location mLastLocation;
        String mProvider;
        boolean mValid;

        public LocationListener(LocationManager locationManager0, String s) {
        }

        public Location current() {
        }

        @Override  // android.location.LocationListener
        public void onLocationChanged(Location location0) {
        }

        @Override  // android.location.LocationListener
        public void onProviderDisabled(String s) {
        }

        @Override  // android.location.LocationListener
        public void onProviderEnabled(String s) {
        }

        @Override  // android.location.LocationListener
        public void onStatusChanged(String s, int v, Bundle bundle0) {
        }
    }

    private static final String TAG;
    LocationListener[] eHH;
    private CustomLocationListener eHI;
    private Context mContext;
    private android.location.LocationManager mLocationManager;
    private boolean mRecordLocation;

    public LocationManager(Context context0) {
    }

    static CustomLocationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationManager locationManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomLocationListener locationManager$CustomLocationListener0) {
    }

    public void dispose() {
    }

    public Location getCurrentLocation() {
    }

    public void recordLocation(boolean z) {
    }

    private void startReceivingLocationUpdates() {
    }

    private void stopReceivingLocationUpdates() {
    }
}

