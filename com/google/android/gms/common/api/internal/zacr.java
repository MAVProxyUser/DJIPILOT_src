package com.google.android.gms.common.api.internal;

import android.os.IBinder.DeathRecipient;
import android.os.IBinder;
import com.google.android.gms.common.api.zac;
import java.lang.ref.WeakReference;
import java.util.NoSuchElementException;

final class zacr implements IBinder.DeathRecipient, zacs {
    private final WeakReference zalc;
    private final WeakReference zald;
    private final WeakReference zale;

    private zacr(BasePendingResult basePendingResult0, zac zac0, IBinder iBinder0) {
    }

    zacr(BasePendingResult basePendingResult0, zac zac0, IBinder iBinder0, zacq zacq0) {
    }

    @Override  // android.os.IBinder$DeathRecipient
    public final void binderDied() {
        this.zaby();
    }

    private final void zaby() {
        BasePendingResult basePendingResult0 = (BasePendingResult)this.zalc.get();
        zac zac0 = (zac)this.zald.get();
        if(zac0 != null && basePendingResult0 != null) {
            zac0.remove(basePendingResult0.zam().intValue());
        }
        IBinder iBinder0 = (IBinder)this.zale.get();
        if(iBinder0 != null) {
            try {
                iBinder0.unlinkToDeath(this, 0);
            }
            catch(NoSuchElementException unused_ex) {
            }
        }
    }

    @Override  // com.google.android.gms.common.api.internal.zacs
    public final void zac(BasePendingResult basePendingResult0) {
        this.zaby();
    }
}

