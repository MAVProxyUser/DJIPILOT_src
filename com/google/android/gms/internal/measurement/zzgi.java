package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class zzgi extends LinkedHashMap {
    private boolean zza;
    private static final zzgi zzb;

    static {
    }

    private zzgi() {
    }

    private zzgi(Map map0) {
        super(map0);
        this.zza = true;
    }

    @Override
    public final void clear() {
    }

    @Override
    public final Set entrySet() {
        return this.isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override
    public final boolean equals(Object object0) {
        if((object0 instanceof Map)) {
            if(this != ((Map)object0)) {
                if(this.size() != ((Map)object0).size()) {
                    return false;
                }
                for(Object object1: this.entrySet()) {
                    if(((Map)object0).containsKey(((Map.Entry)object1).getKey())) {
                        Object object2 = ((Map.Entry)object1).getValue();
                        Object object3 = ((Map)object0).get(((Map.Entry)object1).getKey());
                        if((!(object2 instanceof byte[]) || !(object3 instanceof byte[]) ? object2.equals(object3) : Arrays.equals(((byte[])object2), ((byte[])object3)))) {
                            continue;
                        }
                        return false;
                    }
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
    }

    @Override
    public final Object put(Object object0, Object object1) {
        this.zze();
        zzff.zza(object0);
        zzff.zza(object1);
        return super.put(object0, object1);
    }

    @Override
    public final void putAll(Map map0) {
    }

    @Override
    public final Object remove(Object object0) {
    }

    private static int zza(Object object0) {
    }

    public static zzgi zza() {
    }

    public final void zza(zzgi zzgi0) {
    }

    public final zzgi zzb() {
    }

    public final void zzc() {
    }

    public final boolean zzd() {
    }

    private final void zze() {
    }
}

