package com.google.android.gms.measurement.module;

import android.content.Context;
import com.google.android.gms.measurement.internal.zzgq;
import com.google.android.gms.measurement.internal.zzhl;
import com.google.android.gms.measurement.internal.zzho;

public class Analytics {
    public static final class Event extends zzhl {
        public static final String AD_REWARD;
        public static final String APP_EXCEPTION;

    }

    public static final class Param extends zzho {
        public static final String FATAL;
        public static final String TIMESTAMP;
        public static final String TYPE;

    }

    public static final String CRASH_ORIGIN;
    public static final String FCM_ORIGIN;
    public static final String FIAM_ORIGIN;
    private static volatile Analytics zza;
    private final zzgq zzb;

    private Analytics(zzgq zzgq0) {
    }

    public static Analytics getInstance(Context context0) {
    }
}

