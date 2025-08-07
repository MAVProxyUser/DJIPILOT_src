package dji.upgrade.internal.csdk;

import android.content.Context;
import dji.log.DJILog;
import dji.midware.util.ContextUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.upgrade.internal.csdk.commonadapter.CommonAdapterManager;
import dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager;

public class CSDKManager {
    static class SingletonHolder {
        private static final CSDKManager ney;

        static {
        }

        static CSDKManager efg() {
        }
    }

    private Context mContext;
    private UpgradeAdapterManager nev;
    public static boolean new;
    private static final String nex;

    static {
    }

    private CSDKManager() {
    }

    CSDKManager(dji.upgrade.internal.csdk.CSDKManager.1 cSDKManager$10) {
    }

    public static void LOGD(String s, String s1) {
        DJILog.logWriteD("MSDK-Android", "[" + s + "] " + s1, "UpgradeLogSDK");
    }

    public static void LOGE(String s, String s1) {
    }

    public static String VG(int v) {
    }

    public static void addUpgradeDebugMode(int v) {
    }

    public void destroy() {
    }

    public UpgradeAdapterManager efe() {
    }

    public static boolean eff() {
        boolean z;
        Class class0 = CSDKManager.class;
        synchronized(class0) {
            CSDKManager.new = DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContextUtil.getContext(), "UPGRADE_DEBUG_SWITCH", false);
            z = CSDKManager.new;
        }
        return z;
    }

    public static CSDKManager getInstance() {
    }

    public void init(Context context0) {
        this.mContext = context0;
        CSDKManager.eff();
        UpgradeAdapterManager upgradeAdapterManager0 = this.nev;
        if(upgradeAdapterManager0 != null) {
            upgradeAdapterManager0.init(this.mContext);
        }
        CommonAdapterManager.getInstance().init(context0);
    }

    public static void setIsInternalUpgradeMode(boolean z) {
    }

    public static void wX(boolean z) {
    }

    class dji.upgrade.internal.csdk.CSDKManager.1 {
    }

}

