package com.google.android.gms.internal.measurement;

import java.io.IOException;

final class zzdq {
    static int zza(int v, byte[] arr_b, int v1, int v2, zzdt zzdt0) throws zzfo {
    }

    static int zza(int v, byte[] arr_b, int v1, int v2, zzfl zzfl0, zzdt zzdt0) {
    }

    static int zza(int v, byte[] arr_b, int v1, int v2, zzhy zzhy0, zzdt zzdt0) throws zzfo {
    }

    static int zza(int v, byte[] arr_b, int v1, zzdt zzdt0) {
        int v2 = arr_b[v1];
        if(v2 >= 0) {
            zzdt0.zza = v & 0x7F | v2 << 7;
            return v1 + 1;
        }
        int v3 = v & 0x7F | (v2 & 0x7F) << 7;
        int v4 = arr_b[v1 + 1];
        if(v4 >= 0) {
            zzdt0.zza = v3 | v4 << 14;
            return v1 + 2;
        }
        int v5 = v3 | (v4 & 0x7F) << 14;
        int v6 = arr_b[v1 + 2];
        if(v6 >= 0) {
            zzdt0.zza = v5 | v6 << 21;
            return v1 + 3;
        }
        int v7 = v5 | (v6 & 0x7F) << 21;
        int v8 = v1 + 4;
        int v9 = arr_b[v1 + 3];
        if(v9 >= 0) {
            zzdt0.zza = v7 | v9 << 28;
            return v8;
        }
        while(arr_b[v8] < 0) {
            ++v8;
        }
        zzdt0.zza = v7 | (v9 & 0x7F) << 28;
        return v8 + 1;
    }

    static int zza(zzhd zzhd0, int v, byte[] arr_b, int v1, int v2, zzfl zzfl0, zzdt zzdt0) throws IOException {
    }

    static int zza(zzhd zzhd0, byte[] arr_b, int v, int v1, int v2, zzdt zzdt0) throws IOException {
    }

    static int zza(zzhd zzhd0, byte[] arr_b, int v, int v1, zzdt zzdt0) throws IOException {
    }

    static int zza(byte[] arr_b, int v) {
    }

    static int zza(byte[] arr_b, int v, zzdt zzdt0) {
    }

    static int zza(byte[] arr_b, int v, zzfl zzfl0, zzdt zzdt0) throws IOException {
    }

    static int zzb(byte[] arr_b, int v, zzdt zzdt0) {
    }

    static long zzb(byte[] arr_b, int v) {
    }

    static double zzc(byte[] arr_b, int v) {
    }

    static int zzc(byte[] arr_b, int v, zzdt zzdt0) throws zzfo {
    }

    static float zzd(byte[] arr_b, int v) {
    }

    static int zzd(byte[] arr_b, int v, zzdt zzdt0) throws zzfo {
    }

    static int zze(byte[] arr_b, int v, zzdt zzdt0) throws zzfo {
    }
}

