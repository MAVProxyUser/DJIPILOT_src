package com.google.android.gms.internal.measurement;

import java.io.IOException;

public abstract class zzdn implements zzgn {
    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    private final String zza(String s) {
    }

    protected abstract zzdn zza(zzdl arg1);

    public abstract zzdn zza(zzeg arg1, zzeq arg2) throws IOException;

    public zzdn zza(byte[] arr_b, int v, int v1) throws zzfo {
        try {
            zzeg zzeg0 = zzeg.zza(arr_b, 0, v1, false);
            this.zza(zzeg0, zzeq.zza());
            zzeg0.zza(0);
            return this;
        }
        catch(zzfo zzfo0) {
            throw zzfo0;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.zza("byte array"), iOException0);
        }
    }

    public zzdn zza(byte[] arr_b, int v, int v1, zzeq zzeq0) throws zzfo {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgn
    public final zzgn zza(zzgo zzgo0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgn
    public final zzgn zza(byte[] arr_b) throws zzfo {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgn
    public final zzgn zza(byte[] arr_b, zzeq zzeq0) throws zzfo {
    }

    public abstract zzdn zzp();
}

