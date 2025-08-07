package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement.OnEventListener;

final class zzf implements OnEventListener {
    private final zzc zza;

    public zzf(zzc zzc0) {
    }

    @Override  // com.google.android.gms.measurement.AppMeasurement$OnEventListener
    public final void onEvent(String s, String s1, Bundle bundle0, long v) {
        if(!this.zza.zza.contains(s1)) {
            return;
        }
        Bundle bundle1 = new Bundle();
        bundle1.putString("events", zzd.zze(s1));
        zzc.zza(this.zza).onMessageTriggered(2, bundle1);
    }
}

