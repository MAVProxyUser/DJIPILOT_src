package dji.common.util;

import android.content.Context;
import android.location.LocationListener;
import android.location.LocationManager;

public class MobileGPSLocationUtil {
    private static final long MIN_DISTANCE_CHANGE_FOR_UPDATES;
    private static final long MIN_TIME_BW_UPDATES;
    private static final String TAG;
    private Context activityContext;
    private LocationListener locationListener;
    private LocationManager locationManager;

    public MobileGPSLocationUtil(Context context0, LocationListener locationListener0) {
        this.activityContext = context0;
        this.locationListener = locationListener0;
    }

    public void startUpdateLocation() {
    }

    public void stopUpdateLocation() {
    }
}

