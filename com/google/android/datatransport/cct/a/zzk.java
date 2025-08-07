package com.google.android.datatransport.cct.a;

import java.util.List;

final class zzk extends zzr {
    static final class zza extends com.google.android.datatransport.cct.a.zzr.zza {
        private Long zza;
        private Long zzb;
        private zzp zzc;
        private Integer zzd;
        private String zze;
        private List zzf;
        private zzu zzg;

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        public com.google.android.datatransport.cct.a.zzr.zza zza(long v) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        public com.google.android.datatransport.cct.a.zzr.zza zza(zzp zzp0) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        public com.google.android.datatransport.cct.a.zzr.zza zza(zzu zzu0) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        com.google.android.datatransport.cct.a.zzr.zza zza(Integer integer0) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        com.google.android.datatransport.cct.a.zzr.zza zza(String s) {
            this.zze = s;
            return this;
        }

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        public com.google.android.datatransport.cct.a.zzr.zza zza(List list0) {
        }

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        public zzr zza() {
        }

        @Override  // com.google.android.datatransport.cct.a.zzr$zza
        public com.google.android.datatransport.cct.a.zzr.zza zzb(long v) {
            this.zzb = v;
            return this;
        }
    }

    private final long zza;
    private final long zzb;
    private final zzp zzc;
    private final Integer zzd;
    private final String zze;
    private final List zzf;
    private final zzu zzg;

    zzk(long v, long v1, zzp zzp0, Integer integer0, String s, List list0, zzu zzu0, zzj zzj0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof zzr)) {
            long v = ((zzr)object0).zzg();
            if(this.zza == v) {
                long v1 = ((zzr)object0).zzh();
                if(this.zzb != v1) {
                    return false;
                }
                zzp zzp0 = this.zzc;
                if(zzp0 == null) {
                    if(((zzk)(((zzr)object0))).zzc != null) {
                        return false;
                    }
                }
                else if(!zzp0.equals(((zzk)(((zzr)object0))).zzc)) {
                    return false;
                }
                Integer integer0 = this.zzd;
                if(integer0 == null) {
                    if(((zzk)(((zzr)object0))).zzd != null) {
                        return false;
                    }
                }
                else if(!integer0.equals(((zzk)(((zzr)object0))).zzd)) {
                    return false;
                }
                String s = this.zze;
                if(s == null) {
                    if(((zzk)(((zzr)object0))).zze != null) {
                        return false;
                    }
                }
                else if(!s.equals(((zzk)(((zzr)object0))).zze)) {
                    return false;
                }
                List list0 = this.zzf;
                if(list0 == null) {
                    if(((zzk)(((zzr)object0))).zzf != null) {
                        return false;
                    }
                }
                else if(!list0.equals(((zzk)(((zzr)object0))).zzf)) {
                    return false;
                }
                zzu zzu0 = this.zzg;
                return zzu0 == null ? ((zzk)(((zzr)object0))).zzg == null : zzu0.equals(((zzk)(((zzr)object0))).zzg);
            }
            return false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = ((((int)(this.zza ^ this.zza >>> 0x20)) ^ 1000003) * 1000003 ^ ((int)(this.zzb >>> 0x20 ^ this.zzb))) * 1000003;
        int v1 = 0;
        int v2 = this.zzc == null ? 0 : this.zzc.hashCode();
        int v3 = this.zzd == null ? 0 : this.zzd.hashCode();
        int v4 = this.zze == null ? 0 : this.zze.hashCode();
        int v5 = this.zzf == null ? 0 : this.zzf.hashCode();
        zzu zzu0 = this.zzg;
        if(zzu0 != null) {
            v1 = zzu0.hashCode();
        }
        return ((((v ^ v2) * 1000003 ^ v3) * 1000003 ^ v4) * 1000003 ^ v5) * 1000003 ^ v1;
    }

    @Override
    public String toString() {
        return "LogRequest{requestTimeMs=" + this.zza + ", requestUptimeMs=" + this.zzb + ", clientInfo=" + this.zzc + ", logSource=" + this.zzd + ", logSourceName=" + this.zze + ", logEvents=" + this.zzf + ", qosTier=" + this.zzg + "}";
    }

    @Override  // com.google.android.datatransport.cct.a.zzr
    public zzp zzb() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzr
    public List zzc() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzr
    public Integer zzd() {
        return this.zzd;
    }

    @Override  // com.google.android.datatransport.cct.a.zzr
    public String zze() {
    }

    @Override  // com.google.android.datatransport.cct.a.zzr
    public zzu zzf() {
        return this.zzg;
    }

    @Override  // com.google.android.datatransport.cct.a.zzr
    public long zzg() {
        return this.zza;
    }

    @Override  // com.google.android.datatransport.cct.a.zzr
    public long zzh() {
    }
}

