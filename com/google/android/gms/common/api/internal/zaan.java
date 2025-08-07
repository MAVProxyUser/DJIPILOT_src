package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api.Client;
import com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks;
import com.google.android.gms.common.internal.GoogleApiAvailabilityCache;
import java.util.ArrayList;
import java.util.Map;

final class zaan extends zaau {
    final zaak zagj;
    private final Map zagl;

    public zaan(zaak zaak0, Map map0) {
        this.zagj = zaak0;
        super(zaak0, null);
        this.zagl = map0;
    }

    @Override  // com.google.android.gms.common.api.internal.zaau
    public final void zaan() {
        GoogleApiAvailabilityCache googleApiAvailabilityCache0 = new GoogleApiAvailabilityCache(zaak.zab(this.zagj));
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: this.zagl.keySet()) {
            Client api$Client0 = (Client)object0;
            if((api$Client0.requiresGooglePlayServices()) && !zaam.zaa(((zaam)this.zagl.get(api$Client0)))) {
                arrayList0.add(api$Client0);
                continue;
            }
            arrayList1.add(api$Client0);
        }
        int v = -1;
        int v1 = 0;
        if(arrayList0.isEmpty()) {
            int v2 = arrayList1.size();
            while(v1 < v2) {
                Object object1 = arrayList1.get(v1);
                ++v1;
                v = googleApiAvailabilityCache0.getClientAvailability(zaak.zaa(this.zagj), ((Client)object1));
                if(v == 0) {
                    break;
                }
            }
        }
        else {
            int v3 = arrayList0.size();
            while(v1 < v3) {
                Object object2 = arrayList0.get(v1);
                ++v1;
                v = googleApiAvailabilityCache0.getClientAvailability(zaak.zaa(this.zagj), ((Client)object2));
                if(v != 0) {
                    break;
                }
            }
        }
        if(v != 0) {
            ConnectionResult connectionResult0 = new ConnectionResult(v, null);
            this.zagj.zaft.zaa(new zaao(this, this.zagj, connectionResult0));
            return;
        }
        if((zaak.zae(this.zagj)) && this.zagj.zagb != null) {
            this.zagj.zagb.connect();
        }
        for(Object object3: this.zagl.keySet()) {
            Client api$Client1 = (Client)object3;
            ConnectionProgressReportCallbacks baseGmsClient$ConnectionProgressReportCallbacks0 = (ConnectionProgressReportCallbacks)this.zagl.get(api$Client1);
            if((api$Client1.requiresGooglePlayServices()) && googleApiAvailabilityCache0.getClientAvailability(zaak.zaa(this.zagj), api$Client1) != 0) {
                this.zagj.zaft.zaa(new zaap(this, this.zagj, baseGmsClient$ConnectionProgressReportCallbacks0));
                continue;
            }
            api$Client1.connect(baseGmsClient$ConnectionProgressReportCallbacks0);
        }
    }
}

