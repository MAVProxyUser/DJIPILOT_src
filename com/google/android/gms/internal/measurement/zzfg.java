package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzfg extends zzdo implements zzfj, zzha, RandomAccess {
    private static final zzfg zza;
    private int[] zzb;
    private int zzc;

    static {
    }

    zzfg() {
    }

    private zzfg(int[] arr_v, int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final void add(int v, Object object0) {
        int v1 = (int)(((Integer)object0));
        this.zzc();
        if(v >= 0) {
            int v2 = this.zzc;
            if(v <= v2) {
                int[] arr_v = this.zzb;
                if(v2 < arr_v.length) {
                    System.arraycopy(arr_v, v, arr_v, v + 1, v2 - v);
                }
                else {
                    int[] arr_v1 = new int[v2 * 3 / 2 + 1];
                    System.arraycopy(arr_v, 0, arr_v1, 0, v);
                    System.arraycopy(this.zzb, v, arr_v1, v + 1, this.zzc - v);
                    this.zzb = arr_v1;
                }
                this.zzb[v] = v1;
                ++this.zzc;
                ++this.modCount;
                return;
            }
        }
        throw new IndexOutOfBoundsException(this.zzf(v));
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
        return this.zzc(v);
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final int hashCode() {
    }

    @Override
    public final int indexOf(Object object0) {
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
        return this.zzc;
    }

    @Override  // com.google.android.gms.internal.measurement.zzfl
    public final zzfl zza(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfj
    public final zzfj zzb(int v) {
        if(v >= this.zzc) {
            return new zzfg(Arrays.copyOf(this.zzb, v), this.zzc);
        }
        throw new IllegalArgumentException();
    }

    public final int zzc(int v) {
        this.zze(v);
        return this.zzb[v];
    }

    public static zzfg zzd() {
    }

    public final void zzd(int v) {
    }

    private final void zze(int v) {
    }

    private final String zzf(int v) {
    }
}

