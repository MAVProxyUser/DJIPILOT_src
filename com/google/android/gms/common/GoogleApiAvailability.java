package com.google.android.gms.common;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.Intent;
import android.os.Message;
import android.util.Log;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabr;
import com.google.android.gms.common.internal.ConnectionErrorMessages;
import com.google.android.gms.common.internal.DialogRedirect;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Arrays;

public class GoogleApiAvailability extends GoogleApiAvailabilityLight {
    final class zaa extends zap {
        private final Context zaaq;
        private final GoogleApiAvailability zaar;

        public zaa(GoogleApiAvailability googleApiAvailability0, Context context0) {
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
            if(message0.what != 1) {
                Log.w("GoogleApiAvailability", "Don\'t know how to handle this message: " + message0.what);
                return;
            }
            int v = this.zaar.isGooglePlayServicesAvailable(this.zaaq);
            if(this.zaar.isUserResolvableError(v)) {
                this.zaar.showErrorNotification(this.zaaq, v);
            }
        }
    }

    public static final String GOOGLE_PLAY_SERVICES_PACKAGE;
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE;
    private static final Object mLock;
    private static final GoogleApiAvailability zaao;
    private String zaap;

    static {
    }

    public Task checkApiAvailability(GoogleApi googleApi0, GoogleApi[] arr_googleApi) {
        Preconditions.checkNotNull(googleApi0, "Requested API must not be null.");
        for(int v = 0; v < arr_googleApi.length; ++v) {
            Preconditions.checkNotNull(arr_googleApi[v], "Requested API must not be null.");
        }
        ArrayList arrayList0 = new ArrayList(arr_googleApi.length + 1);
        arrayList0.add(googleApi0);
        arrayList0.addAll(Arrays.asList(arr_googleApi));
        return GoogleApiManager.zabc().zaa(arrayList0).continueWith(new com.google.android.gms.common.zaa(this));
    }

    @Override  // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int getClientVersion(Context context0) {
    }

    public Dialog getErrorDialog(Activity activity0, int v, int v1) {
    }

    public Dialog getErrorDialog(Activity activity0, int v, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        return GoogleApiAvailability.zaa(activity0, v, DialogRedirect.getInstance(activity0, this.getErrorResolutionIntent(activity0, v, "d"), v1), dialogInterface$OnCancelListener0);
    }

    @Override  // com.google.android.gms.common.GoogleApiAvailabilityLight
    public Intent getErrorResolutionIntent(Context context0, int v, String s) {
    }

    @Override  // com.google.android.gms.common.GoogleApiAvailabilityLight
    public PendingIntent getErrorResolutionPendingIntent(Context context0, int v, int v1) {
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context0, ConnectionResult connectionResult0) {
    }

    @Override  // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final String getErrorString(int v) {
    }

    public static GoogleApiAvailability getInstance() {
    }

    @Override  // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int isGooglePlayServicesAvailable(Context context0) {
    }

    @Override  // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int isGooglePlayServicesAvailable(Context context0, int v) {
    }

    @Override  // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final boolean isUserResolvableError(int v) {
    }

    public Task makeGooglePlayServicesAvailable(Activity activity0) {
    }

    public void setDefaultNotificationChannelId(Context context0, String s) {
    }

    public boolean showErrorDialogFragment(Activity activity0, int v, int v1) {
    }

    public boolean showErrorDialogFragment(Activity activity0, int v, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public void showErrorNotification(Context context0, int v) {
    }

    public void showErrorNotification(Context context0, ConnectionResult connectionResult0) {
    }

    public static Dialog zaa(Activity activity0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        ProgressBar progressBar0 = new ProgressBar(activity0, null, 0x101007A);
        progressBar0.setIndeterminate(true);
        progressBar0.setVisibility(0);
        AlertDialog.Builder alertDialog$Builder0 = new AlertDialog.Builder(activity0);
        alertDialog$Builder0.setView(progressBar0);
        alertDialog$Builder0.setMessage(ConnectionErrorMessages.getErrorMessage(activity0, 18));
        alertDialog$Builder0.setPositiveButton("", null);
        Dialog dialog0 = alertDialog$Builder0.create();
        GoogleApiAvailability.zaa(activity0, dialog0, "GooglePlayServicesUpdatingDialog", dialogInterface$OnCancelListener0);
        return dialog0;
    }

    static Dialog zaa(Context context0, int v, DialogRedirect dialogRedirect0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    static void zaa(Activity activity0, Dialog dialog0, String s, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        if((activity0 instanceof FragmentActivity)) {
            FragmentManager fragmentManager0 = ((FragmentActivity)activity0).getSupportFragmentManager();
            SupportErrorDialogFragment.newInstance(dialog0, dialogInterface$OnCancelListener0).show(fragmentManager0, s);
            return;
        }
        android.app.FragmentManager fragmentManager1 = activity0.getFragmentManager();
        ErrorDialogFragment.newInstance(dialog0, dialogInterface$OnCancelListener0).show(fragmentManager1, s);
    }

    private final void zaa(Context context0, int v, String s, PendingIntent pendingIntent0) {
    }

    public final zabq zaa(Context context0, zabr zabr0) {
    }

    final void zaa(Context context0) {
    }

    public final boolean zaa(Activity activity0, LifecycleFragment lifecycleFragment0, int v, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public final boolean zaa(Context context0, ConnectionResult connectionResult0, int v) {
    }

    private final String zag() {
    }
}

