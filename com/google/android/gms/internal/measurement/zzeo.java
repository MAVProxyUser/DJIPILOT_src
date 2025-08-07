package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzeo extends zzdo implements zzfl, zzha, RandomAccess {
    private static final zzeo zza;
    private double[] zzb;
    private int zzc;

    static {
    }

    zzeo() {
    }

    private zzeo(double[] arr_f, int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final void add(int v, Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean add(Object object0) {
        this.zza(((Double)object0).doubleValue());
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean addAll(Collection collection0) {
        this.zzc();
        zzff.zza(collection0);
        if(!(collection0 instanceof zzeo)) {
            return super.addAll(collection0);
        }
        int v = ((zzeo)collection0).zzc;
        if(v == 0) {
            return false;
        }
        int v1 = this.zzc;
        if(0x7FFFFFFF - v1 >= v) {
            int v2 = v1 + v;
            double[] arr_f = this.zzb;
            if(v2 > arr_f.length) {
                this.zzb = Arrays.copyOf(arr_f, v2);
            }
            System.arraycopy(((zzeo)collection0).zzb, 0, this.zzb, this.zzc, ((zzeo)collection0).zzc);
            this.zzc = v2;
            ++this.modCount;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override
    public final boolean contains(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean equals(Object object0) {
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

    public final void zza(double f) {
        this.zzc();
        int v = this.zzc;
        double[] arr_f = this.zzb;
        if(v == arr_f.length) {
            double[] arr_f1 = new double[v * 3 / 2 + 1];
            System.arraycopy(arr_f, 0, arr_f1, 0, v);
            this.zzb = arr_f1;
        }
        int v1 = this.zzc;
        this.zzc = v1 + 1;
        this.zzb[v1] = f;
    }

    private final void zzb(int v) {
    }

    private final String zzc(int v) {
    }
}

