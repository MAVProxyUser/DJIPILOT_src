package com.google.android.gms.internal.measurement;

import java.util.Collection;
import java.util.RandomAccess;

final class zzds extends zzdo implements zzfl, zzha, RandomAccess {
    private static final zzds zza;
    private boolean[] zzb;
    private int zzc;

    static {
    }

    zzds() {
    }

    private zzds(boolean[] arr_z, int v) {
        this.zzb = arr_z;
        this.zzc = v;
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final void add(int v, Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean add(Object object0) {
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
        if(!(object0 instanceof zzds)) {
            return super.equals(object0);
        }
        if(this.zzc != ((zzds)object0).zzc) {
            return false;
        }
        boolean[] arr_z = ((zzds)object0).zzb;
        for(int v = 0; v < this.zzc; ++v) {
            if(this.zzb[v] != arr_z[v]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final Object get(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final int hashCode() {
    }

    @Override
    public final int indexOf(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final Object remove(int v) {
        this.zzc();
        this.zzb(v);
        boolean[] arr_z = this.zzb;
        boolean z = arr_z[v];
        int v1 = this.zzc;
        if(v < v1 - 1) {
            System.arraycopy(arr_z, v + 1, arr_z, v, v1 - v - 1);
        }
        --this.zzc;
        ++this.modCount;
        return Boolean.valueOf(z);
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

    public final void zza(boolean z) {
    }

    private final void zzb(int v) {
    }

    private final String zzc(int v) {
    }
}

