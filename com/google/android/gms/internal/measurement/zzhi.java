package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

class zzhi extends AbstractMap {
    private final int zza;
    private List zzb;
    private Map zzc;
    private boolean zzd;
    private volatile zzhp zze;
    private Map zzf;
    private volatile zzhj zzg;

    private zzhi(int v) {
    }

    zzhi(int v, zzhh zzhh0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean containsKey(Object object0) {
    }

    @Override
    public Set entrySet() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Object get(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.zzc();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += ((zzhn)this.zzb.get(v1)).hashCode();
        }
        return this.zzc.size() <= 0 ? v2 : v2 + this.zzc.hashCode();
    }

    @Override
    public Object put(Object object0, Object object1) {
    }

    @Override
    public Object remove(Object object0) {
    }

    @Override
    public int size() {
    }

    private final int zza(Comparable comparable0) {
    }

    static zzhi zza(int v) {
    }

    static Object zza(zzhi zzhi0, int v) {
        return zzhi0.zzc(v);
    }

    static void zza(zzhi zzhi0) {
    }

    public final Object zza(Comparable comparable0, Object object0) {
        this.zzf();
        int v = this.zza(comparable0);
        if(v >= 0) {
            return ((zzhn)this.zzb.get(v)).setValue(object0);
        }
        this.zzf();
        if((this.zzb.isEmpty()) && !(this.zzb instanceof ArrayList)) {
            this.zzb = new ArrayList(this.zza);
        }
        if(-(v + 1) >= this.zza) {
            return this.zzg().put(comparable0, object0);
        }
        int v1 = this.zza;
        if(this.zzb.size() == v1) {
            zzhn zzhn0 = (zzhn)this.zzb.remove(v1 - 1);
            this.zzg().put(((Comparable)zzhn0.getKey()), zzhn0.getValue());
        }
        this.zzb.add(-(v + 1), new zzhn(this, comparable0, object0));
        return null;
    }

    public void zza() {
    }

    static List zzb(zzhi zzhi0) {
        return zzhi0.zzb;
    }

    public final Map.Entry zzb(int v) {
    }

    public final boolean zzb() {
    }

    private final Object zzc(int v) {
    }

    public final int zzc() {
        return this.zzb.size();
    }

    static Map zzd(zzhi zzhi0) {
    }

    public final Iterable zzd() {
    }

    final Set zze() {
    }

    private final void zzf() {
    }

    private final SortedMap zzg() {
    }
}

