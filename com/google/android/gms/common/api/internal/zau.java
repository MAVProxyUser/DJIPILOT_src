package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

final class zau implements zabt {
    private final zas zaeq;

    private zau(zas zas0) {
    }

    zau(zas zas0, zat zat0) {
        this(zas0);
    }

    @Override  // com.google.android.gms.common.api.internal.zabt
    public final void zab(int v, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabt
    public final void zab(Bundle bundle0) {
        this.zaeq.zaeo.lock();
        try {
            zas.zaa(this.zaeq, bundle0);
            zas.zaa(this.zaeq, ConnectionResult.RESULT_SUCCESS);
            zas.zab(this.zaeq);
        }
        catch(Throwable throwable0) {
            this.zaeq.zaeo.unlock();
            throw throwable0;
        }
        this.zaeq.zaeo.unlock();
    }

    @Override  // com.google.android.gms.common.api.internal.zabt
    public final void zac(ConnectionResult connectionResult0) {
    }
}

