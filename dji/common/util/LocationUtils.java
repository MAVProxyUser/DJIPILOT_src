package dji.common.util;

import android.location.Location;
import android.location.LocationManager;
import androidx.core.content.ContextCompat;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.model.LocationCoordinate2D;
import dji.log.DJILog;

public class LocationUtils {
    private static final String TAG;
    private static Location currentBestLocation;
    private static LocationManager locationManager;

    static {
    }

    public static double DegreeToRadian(double f) {
        return f * 3.141593 / 180.0;
    }

    public static boolean checkLocationPermission() {
        try {
            return ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(32061.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0;
        }
        catch(Exception exception0) {
            DJILog.e("LocationUtils", DJILog.exceptionToString(exception0), new Object[0]);
            return false;
        }
    }

    public static boolean checkValidGPSCoordinate(double f, double f1) {
        return ((long)f) >= 0xC056800000000000L && ((long)f) <= 0x4056800000000000L && ((f1 >= -180.0)) && ((f1 <= 180.0));
    }

    private static double degreeToRadius(double f) {
        return f * 0.017453;
    }

    public static float getDistance(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static double getDistanceInMeterFromTwoGPSLocations(double f, double f1, double f2, double f3) {
    }

    public static Location getLastBestLocation() {
    }

    public static double gps2m(double f, double f1, double f2, double f3) {
        double f4 = Math.toRadians(f2 - f) / 2.0;
        double f5 = Math.toRadians(f3 - f1) / 2.0;
        double f6 = Math.sin(f4) * Math.sin(f4) + Math.cos(Math.toRadians(f)) * Math.cos(Math.toRadians(f2)) * Math.sin(f5) * Math.sin(f5);
        return (double)(((float)(Math.atan2(Math.sqrt(f6), Math.sqrt(1.0 - f6)) * 2.0 * 6371000.0)));
    }

    public static double gps2m(double f, double f1, double f2, double f3, double f4, double f5) {
    }

    public static double gps2m(LocationCoordinate2D locationCoordinate2D0, double f, LocationCoordinate2D locationCoordinate2D1, double f1) {
    }

    public static double gps2m(LocationCoordinate2D locationCoordinate2D0, LocationCoordinate2D locationCoordinate2D1) {
    }

    public static boolean isInUSA() {
    }

    public static boolean isLocationEnabled() {
    }

    public static double radianToDegree(double f) {
    }

    public static boolean validateLatitude(double f) {
    }

    public static boolean validateLongitude(double f) {
        return ((long)f) > 0x4066800000000000L || ((long)f) < 0xC066800000000000L;
    }
}

