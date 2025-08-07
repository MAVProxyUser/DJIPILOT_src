package com.google.android.gms.internal.measurement;

import java.util.List;

final class zzfz extends zzfy {
    private zzfz() {
    }

    zzfz(zzfx zzfx0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfy
    final List zza(Object object0, long v) {
        List list0 = zzfz.zzc(object0, v);
        if(!((zzfl)list0).zza()) {
            int v1 = ((zzfl)list0).size();
            list0 = ((zzfl)list0).zza((v1 == 0 ? 10 : v1 << 1));
            zzib.zza(object0, v, list0);
        }
        return list0;
    }

    @Override  // com.google.android.gms.internal.measurement.zzfy
    final void zza(Object object0, Object object1, long v) {
        zzfl zzfl0 = zzfz.zzc(object0, v);
        zzfl zzfl1 = zzfz.zzc(object1, v);
        int v1 = zzfl0.size();
        int v2 = zzfl1.size();
        if(v1 > 0 && v2 > 0) {
            if(!zzfl0.zza()) {
                zzfl0 = zzfl0.zza(v2 + v1);
            }
            zzfl0.addAll(zzfl1);
        }
        if(v1 > 0) {
            zzfl1 = zzfl0;
        }
        zzib.zza(object0, v, zzfl1);
    }

    @Override  // com.google.android.gms.internal.measurement.zzfy
    final void zzb(Object object0, long v) {
    }

    private static zzfl zzc(Object object0, long v) {
    }
}

