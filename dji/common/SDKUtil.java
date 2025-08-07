package dji.common;

import android.content.Context;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.forbid.DJIFlyForbidController;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.pilot.flyforbid.model.UpgradeDataModel;
import dji.thirdparty.afinal.http.AjaxCallBack;

public class SDKUtil {
    static class LazyHolder {
        private static final SDKUtil INSTANCE;

        static {
        }

        static SDKUtil access$100() {
            return LazyHolder.INSTANCE;
        }
    }

    private UpgradeDataModel aModel;

    private SDKUtil() {
    }

    SDKUtil(dji.common.SDKUtil.1 sDKUtil$10) {
    }

    static UpgradeDataModel access$200(SDKUtil sDKUtil0) {
        return sDKUtil0.aModel;
    }

    static UpgradeDataModel access$202(SDKUtil sDKUtil0, UpgradeDataModel upgradeDataModel0) {
    }

    static FlyZoneDatabaseState access$300(SDKUtil sDKUtil0, UpgradeDataModel upgradeDataModel0) {
        return sDKUtil0.transformModelStatus(upgradeDataModel0);
    }

    public void checkRemoteVersion(Context context0, String s, DataUpgradeServerAdapter dataUpgradeServerAdapter0) {
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, "database_update_status", FlyZoneDatabaseState.INITIALIZING.value());
        if(s == null) {
            return;
        }
        dataUpgradeServerAdapter0.getNewestOnboardDB(s, new AjaxCallBack(context0) {
            final Context val$context;

            {
                SDKUtil.this = sDKUtil0;
                this.val$context = context0;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        });
    }

    public String compareAppAndRemoteVersion(Context context0, String s, String s1) {
    }

    public static SDKUtil getInstance() {
        return LazyHolder.access$100();
    }

    public static long getUTCCurrentTimeInSeconds() {
    }

    private long getVersionNumber(String s) {
    }

    public static boolean isNewProductCustomUnlockFeatureSupported() {
    }

    public static boolean isOldProductCustomUnlockFeatureSupported() {
        return !SDKUtil.isWifiProduct(DJIProductManager.getInstance().dpo()) && !DJIFlyForbidController.useLicenseUnlock() && !DataFlycGetPushForbidStatus.getInstance().has1860Db();
    }

    public static boolean isWifiProduct(ProductType productType0) {
    }

    private FlyZoneDatabaseState transformModelStatus(UpgradeDataModel upgradeDataModel0) {
        switch(upgradeDataModel0.status) {
            case 0: {
                return FlyZoneDatabaseState.OUT_OF_DATE;
            }
            case 1: {
                return FlyZoneDatabaseState.UP_TO_DATE;
            }
            default: {
                return FlyZoneDatabaseState.UNKNOWN;
            }
        }
    }
}

