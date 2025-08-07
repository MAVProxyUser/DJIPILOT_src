package com.dji.industry.pandora.utils;

import android.content.Context;
import android.content.Intent;
import com.dji.industry.pandora.Pandora;
import dji.log.DJILog;

public class AppStatus {
    public static final int PILOT_STATUS_NORMAL;
    public static final int PILOT_STATUS_RECYVLE;
    public static int appStatus;

    static {
    }

    public static void goLauncherApp(Class class0) {
        DJILog.e("AppStatus", "restartApp SplashActivity ,appStatus: " + AppStatus.appStatus, new Object[0]);
        Context context0 = Pandora.getContext();
        Intent intent0 = new Intent(context0, class0);
        intent0.setFlags(0x10008000);
        context0.startActivity(intent0);
    }

    public static boolean isRecyvle() {
        DJILog.e("AppStatus", "appStatus : " + AppStatus.appStatus, new Object[0]);
        return AppStatus.appStatus == 200;
    }

    public static void setAppStatus(int v) {
    }
}

