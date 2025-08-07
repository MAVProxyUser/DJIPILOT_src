package dji.pilot.flyforbid.location;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;

public class DJILocationManagerCompat {
    public interface CustomLocationListener {
        void onLocationChanged(Location arg1);
    }

    class LocationListener implements android.location.LocationListener {
        final DJILocationManagerCompat lxA;
        Location mLastLocation;
        String mProvider;
        boolean mValid;

        public LocationListener(DJILocationManagerCompat dJILocationManagerCompat0, String s) {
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
    private LocationListener[] lxy;
    private CustomLocationListener lxz;
    private Context mContext;
    private LocationManager mLocationManager;
    private boolean mRecordLocation;

    public DJILocationManagerCompat(Context context0) {
    }

    static CustomLocationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILocationManagerCompat dJILocationManagerCompat0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomLocationListener dJILocationManagerCompat$CustomLocationListener0) {
        this.lxz = dJILocationManagerCompat$CustomLocationListener0;
    }

    public void dispose() {
        this.mContext = null;
    }

    public Location getCurrentLocation() {
    }

    public void recordLocation(boolean z) {
        if(this.mRecordLocation != z) {
            this.mRecordLocation = z;
            if(z) {
                this.startReceivingLocationUpdates();
                return;
            }
            this.stopReceivingLocationUpdates();
        }
    }

    private void startReceivingLocationUpdates() {
    }

    private void stopReceivingLocationUpdates() {
    }
}

