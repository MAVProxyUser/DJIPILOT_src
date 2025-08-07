package com.google.android.gms.common.api.internal;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

public final class GoogleServices {
    private static final Object sLock;
    private static GoogleServices zzay;
    private final String zzaz;
    private final Status zzba;
    private final boolean zzbb;
    private final boolean zzbc;

    static {
    }

    GoogleServices(Context context0) {
    }

    GoogleServices(String s, boolean z) {
        this.zzaz = s;
        this.zzba = Status.RESULT_SUCCESS;
        this.zzbb = (int)z;
        this.zzbc = ((int)z) ^ 1;
    }

    final Status checkGoogleAppId(String s) {
    }

    private static GoogleServices checkInitialized(String s) {
        Object object0 = GoogleServices.sLock;
        __monitor_enter(object0);
        try {
            if(GoogleServices.zzay != null) {
                __monitor_exit(object0);
                return GoogleServices.zzay;
            }
            throw new IllegalStateException("Initialize must be called before " + s + ".");
        label_7:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_7;
        }
        throw throwable0;
    }

    static void clearInstanceForTest() {
    }

    public static String getGoogleAppId() {
    }

    public static Status initialize(Context context0) {
        Preconditions.checkNotNull(context0, "Context must not be null.");
        Object object0 = GoogleServices.sLock;
        synchronized(object0) {
            if(GoogleServices.zzay == null) {
                GoogleServices.zzay = new GoogleServices(context0);
            }
            return GoogleServices.zzay.zzba;
        }
    }

    public static Status initialize(Context context0, String s, boolean z) {
    }

    public static boolean isMeasurementEnabled() {
    }

    public static boolean isMeasurementExplicitlyDisabled() {
        return GoogleServices.checkInitialized("isMeasurementExplicitlyDisabled").zzbc;
    }
}

