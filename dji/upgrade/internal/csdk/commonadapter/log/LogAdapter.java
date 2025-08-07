package dji.upgrade.internal.csdk.commonadapter.log;

import android.content.Context;
import dji.log.DJILog;
import dji.upgrade.internal.csdk.commonadapter.BaseAdapter;

public class LogAdapter extends BaseAdapter {
    public LogAdapter(Context context0) {
        super(context0);
    }

    public static void handleDebugLog(String s) {
        DJILog.logWriteD("firmUpgrade-CSDK", s, "UpgradeLogSDK");
    }

    public static void handleErrorLog(String s) {
    }

    public static void handleInfoLog(String s) {
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void register() {
    }

    @Override  // dji.upgrade.internal.csdk.commonadapter.BaseAdapter
    public void unRegister() {
    }
}

