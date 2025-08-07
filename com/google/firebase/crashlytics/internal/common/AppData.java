package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;

class AppData {
    public final String buildId;
    public final String googleAppId;
    public final String installerPackageName;
    public final String packageName;
    public final String versionCode;
    public final String versionName;

    public AppData(String s, String s1, String s2, String s3, String s4, String s5) {
    }

    public static AppData create(Context context0, IdManager idManager0, String s, String s1) throws PackageManager.NameNotFoundException {
        String s2 = idManager0.getInstallerPackageName();
        PackageInfo packageInfo0 = context0.getPackageManager().getPackageInfo("com.dji.industry.pilot", 0);
        String s3 = Integer.toString(packageInfo0.versionCode);
        return packageInfo0.versionName == null ? new AppData(s, s1, s2, "com.dji.industry.pilot", s3, "0.0") : new AppData(s, s1, s2, "com.dji.industry.pilot", s3, packageInfo0.versionName);
    }
}

