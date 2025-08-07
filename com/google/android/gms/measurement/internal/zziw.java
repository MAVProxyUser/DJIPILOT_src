package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

public final class zziw {
    public static Object zza(Object object0) {
    }

    public static String zza(String s, String[] arr_s, String[] arr_s1) {
        boolean z;
        Preconditions.checkNotNull(arr_s);
        Preconditions.checkNotNull(arr_s1);
        int v = Math.min(arr_s.length, arr_s1.length);
        for(int v1 = 0; v1 < v; ++v1) {
            String s1 = arr_s[v1];
            if(s == null && s1 == null) {
                z = true;
            }
            else {
                z = s == null ? false : s.equals(s1);
            }
            if(z) {
                return arr_s1[v1];
            }
        }
        return null;
    }
}

