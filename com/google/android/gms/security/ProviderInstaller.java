package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.lang.reflect.Method;

public class ProviderInstaller {
    public interface ProviderInstallListener {
        void onProviderInstallFailed(int arg1, Intent arg2);

        void onProviderInstalled();
    }

    public static final String PROVIDER_NAME;
    private static final Object lock;
    private static final GoogleApiAvailabilityLight zziv;
    private static Method zziw;

    static {
    }

    public static void installIfNeeded(Context context0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
    }

    public static void installIfNeededAsync(Context context0, ProviderInstallListener providerInstaller$ProviderInstallListener0) {
    }

    static GoogleApiAvailabilityLight zzal() {
        return ProviderInstaller.zziv;
    }

    private static Context zzk(Context context0) {
    }

    private static Context zzl(Context context0) {
    }
}

