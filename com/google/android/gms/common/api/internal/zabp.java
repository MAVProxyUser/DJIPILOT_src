package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApi;

public final class zabp extends zaag {
    private final GoogleApi zajh;

    public zabp(GoogleApi googleApi0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ApiMethodImpl enqueue(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
        return this.zajh.doRead(baseImplementation$ApiMethodImpl0);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ApiMethodImpl execute(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final Context getContext() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final Looper getLooper() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void zaa(zacm zacm0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void zab(zacm zacm0) {
    }
}

