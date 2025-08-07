package dji.internal.geofeature.flyforbid;

import dji.common.remotecontroller.RCMode;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class SDKPublicReflect {
    static class LazyHolder {
        private static final SDKPublicReflect INSTANCE;

        static {
        }

        static SDKPublicReflect access$000() {
            return LazyHolder.INSTANCE;
        }
    }

    private DJIParamAccessListener reflectListener;

    public static String getAppVersion() {
    }

    public static String getCountryCode() {
    }

    public static int getCurRcMode() {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getRemoteControllerKey("Mode"));
        return dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? -1 : ((RCMode)dJISDKCacheParamValue0.getData()).value();
    }

    public static String getDJIGlobalService_flycsn() {
    }

    public static String getDJIMemberManager_getEmail() {
        return Utils.getUserAccount();
    }

    public static String getDJIMemberManager_getToken() {
    }

    public static String getDJIMemberManager_getUID() {
    }

    public static boolean getDJIMemberManager_isLogin() {
    }

    public static SDKPublicReflect getInstance() {
    }

    public void init() {
    }

    class dji.internal.geofeature.flyforbid.SDKPublicReflect.1 implements DJIParamAccessListener {
        dji.internal.geofeature.flyforbid.SDKPublicReflect.1(SDKPublicReflect sDKPublicReflect0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

