package com.google.android.gms.internal.measurement;

import java.util.Collection;
import java.util.RandomAccess;

final class zzfc extends zzdo implements zzfl, zzha, RandomAccess {
    private static final zzfc zza;
    private float[] zzb;
    private int zzc;

    static {
    }

    zzfc() {
    }

    private zzfc(float[] arr_f, int v) {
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
    }

    @Override
    public final Object get(int v) {
        this.zzb(v);
        return (float)this.zzb[v];
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final int hashCode() {
    }

    @Override
    public final int indexOf(Object object0) {
        if(!(object0 instanceof Float)) {
            return -1;
        }
        float f = (float)(((Float)object0));
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.zzb[v1] == f) {
                return v1;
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
        this.zzc();
        this.zzb(v);
        float[] arr_f = this.zzb;
        float f = arr_f[v];
        arr_f[v] = (float)(((Float)object0));
        return f;
    }

    @Override
    public final int size() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfl
    public final zzfl zza(int v) {
    }

    public final void zza(float f) {
    }

    private final void zzb(int v) {
    }

    private final String zzc(int v) {
        return "Index:" + v + ", Size:" + this.zzc;
    }
}

