package com.google.android.datatransport.cct;

public final class zzd {
    static String zza(String s, String s1) {
        int v = s.length() - s1.length();
        if(v >= 0 && v <= 1) {
            StringBuilder stringBuilder0 = new StringBuilder(s1.length() + s.length());
            for(int v1 = 0; v1 < s.length(); ++v1) {
                stringBuilder0.append(s.charAt(v1));
                if(s1.length() > v1) {
                    stringBuilder0.append(s1.charAt(v1));
                }
            }
            return stringBuilder0.toString();
        }
        throw new IllegalArgumentException("Invalid input received");
    }
}

