package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

final class zzga extends zzfy {
    private static final Class zza;

    static {
    }

    private zzga() {
        super(null);
    }

    zzga(zzfx zzfx0) {
    }

    private static List zza(Object object0, long v, int v1) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfy
    final List zza(Object object0, long v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzfy
    final void zza(Object object0, Object object1, long v) {
        List list0 = zzga.zzc(object1, v);
        List list1 = zzga.zza(object0, v, list0.size());
        int v1 = list1.size();
        if(v1 > 0 && list0.size() > 0) {
            list1.addAll(list0);
        }
        if(v1 > 0) {
            list0 = list1;
        }
        zzib.zza(object0, v, list0);
    }

    @Override  // com.google.android.gms.internal.measurement.zzfy
    final void zzb(Object object0, long v) {
        List list1;
        List list0 = (List)zzib.zzf(object0, v);
        if((list0 instanceof zzfv)) {
            list1 = ((zzfv)list0).g_();
        }
        else {
            Class class0 = list0.getClass();
            if(zzga.zza.isAssignableFrom(class0)) {
                return;
            }
            if(((list0 instanceof zzha)) && ((list0 instanceof zzfl))) {
                if(((zzfl)list0).zza()) {
                    ((zzfl)list0).h_();
                }
                return;
            }
            list1 = Collections.unmodifiableList(list0);
        }
        zzib.zza(object0, v, list1);
    }

    private static List zzc(Object object0, long v) {
    }
}

