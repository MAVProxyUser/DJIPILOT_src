package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map.Entry;

final class zzew {
    final zzhi zza;
    private boolean zzb;
    private boolean zzc;
    private static final zzew zzd;

    static {
    }

    private zzew() {
    }

    private zzew(zzhi zzhi0) {
        this.zza = zzhi0;
        this.zzb();
    }

    private zzew(boolean z) {
    }

    @Override
    public final Object clone() throws CloneNotSupportedException {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    @Override
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public static int zza(zzey zzey0, Object object0) {
    }

    static int zza(zzim zzim0, int v, Object object0) {
    }

    public static zzew zza() {
    }

    private final Object zza(zzey zzey0) {
        Object object0 = this.zza.get(zzey0);
        if((object0 instanceof zzfp)) {
            zzfp zzfp0 = (zzfp)object0;
            return zzfp.zza();
        }
        return object0;
    }

    private static Object zza(Object object0) {
        if((object0 instanceof zzgt)) {
            return ((zzgt)object0).zza();
        }
        if((object0 instanceof byte[])) {
            byte[] arr_b = new byte[((byte[])object0).length];
            System.arraycopy(((byte[])object0), 0, arr_b, 0, ((byte[])object0).length);
            return arr_b;
        }
        return object0;
    }

    static void zza(zzen zzen0, zzim zzim0, int v, Object object0) throws IOException {
    }

    private static void zza(zzim zzim0, Object object0) {
    }

    private static boolean zza(Map.Entry map$Entry0) {
    }

    public final void zza(zzew zzew0) {
    }

    private static int zzb(zzim zzim0, Object object0) {
    }

    private final void zzb(zzey zzey0, Object object0) {
    }

    private final void zzb(Map.Entry map$Entry0) {
    }

    public final void zzb() {
        if(this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    private static int zzc(Map.Entry map$Entry0) {
    }

    public final boolean zzc() {
    }

    public final Iterator zzd() {
    }

    final Iterator zze() {
    }

    public final boolean zzf() {
        for(int v = 0; v < this.zza.zzc(); ++v) {
            if(!zzew.zza(this.zza.zzb(v))) {
                return false;
            }
        }
        for(Object object0: this.zza.zzd()) {
            if(zzew.zza(((Map.Entry)object0))) {
                continue;
            }
            return false;
        }
        return true;
    }

    public final int zzg() {
    }
}

