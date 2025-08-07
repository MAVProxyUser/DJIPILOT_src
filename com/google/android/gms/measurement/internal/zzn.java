package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzn extends zzkp {
    private String zzb;
    private Set zzc;
    private Map zzd;
    private Long zze;
    private Long zzf;

    zzn(zzks zzks0) {
    }

    private final zzp zza(int v) {
        if(this.zzd.containsKey(Integer.valueOf(v))) {
            return (zzp)this.zzd.get(Integer.valueOf(v));
        }
        zzp zzp0 = new zzp(this, this.zzb, null);
        this.zzd.put(Integer.valueOf(v), zzp0);
        return zzp0;
    }

    private final boolean zza(int v, int v1) {
        return this.zzd.get(Integer.valueOf(v)) == null ? false : ((zzp)this.zzd.get(Integer.valueOf(v))).zzd.get(v1);
    }

    final List zza(String s, List list0, List list1, Long long0, Long long1) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkp
    protected final boolean zze() {
    }
}

