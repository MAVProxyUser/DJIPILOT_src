package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public final class zzfw extends zzdo implements zzfv, RandomAccess {
    private static final zzfw zza;
    private static final zzfv zzb;
    private final List zzc;

    static {
    }

    public zzfw() {
    }

    public zzfw(int v) {
    }

    private zzfw(ArrayList arrayList0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final void add(int v, Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean add(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean addAll(int v, Collection collection0) {
        this.zzc();
        if((collection0 instanceof zzfv)) {
            collection0 = ((zzfv)collection0).zzb();
        }
        boolean z = this.zzc.addAll(v, collection0);
        ++this.modCount;
        return z;
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean addAll(Collection collection0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final void clear() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.android.gms.internal.measurement.zzfv
    public final zzfv g_() {
    }

    @Override
    public final Object get(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final Object remove(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean remove(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean removeAll(Collection collection0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean retainAll(Collection collection0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final Object set(int v, Object object0) {
    }

    @Override
    public final int size() {
    }

    private static String zza(Object object0) {
        if((object0 instanceof String)) {
            return (String)object0;
        }
        return (object0 instanceof zzdu) ? ((zzdu)object0).zzb() : zzff.zzb(((byte[])object0));
    }

    @Override  // com.google.android.gms.internal.measurement.zzfl
    public final zzfl zza(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfv
    public final void zza(zzdu zzdu0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdo
    public final boolean zza() {
        return super.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.zzfv
    public final Object zzb(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfv
    public final List zzb() {
    }
}

