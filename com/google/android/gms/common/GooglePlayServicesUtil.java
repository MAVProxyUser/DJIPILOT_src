package com.google.android.gms.common;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;

public final class GooglePlayServicesUtil extends GooglePlayServicesUtilLight {
    public static final String GMS_ERROR_DIALOG;
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE;
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE;
    public static final String GOOGLE_PLAY_STORE_PACKAGE;

    static {
    }

    public static Dialog getErrorDialog(int v, Activity activity0, int v1) {
    }

    public static Dialog getErrorDialog(int v, Activity activity0, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    @Override  // com.google.android.gms.common.GooglePlayServicesUtilLight
    public static PendingIntent getErrorPendingIntent(int v, Context context0, int v1) {
    }

    @Override  // com.google.android.gms.common.GooglePlayServicesUtilLight
    public static String getErrorString(int v) {
    }

    @Override  // com.google.android.gms.common.GooglePlayServicesUtilLight
    public static Context getRemoteContext(Context context0) {
    }

    @Override  // com.google.android.gms.common.GooglePlayServicesUtilLight
    public static Resources getRemoteResource(Context context0) {
        return GooglePlayServicesUtilLight.getRemoteResource(context0);
    }

    @Override  // com.google.android.gms.common.GooglePlayServicesUtilLight
    @Deprecated
    public static int isGooglePlayServicesAvailable(Context context0) {
        return GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(context0);
    }

    @Override  // com.google.android.gms.common.GooglePlayServicesUtilLight
    public static int isGooglePlayServicesAvailable(Context context0, int v) {
    }

    @Override  // com.google.android.gms.common.GooglePlayServicesUtilLight
    @Deprecated
    public static boolean isUserRecoverableError(int v) {
        return GooglePlayServicesUtilLight.isUserRecoverableError(v);
    }

    public static boolean showErrorDialogFragment(int v, Activity activity0, int v1) {
    }

    public static boolean showErrorDialogFragment(int v, Activity activity0, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public static boolean showErrorDialogFragment(int v, Activity activity0, Fragment fragment0, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public static void showErrorNotification(int v, Context context0) {
    }
}

