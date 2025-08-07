package com.google.android.gms.internal.measurement;

import java.util.Collection;
import java.util.RandomAccess;

final class zzgc extends zzdo implements zzfm, zzha, RandomAccess {
    private static final zzgc zza;
    private long[] zzb;
    private int zzc;

    static {
    }

    zzgc() {
    }

    private zzgc(long[] arr_v, int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final void add(int v, Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean add(Object object0) {
        this.zza(((Long)object0).longValue());
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean addAll(Collection collection0) {
    }

    @Override
    public final boolean contains(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof zzgc)) {
            return super.equals(object0);
        }
        if(this.zzc != ((zzgc)object0).zzc) {
            return false;
        }
        long[] arr_v = ((zzgc)object0).zzb;
        for(int v = 0; v < this.zzc; ++v) {
            if(this.zzb[v] != arr_v[v]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final Object get(int v) {
        return this.zzb(v);
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final int hashCode() {
    }

    @Override
    public final int indexOf(Object object0) {
        if(!(object0 instanceof Long)) {
            return -1;
        }
        long v = (long)(((Long)object0));
        int v1 = this.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(this.zzb[v2] == v) {
                return v2;
            }
        }
        return -1;
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final Object remove(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean remove(Object object0) {
    }

    @Override
    protected final void removeRange(int v, int v1) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final Object set(int v, Object object0) {
    }

    @Override
    public final int size() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfl
    public final zzfl zza(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfm
    public final void zza(long v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfm
    public final long zzb(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfm
    public final zzfm zzc(int v) {
    }

    public static zzgc zzd() {
    }

    private final void zzd(int v) {
    }

    private final String zze(int v) {
        return "Index:" + v + ", Size:" + this.zzc;
    }
}

