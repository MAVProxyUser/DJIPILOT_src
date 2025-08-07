package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

public abstract class zzdl implements zzgo {
    protected int zza;

    protected static void zza(Iterable iterable0, List list0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgo
    public final zzdu zzbh() {
        try {
            zzec zzec0 = zzdu.zzc(this.zzbn());
            this.zza(zzec0.zzb());
            return zzec0.zza();
        }
        catch(IOException iOException0) {
            throw new RuntimeException("Serializing " + this.getClass().getName() + " to a " + "ByteString" + " threw an IOException (should never happen).", iOException0);
        }
    }

    public final byte[] zzbi() {
    }

    int zzbj() {
        throw new UnsupportedOperationException();
    }

    void zzc(int v) {
    }
}

