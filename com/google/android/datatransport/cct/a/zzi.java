package com.google.android.datatransport.cct.a;

import java.util.Arrays;

final class zzi extends zzq {
    static final class zza extends com.google.android.datatransport.cct.a.zzq.zza {
        private Long zza;
        private Integer zzb;
        private Long zzc;
        private byte[] zzd;
        private String zze;
        private Long zzf;
        private zzt zzg;

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        public com.google.android.datatransport.cct.a.zzq.zza zza(long v) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        public com.google.android.datatransport.cct.a.zzq.zza zza(zzt zzt0) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        public com.google.android.datatransport.cct.a.zzq.zza zza(Integer integer0) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        com.google.android.datatransport.cct.a.zzq.zza zza(String s) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        com.google.android.datatransport.cct.a.zzq.zza zza(byte[] arr_b) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        public zzq zza() {
            String s = this.zza == null ? " eventTimeMs" : "";
            if(this.zzc == null) {
                s = s + " eventUptimeMs";
            }
            if(this.zzf == null) {
                s = s + " timezoneOffsetSeconds";
            }
            if(s.isEmpty()) {
                return new zzi(((long)this.zza), this.zzb, ((long)this.zzc), this.zzd, this.zze, ((long)this.zzf), this.zzg, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        public com.google.android.datatransport.cct.a.zzq.zza zzb(long v) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzq$zza
        public com.google.android.datatransport.cct.a.zzq.zza zzc(long v) {
            this.zzf = v;
            return this;
        }
    }

    private final long zza;
    private final Integer zzb;
    private final long zzc;
    private final byte[] zzd;
    private final String zze;
    private final long zzf;
    private final zzt zzg;

    zzi(long v, Integer integer0, long v1, byte[] arr_b, String s, long v2, zzt zzt0, zzh zzh0) {
        this.zza = v;
        this.zzb = integer0;
        this.zzc = v1;
        this.zzd = arr_b;
        this.zze = s;
        this.zzf = v2;
        this.zzg = zzt0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "LogEvent{eventTimeMs=" + this.zza + ", eventCode=" + this.zzb + ", eventUptimeMs=" + this.zzc + ", sourceExtension=" + Arrays.toString(this.zzd) + ", sourceExtensionJsonProto3=" + this.zze + ", timezoneOffsetSeconds=" + this.zzf + ", networkConnectionInfo=" + this.zzg + "}";
    }

    @Override  // com.google.android.datatransport.cct.a.zzq
    public Integer zza() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzq
    public long zzb() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzq
    public long zzc() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzq
    public zzt zzd() {
        return this.zzg;
    }

    @Override  // com.google.android.datatransport.cct.a.zzq
    public byte[] zze() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzq
    public String zzf() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzq
    public long zzg() {
        return this.zzf;
    }
}

