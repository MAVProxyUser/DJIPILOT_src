package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.atomic.AtomicBoolean;

public class GooglePlayServicesUtilLight {
    static final int GMS_AVAILABILITY_NOTIFICATION_ID;
    static final int GMS_GENERAL_ERROR_NOTIFICATION_ID;
    public static final String GOOGLE_PLAY_GAMES_PACKAGE;
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE;
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE;
    public static final String GOOGLE_PLAY_STORE_PACKAGE;
    static final AtomicBoolean sCanceledAvailabilityNotification;
    private static boolean zzah;
    private static boolean zzai;
    private static boolean zzaj;
    private static boolean zzak;
    private static final AtomicBoolean zzal;

    static {
    }

    public static void cancelAvailabilityErrorNotifications(Context context0) {
    }

    public static void enableUsingApkIndependentContext() {
        GooglePlayServicesUtilLight.zzal.set(true);
    }

    public static void ensurePlayServicesAvailable(Context context0, int v) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
    }

    public static int getApkVersion(Context context0) {
    }

    @Deprecated
    public static int getClientVersion(Context context0) {
        return ClientLibraryUtils.getClientVersion(context0, "com.dji.industry.pilot");
    }

    public static PendingIntent getErrorPendingIntent(int v, Context context0, int v1) {
    }

    public static String getErrorString(int v) {
    }

    public static Intent getGooglePlayServicesAvailabilityRecoveryIntent(int v) {
    }

    public static Context getRemoteContext(Context context0) {
    }

    public static Resources getRemoteResource(Context context0) {
    }

    public static boolean honorsDebugCertificates(Context context0) {
    }

    public static int isGooglePlayServicesAvailable(Context context0) {
    }

    public static int isGooglePlayServicesAvailable(Context context0, int v) {
    }

    public static boolean isGooglePlayServicesUid(Context context0, int v) {
    }

    public static boolean isPlayServicesPossiblyUpdating(Context context0, int v) {
    }

    public static boolean isPlayStorePossiblyUpdating(Context context0, int v) {
    }

    public static boolean isRestrictedUserProfile(Context context0) {
    }

    public static boolean isSidewinderDevice(Context context0) {
    }

    static boolean isUninstalledAppPossiblyUpdating(Context context0, String s) {
    }

    public static boolean isUserRecoverableError(int v) {
    }

    public static boolean uidHasPackageName(Context context0, int v, String s) {
    }

    private static int zza(Context context0, boolean z, int v) {
    }
}

