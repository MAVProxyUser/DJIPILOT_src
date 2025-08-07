package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.common.util.DeviceProperties;

public class GoogleApiAvailabilityLight {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE;
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE;
    public static final String GOOGLE_PLAY_STORE_PACKAGE;
    static final String TRACKING_SOURCE_DIALOG;
    static final String TRACKING_SOURCE_NOTIFICATION;
    private static final GoogleApiAvailabilityLight zzm;

    static {
    }

    public void cancelAvailabilityErrorNotifications(Context context0) {
    }

    public int getApkVersion(Context context0) {
    }

    public int getClientVersion(Context context0) {
    }

    @Deprecated
    public Intent getErrorResolutionIntent(int v) {
        return this.getErrorResolutionIntent(null, v, null);
    }

    public Intent getErrorResolutionIntent(Context context0, int v, String s) {
        switch(v) {
            case 1: 
            case 2: {
                return context0 == null || !DeviceProperties.isWearableWithoutPlayStore(context0) ? zzg.zza("com.google.android.gms", GoogleApiAvailabilityLight.zza(context0, s)) : zzg.zzs();
            }
            case 3: {
                return zzg.zzg("com.google.android.gms");
            }
            default: {
                return null;
            }
        }
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context0, int v, int v1) {
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context0, int v, int v1, String s) {
        Intent intent0 = this.getErrorResolutionIntent(context0, v, s);
        return intent0 == null ? null : PendingIntent.getActivity(context0, v1, intent0, 0x8000000);
    }

    public String getErrorString(int v) {
    }

    public static GoogleApiAvailabilityLight getInstance() {
    }

    public int isGooglePlayServicesAvailable(Context context0) {
    }

    public int isGooglePlayServicesAvailable(Context context0, int v) {
        int v1 = GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(context0, v);
        return GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(context0, v1) ? 18 : v1;
    }

    public boolean isPlayServicesPossiblyUpdating(Context context0, int v) {
    }

    public boolean isPlayStorePossiblyUpdating(Context context0, int v) {
    }

    public boolean isUninstalledAppPossiblyUpdating(Context context0, String s) {
    }

    public boolean isUserResolvableError(int v) {
    }

    public void verifyGooglePlayServicesIsAvailable(Context context0, int v) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GooglePlayServicesUtilLight.ensurePlayServicesAvailable(context0, v);
    }

    private static String zza(Context context0, String s) {
    }
}

