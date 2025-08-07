package com.google.android.datatransport.cct;

import com.google.android.datatransport.runtime.EncodedDestination;
import java.nio.charset.Charset;
import java.util.Set;

public final class CCTDestination implements EncodedDestination {
    public static final CCTDestination INSTANCE;
    public static final CCTDestination LEGACY_INSTANCE;
    static final String zza;
    static final String zzb;
    private static final String zzc;
    private static final Set zzd;
    private final String zze;
    private final String zzf;

    static {
    }

    public CCTDestination(String s, String s1) {
    }

    public byte[] asByteArray() {
        return this.zzf != null || this.zze != null ? String.format("%s%s%s%s", "1$", this.zze, "\\", (this.zzf == null ? "" : this.zzf)).getBytes(Charset.forName("UTF-8")) : null;
    }

    public static CCTDestination fromByteArray(byte[] arr_b) {
        String s = new String(arr_b, Charset.forName("UTF-8"));
        if(s.startsWith("1$")) {
            String[] arr_s = s.substring(2).split("\\Q\\\\E", 2);
            if(arr_s.length == 2) {
                String s1 = arr_s[0];
                if(!s1.isEmpty()) {
                    String s2 = arr_s[1];
                    if(s2.isEmpty()) {
                        s2 = null;
                    }
                    return new CCTDestination(s1, s2);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    public String getAPIKey() {
    }

    public String getEndPoint() {
    }

    @Override  // com.google.android.datatransport.runtime.Destination
    public byte[] getExtras() {
    }

    @Override  // com.google.android.datatransport.runtime.Destination
    public String getName() {
    }

    @Override  // com.google.android.datatransport.runtime.EncodedDestination
    public Set getSupportedEncodings() {
        return CCTDestination.zzd;
    }
}

