package dji.waypointv2.natives.data;

import dji.internal.mission.abstraction.waypoint.WaypointAbstractionDataHolder;
import dji.midware.data.config.P3.ProductType;
import dji.sdksharedlib.extension.CacheHelper;

public class DataProvider {
    public interface BoolCallback {
        void onCallback(boolean arg1, long arg2);
    }

    public static class GimbalAttitudeInfo {
        public float pitch;
        public float roll;
        public float yaw;

        public GimbalAttitudeInfo(float f, float f1, float f2) {
        }
    }

    public interface LinkReverseCallback {
        void onCallback(boolean arg1, long arg2);
    }

    public static class Location {
        public double altitude;
        public double latitude;
        public double longitude;

        public Location(double f, double f1, double f2) {
        }
    }

    public static class Point {
        public float x;
        public float y;

        public Point(float f, float f1) {
        }
    }

    public static final int WAYPOINT_V2_VERSION;
    protected static WaypointAbstractionDataHolder previousDataHolder;
    public static long sCurDeviceId;

    static {
    }

    private static int getCameraComponentIndex(int v) {
        if(v == 0) {
            return 0;
        }
        return v == 1 ? 1 : 4;
    }

    public static int getConnectProductType(long v) {
    }

    public static boolean isCurDeviceIdValid() {
    }

    public static boolean isDeviceConnected(long v) {
    }

    public static boolean isDeviceMotorOn(long v) {
    }

    public static boolean isSupportWPV2(long v) {
    }

    public static void onActionStateCallback(long v, byte[] arr_b) {
    }

    public static float onAircraftYawCallback(long v) {
        return v == DataProvider.sCurDeviceId ? CacheHelper.toFloat(CacheHelper.AG("CompassHeading")) : ((float)ProductType.None.value());
    }

    public static Point onCameraFocusCallback(long v, long v1, long v2) {
    }

    public static int onCameraTypeCallback(long v, int v1, int v2) {
    }

    public static float onCameraZoomCallback(long v, long v1, long v2) {
    }

    public static float onDeviceCameraAFCallback(long v, int v1, int v2) {
        return v == DataProvider.sCurDeviceId ? ((float)CacheHelper.toInt(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataProvider.getCameraComponentIndex(v1), v2, "FocusRingValue"))) : 0.0f;
    }

    public static int onDeviceGimbalSenderCallback(long v, int v1, int v2) {
        return v == DataProvider.sCurDeviceId ? v1 : 0;
    }

    public static boolean onDeviceSupportSDRCallback(long v) {
    }

    public static GimbalAttitudeInfo onGimbalAttitudeCallback(long v, long v1, long v2) {
    }

    public static Location onHomeLocationAndTakeOffAltitudeCallback(long v) {
    }

    public static Location onLocationCallback(long v) {
    }

    public static void onV1WaypointStateCallback(long v, byte[] arr_b) {
    }

    public static void onWaypointStateCallback(long v, byte[] arr_b) {
    }

    class dji.waypointv2.natives.data.DataProvider.1 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$PlatformType;
        static final int[] $SwitchMap$dji$waypointv2$common$waypointv1$V1AbstractionEvent;

        static {
        }
    }

}

