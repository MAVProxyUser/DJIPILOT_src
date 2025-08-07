package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

class TwilightManager {
    static class TwilightState {
        boolean cK;
        long cM;
        long cN;
        long cO;
        long cP;
        long cQ;

    }

    private static final String TAG;
    private static final int cG;
    private static final int cH;
    private static TwilightManager cI;
    private final TwilightState cJ;
    private final Context mContext;
    private final LocationManager mLocationManager;

    TwilightManager(Context context0, LocationManager locationManager0) {
    }

    private boolean Illllllllllllllllllll() {
    }

    private Location Illlllllllllllllllllll() {
    }

    boolean Illllllllllllllllllllll() {
        TwilightState twilightManager$TwilightState0 = this.cJ;
        if(this.Illllllllllllllllllll()) {
            return twilightManager$TwilightState0.cK;
        }
        Location location0 = this.Illlllllllllllllllllll();
        if(location0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location0);
            return twilightManager$TwilightState0.cK;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int v = Calendar.getInstance().get(11);
        return v < 6 || v >= 22;
    }

    static TwilightManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    private Location Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TwilightManager twilightManager0) {
    }
}

