package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.zzv;

final class zzat extends zzv {
    private final ListenerHolder zzda;

    zzat(ListenerHolder listenerHolder0) {
        this.zzda = listenerHolder0;
    }

    @Override  // com.google.android.gms.location.zzu
    public final void onLocationAvailability(LocationAvailability locationAvailability0) {
    }

    @Override  // com.google.android.gms.location.zzu
    public final void onLocationResult(LocationResult locationResult0) {
    }

    public final void release() {
    }
}

