package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;

public final class zaah implements zabd {
    private final zabe zaft;
    private boolean zafu;

    public zaah(zabe zabe0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void begin() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void connect() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final boolean disconnect() {
        if(this.zafu) {
            return false;
        }
        if(this.zaft.zaee.zaax()) {
            this.zafu = true;
            for(Object object0: this.zaft.zaee.zahe) {
                ((zacm)object0).zabv();
            }
            return false;
        }
        this.zaft.zaf(null);
        return true;
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final ApiMethodImpl enqueue(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
        return this.execute(baseImplementation$ApiMethodImpl0);
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final ApiMethodImpl execute(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void onConnected(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void onConnectionSuspended(int v) {
        this.zaft.zaf(null);
        this.zaft.zaht.zab(v, this.zafu);
    }

    static zabe zaa(zaah zaah0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void zaa(ConnectionResult connectionResult0, Api api0, boolean z) {
    }

    final void zaam() {
    }
}

