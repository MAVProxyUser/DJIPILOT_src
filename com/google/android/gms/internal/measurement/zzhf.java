package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

final class zzhf {
    private static final Class zza;
    private static final zzhv zzb;
    private static final zzhv zzc;
    private static final zzhv zzd;

    static {
    }

    static int zza(int v, Object object0, zzhd zzhd0) {
    }

    static int zza(int v, List list0) {
    }

    static int zza(int v, List list0, zzhd zzhd0) {
    }

    static int zza(int v, List list0, boolean z) {
    }

    static int zza(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if((list0 instanceof zzgc)) {
            v2 = 0;
            while(v1 < v) {
                v2 += zzen.zzd(((zzgc)list0).zzb(v1));
                ++v1;
            }
        }
        else {
            v2 = 0;
            while(v1 < v) {
                v2 += zzen.zzd(((Long)list0.get(v1)).longValue());
                ++v1;
            }
        }
        return v2;
    }

    public static zzhv zza() {
    }

    private static zzhv zza(boolean z) {
    }

    static Object zza(int v, int v1, Object object0, zzhv zzhv0) {
    }

    static Object zza(int v, List list0, zzfk zzfk0, Object object0, zzhv zzhv0) {
    }

    public static void zza(int v, List list0, zzis zzis0) throws IOException {
    }

    public static void zza(int v, List list0, zzis zzis0, zzhd zzhd0) throws IOException {
    }

    public static void zza(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static void zza(zzes zzes0, Object object0, Object object1) {
    }

    static void zza(zzgh zzgh0, Object object0, Object object1, long v) {
        zzib.zza(object0, v, zzgh0.zza(zzib.zzf(object0, v), zzib.zzf(object1, v)));
    }

    static void zza(zzhv zzhv0, Object object0, Object object1) {
    }

    public static void zza(Class class0) {
    }

    static boolean zza(Object object0, Object object1) {
    }

    static int zzb(int v, List list0) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        int v3 = v1 * zzen.zze(v);
        for(int v2 = 0; v2 < list0.size(); ++v2) {
            v3 += zzen.zzb(((zzdu)list0.get(v2)));
        }
        return v3;
    }

    static int zzb(int v, List list0, zzhd zzhd0) {
    }

    static int zzb(int v, List list0, boolean z) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : zzhf.zzb(list0) + v1 * zzen.zze(v);
    }

    static int zzb(List list0) {
    }

    public static zzhv zzb() {
    }

    public static void zzb(int v, List list0, zzis zzis0) throws IOException {
        if(list0 != null && !list0.isEmpty()) {
            zzis0.zzb(v, list0);
        }
    }

    public static void zzb(int v, List list0, zzis zzis0, zzhd zzhd0) throws IOException {
        if(list0 != null && !list0.isEmpty()) {
            zzis0.zzb(v, list0, zzhd0);
        }
    }

    public static void zzb(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zzc(int v, List list0, boolean z) {
    }

    static int zzc(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if((list0 instanceof zzgc)) {
            v2 = 0;
            while(v1 < v) {
                v2 += zzen.zzf(((zzgc)list0).zzb(v1));
                ++v1;
            }
        }
        else {
            v2 = 0;
            while(v1 < v) {
                v2 += zzen.zzf(((Long)list0.get(v1)).longValue());
                ++v1;
            }
        }
        return v2;
    }

    public static zzhv zzc() {
    }

    public static void zzc(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zzd(int v, List list0, boolean z) {
    }

    static int zzd(List list0) {
    }

    private static Class zzd() {
    }

    public static void zzd(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zze(int v, List list0, boolean z) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : zzhf.zze(list0) + v1 * zzen.zze(v);
    }

    static int zze(List list0) {
    }

    private static Class zze() {
    }

    public static void zze(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zzf(int v, List list0, boolean z) {
    }

    static int zzf(List list0) {
    }

    public static void zzf(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zzg(int v, List list0, boolean z) {
    }

    static int zzg(List list0) {
    }

    public static void zzg(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zzh(int v, List list0, boolean z) {
    }

    static int zzh(List list0) {
        return list0.size() << 2;
    }

    public static void zzh(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zzi(int v, List list0, boolean z) {
    }

    static int zzi(List list0) {
    }

    public static void zzi(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    static int zzj(int v, List list0, boolean z) {
    }

    static int zzj(List list0) {
    }

    public static void zzj(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    public static void zzk(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    public static void zzl(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    public static void zzm(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }

    public static void zzn(int v, List list0, zzis zzis0, boolean z) throws IOException {
    }
}

