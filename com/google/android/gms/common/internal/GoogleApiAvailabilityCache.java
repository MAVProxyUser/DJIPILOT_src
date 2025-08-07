package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api.Client;

public class GoogleApiAvailabilityCache {
    private final SparseIntArray zaos;
    private GoogleApiAvailabilityLight zaot;

    public GoogleApiAvailabilityCache() {
    }

    public GoogleApiAvailabilityCache(GoogleApiAvailabilityLight googleApiAvailabilityLight0) {
    }

    public void flush() {
    }

    public int getClientAvailability(Context context0, Client api$Client0) {
        Preconditions.checkNotNull(context0);
        Preconditions.checkNotNull(api$Client0);
        if(!api$Client0.requiresGooglePlayServices()) {
            return 0;
        }
        int v = api$Client0.getMinApkVersion();
        int v1 = this.zaos.get(v, -1);
        if(v1 != -1) {
            return v1;
        }
        for(int v2 = 0; v2 < this.zaos.size(); ++v2) {
            int v3 = this.zaos.keyAt(v2);
            if(v3 > v && this.zaos.get(v3) == 0) {
                v1 = 0;
                break;
            }
        }
        if(v1 == -1) {
            v1 = this.zaot.isGooglePlayServicesAvailable(context0, v);
        }
        this.zaos.put(v, v1);
        return v1;
    }
}

