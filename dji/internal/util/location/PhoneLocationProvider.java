package dji.internal.util.location;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;

public class PhoneLocationProvider {
    public interface CustomLocationListener {
        void onLocationChanged(Location arg1);
    }

    class LocationListener implements android.location.LocationListener {
        Location mLastLocation;
        String mProvider;
        boolean mValid;

        public LocationListener(PhoneLocationProvider phoneLocationProvider0, String s) {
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
    private Context mContext;
    private CustomLocationListener mCustomLocationListener;
    LocationListener[] mLocationListeners;
    private LocationManager mLocationManager;
    private boolean mRecordLocation;

    public PhoneLocationProvider(Context context0) {
    }

    static CustomLocationListener access$000(PhoneLocationProvider phoneLocationProvider0) {
    }

    public Location getCurrentLocation() {
    }

    public void recordLocation(boolean z) {
    }

    public void setCustomLocationListener(CustomLocationListener phoneLocationProvider$CustomLocationListener0) {
    }

    private void startReceivingLocationUpdates() {
    }

    private void stopReceivingLocationUpdates() {
    }
}

