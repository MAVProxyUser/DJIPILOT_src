package dji.midware.reflect;

import dji.internal.geofeature.flyforbid.SDKPublicReflect;
import dji.midware.data.model.P3.DataRcSetMaster.MODE;

public class SDKFlyForbidReflect {
    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0) {
    }

    public static boolean bCN() {
    }

    public static MODE cSc() {
    }

    private static Object get(String s) {
    }

    private static Object get(String s, Object object0) {
        try {
            return SDKPublicReflect.class.getMethod(s, object0.getClass()).invoke(SDKPublicReflect.class, object0);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return null;
        }
    }

    public static String getAppVersion() {
    }

    public static String getCountryCode() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String getDJIGlobalService_flycsn() {
    }

    public static String getDJIMemberManager_getEmail() {
    }

    public static String getDJIMemberManager_getToken() {
    }

    public static String getDJIMemberManager_getUID() {
    }

    public static boolean getDJIMemberManager_isLogin() {
    }

    private static void zC(String s) {
    }
}

