package com.google.android.gms.security;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;

final class zza extends AsyncTask {
    private final Context val$context;
    private final ProviderInstallListener zzix;

    zza(Context context0, ProviderInstallListener providerInstaller$ProviderInstallListener0) {
    }

    @Override  // android.os.AsyncTask
    protected final Object doInBackground(Object[] arr_object) {
    }

    @Override  // android.os.AsyncTask
    protected final void onPostExecute(Object object0) {
    }

    private final Integer zza(Void[] arr_void) {
        try {
            ProviderInstaller.installIfNeeded(this.val$context);
            return (int)0;
        }
        catch(GooglePlayServicesRepairableException googlePlayServicesRepairableException0) {
            return googlePlayServicesRepairableException0.getConnectionStatusCode();
        }
        catch(GooglePlayServicesNotAvailableException googlePlayServicesNotAvailableException0) {
            return (int)googlePlayServicesNotAvailableException0.errorCode;
        }
    }
}

