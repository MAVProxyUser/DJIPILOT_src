package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api.AnyClientKey;
import com.google.android.gms.common.api.Api.Client;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import java.util.Set;

public final class zacp {
    private final Map zagz;
    public static final Status zakx;
    private static final BasePendingResult[] zaky;
    final Set zakz;
    private final zacs zala;

    static {
    }

    public zacp(Map map0) {
    }

    public final void release() {
        BasePendingResult[] arr_basePendingResult = (BasePendingResult[])this.zakz.toArray(zacp.zaky);
        int v = 0;
        while(v < arr_basePendingResult.length) {
            BasePendingResult basePendingResult0 = arr_basePendingResult[v];
            basePendingResult0.zaa(null);
            if(basePendingResult0.zam() != null) {
                basePendingResult0.setResultCallback(null);
                AnyClientKey api$AnyClientKey0 = ((ApiMethodImpl)basePendingResult0).getClientKey();
                IBinder iBinder0 = ((Client)this.zagz.get(api$AnyClientKey0)).getServiceBrokerBinder();
                if(basePendingResult0.isReady()) {
                    basePendingResult0.zaa(new zacr(basePendingResult0, null, iBinder0, null));
                }
                else if(iBinder0 != null && (iBinder0.isBinderAlive())) {
                    zacr zacr0 = new zacr(basePendingResult0, null, iBinder0, null);
                    basePendingResult0.zaa(zacr0);
                    try {
                        iBinder0.linkToDeath(zacr0, 0);
                    }
                    catch(RemoteException unused_ex) {
                        basePendingResult0.cancel();
                        null.remove(basePendingResult0.zam().intValue());
                        this.zakz.remove(basePendingResult0);
                        goto label_34;
                    }
                }
                else {
                    basePendingResult0.zaa(null);
                    basePendingResult0.cancel();
                    null.remove(basePendingResult0.zam().intValue());
                }
                this.zakz.remove(basePendingResult0);
            }
            else if(basePendingResult0.zat()) {
                this.zakz.remove(basePendingResult0);
            }
        label_34:
            ++v;
        }
    }

    final void zab(BasePendingResult basePendingResult0) {
    }

    public final void zabx() {
    }
}

