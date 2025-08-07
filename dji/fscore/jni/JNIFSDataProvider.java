package dji.fscore.jni;

import android.content.Context;
import android.location.Location;
import com.dji.mapkit.core.models.DJILatLng;
import dji.flyforbid.reflect.FlyForbidInjectManager;
import dji.flyforbid.reflect.FlyForbidToP3Injectable;
import dji.midware.data.forbid.util.FlyfrbSupportUtil;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataADSBGetPushUnlockInfo;
import dji.midware.data.model.P3.DataFlycPushForbidDataInfos;
import dji.nfz.AccManager;
import dji.pilot.flyforbid.location.DJILocationManagerCompat.CustomLocationListener;
import dji.pilot.flyforbid.location.DJILocationManagerCompat;
import java.util.List;

public class JNIFSDataProvider {
    public static class LatLngJni {
        public double lat;
        public double lng;

        public LatLngJni() {
            this.lat = 0.0;
            this.lng = 0.0;
        }

        @Override
        public String toString() {
        }
    }

    static class LazyHolder {
        private static final JNIFSDataProvider INSTANCE;

        static {
        }

        static JNIFSDataProvider access$100() {
        }
    }

    private static final int FIX_FLYC_VERSION_FOR_FLYSAFE_JNI;
    private Location mCurPhoneLoc;
    private DJILocationManagerCompat mGoLocationMgr;

    private JNIFSDataProvider(Context context0) {

        class dji.fscore.jni.JNIFSDataProvider.1 implements CustomLocationListener {
            dji.fscore.jni.JNIFSDataProvider.1(JNIFSDataProvider jNIFSDataProvider0) {
            }

            @Override  // dji.pilot.flyforbid.location.DJILocationManagerCompat$CustomLocationListener
            public void onLocationChanged(Location location0) {
            }
        }

    }

    JNIFSDataProvider(Context context0, dji.fscore.jni.JNIFSDataProvider.1 jNIFSDataProvider$10) {
    }

    public static boolean IsApplicationSupportV0TFRJni() {
        return false;
    }

    static Location access$202(JNIFSDataProvider jNIFSDataProvider0, Location location0) {
        jNIFSDataProvider0.mCurPhoneLoc = location0;
        return location0;
    }

    public static String getAppVersionJni() {
    }

    public static String getCountryCodeJni() {
    }

    private Location getCurPhoneLoc() {
    }

    public static LatLngJni getDeviceLocationJni() {
        DJILatLng dJILatLng0 = JNIFSEventManager.getInstance().getCurUavLoc();
        LatLngJni jNIFSDataProvider$LatLngJni0 = new LatLngJni();
        jNIFSDataProvider$LatLngJni0.lat = dJILatLng0.getLatitude();
        jNIFSDataProvider$LatLngJni0.lng = dJILatLng0.getLongitude();
        return jNIFSDataProvider$LatLngJni0;
    }

    public static int getDeviceRcModeJni() {
    }

    public static String getEmailJni() {
        return AccManager.dKl();
    }

    public static int getFlycProtocolVersionJni() {
        return 11;
    }

    public static String getFlycSnJni() {
    }

    public static JNIFSDataProvider getInstance() {
    }

    public static LatLngJni getPhoneGpsJni() {
        Location location0 = JNIFSDataProvider.getInstance().getCurPhoneLoc();
        LatLngJni jNIFSDataProvider$LatLngJni0 = new LatLngJni();
        if(location0 != null) {
            jNIFSDataProvider$LatLngJni0.lat = location0.getLatitude();
            jNIFSDataProvider$LatLngJni0.lng = location0.getLongitude();
        }
        return jNIFSDataProvider$LatLngJni0;
    }

    public static String getPlatformStrJni() {
    }

    public static int getTFRDataTypeJni() {
    }

    public static String getTokenJni() {
    }

    public static String getUIDJni() {
    }

    private static int[] getUnlockedAreaIdsJni() {
        List list0 = DataADSBGetPushUnlockInfo.getInstance().getUnlockAreaIds();
        int v = list0.size();
        int[] arr_v = new int[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_v[v1] = (int)(((Integer)list0.get(v1)));
        }
        return arr_v;
    }

    public static boolean isDeviceConnectedJni() {
        return ServiceManager.getInstance() == null ? false : ServiceManager.getInstance().isRemoteOK();
    }

    public static boolean isDeviceSupportGeoJni() {
        return FlyfrbSupportUtil.isSupportGeoFlyforbid();
    }

    public static boolean isInGohomeModeJni() {
    }

    public static boolean isInSmartModeJni() {
        FlyForbidToP3Injectable flyForbidToP3Injectable0 = FlyForbidInjectManager.cRX();
        return flyForbidToP3Injectable0 == null ? false : flyForbidToP3Injectable0.cSb();
    }

    public static boolean isMotorOnJni() {
    }

    public static boolean isNetworkConnectedJni() {
    }

    public static boolean isSupportDynamicUpdateJni() {
        return DataFlycPushForbidDataInfos.getInstance().duf();
    }

    public static boolean isSupportLicenseUnlockJni() {
    }

    public static boolean isTokenValidJni() {
    }

    public static boolean isUseFlightDbJni() {
    }

    public static boolean isUserLoginJni() {
    }

    public static void nfzLogDJni(String s) {
    }

    public static void nfzLogEJni(String s) {
    }

    public static void nfzLogIJni(String s) {
    }

    public void setFakeGps(double f, double f1) {
    }
}

