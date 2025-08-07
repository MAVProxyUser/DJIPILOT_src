package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public final class zzhr extends zze {
    protected zzio zza;
    protected boolean zzb;
    private zzhq zzc;
    private final Set zzd;
    private boolean zze;
    private final AtomicReference zzf;

    protected zzhr(zzgq zzgq0) {
    }

    static void zza(zzhr zzhr0) {
    }

    static void zza(zzhr zzhr0, Bundle bundle0) {
        zzhr0.zzc(bundle0);
    }

    static void zza(zzhr zzhr0, boolean z) {
    }

    private final void zza(String s, String s1, long v, Object object0) {
    }

    public final ArrayList zza(String s, String s1) {
    }

    public final ArrayList zza(String s, String s1, String s2) {
    }

    public final Map zza(String s, String s1, String s2, boolean z) {
    }

    public final Map zza(String s, String s1, boolean z) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zza() {
    }

    public final void zza(long v) {
    }

    public final void zza(Bundle bundle0) {
    }

    public final void zza(Bundle bundle0, long v) {
    }

    public final void zza(zzhp zzhp0) {
        this.zzb();
        this.zzw();
        Preconditions.checkNotNull(zzhp0);
        if(!this.zzd.add(zzhp0)) {
            this.zzr().zzi().zza("OnEventListener already registered");
        }
    }

    public final void zza(zzhq zzhq0) {
        this.zzd();
        this.zzb();
        this.zzw();
        if(zzhq0 != null) {
            zzhq zzhq1 = this.zzc;
            if(zzhq0 != zzhq1) {
                Preconditions.checkState(zzhq1 == null, "EventInterceptor already set.");
            }
        }
        this.zzc = zzhq0;
    }

    final void zza(String s) {
        this.zzf.set(s);
    }

    final void zza(String s, String s1, long v, Bundle bundle0) {
    }

    protected final void zza(String s, String s1, long v, Bundle bundle0, boolean z, boolean z1, boolean z2, String s2) {
    }

    public final void zza(String s, String s1, Bundle bundle0) {
        this.zza(s, s1, bundle0, true, true, this.zzm().currentTimeMillis());
    }

    public final void zza(String s, String s1, Bundle bundle0, boolean z) {
    }

    public final void zza(String s, String s1, Bundle bundle0, boolean z, boolean z1, long v) {
    }

    final void zza(String s, String s1, Object object0, long v) {
    }

    public final void zza(String s, String s1, Object object0, boolean z) {
    }

    public final void zza(String s, String s1, Object object0, boolean z, long v) {
        if(s == null) {
            s = "app";
        }
        int v1 = 6;
        int v2 = 0;
        if(z) {
            v1 = this.zzp().zzc(s1);
        }
        else {
            zzla zzla0 = this.zzp();
            if(zzla0.zza("user property", s1)) {
                if(!zzla0.zza("user property", zzhn.zza, s1)) {
                    v1 = 15;
                }
                else if(zzla0.zza("user property", 24, s1)) {
                    v1 = 0;
                }
            }
        }
        if(v1 != 0) {
            this.zzp();
            String s2 = zzla.zza(s1, 24, true);
            if(s1 != null) {
                v2 = s1.length();
            }
            this.zzx.zzi().zza(v1, "_ev", s2, v2);
            return;
        }
        if(object0 != null) {
            int v3 = this.zzp().zzb(s1, object0);
            if(v3 != 0) {
                this.zzp();
                String s3 = zzla.zza(s1, 24, true);
                if(((object0 instanceof String)) || ((object0 instanceof CharSequence))) {
                    v2 = String.valueOf(object0).length();
                }
                this.zzx.zzi().zza(v3, "_ev", s3, v2);
                return;
            }
            Object object1 = this.zzp().zzc(s1, object0);
            if(object1 != null) {
                this.zza(s, s1, v, object1);
            }
            return;
        }
        this.zza(s, s1, v, null);
    }

    public final void zza(String s, String s1, String s2, Bundle bundle0) {
    }

    public final void zza(boolean z) {
    }

    public final void zzab() {
    }

    public final Boolean zzac() {
    }

    public final String zzad() {
    }

    public final Long zzae() {
    }

    public final Integer zzaf() {
    }

    public final Double zzag() {
    }

    public final String zzah() {
        this.zzb();
        return (String)this.zzf.get();
    }

    public final void zzai() {
    }

    public final String zzaj() {
        zziv zziv0 = this.zzx.zzv().zzac();
        return zziv0 == null ? null : zziv0.zza;
    }

    public final String zzak() {
    }

    public final String zzal() {
    }

    private final void zzam() {
    }

    private final ArrayList zzb(String s, String s1, String s2) {
    }

    private final Map zzb(String s, String s1, String s2, boolean z) {
    }

    private final void zzb(Bundle bundle0, long v) {
    }

    static void zzb(zzhr zzhr0, Bundle bundle0) {
    }

    private final void zzb(String s, String s1, long v, Bundle bundle0, boolean z, boolean z1, boolean z2, String s2) {
    }

    private final void zzb(String s, String s1, String s2, Bundle bundle0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzb() {
        super.zzb();
    }

    public final void zzb(long v) {
    }

    public final void zzb(Bundle bundle0) {
    }

    public final void zzb(zzhp zzhp0) {
        this.zzb();
        this.zzw();
        Preconditions.checkNotNull(zzhp0);
        if(!this.zzd.remove(zzhp0)) {
            this.zzr().zzi().zza("OnEventListener had not been registered");
        }
    }

    final void zzb(String s, String s1, Bundle bundle0) {
        this.zzb();
        this.zzd();
        this.zza(s, s1, this.zzm().currentTimeMillis(), bundle0);
    }

    public final void zzb(boolean z) {
    }

    private final void zzc(Bundle bundle0) {
    }

    public final String zzc(long v) {
        if(this.zzq().zzg()) {
            this.zzr().zzf().zza("Cannot retrieve app instance id from analytics worker thread");
            return null;
        }
        if(zzw.zza()) {
            this.zzr().zzf().zza("Cannot retrieve app instance id from main thread");
            return null;
        }
        long v1 = this.zzm().elapsedRealtime();
        String s = this.zze(120000L);
        long v2 = this.zzm().elapsedRealtime() - v1;
        return s != null || v2 >= 120000L ? s : this.zze(120000L - v2);
    }

    public final List zzc(boolean z) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzc() {
        super.zzc();
    }

    public final void zzc(String s, String s1, Bundle bundle0) {
    }

    private final void zzd(Bundle bundle0) {
    }

    private final void zzd(boolean z) {
        this.zzd();
        this.zzb();
        this.zzw();
        this.zzr().zzw().zza("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        this.zzs().zzb(z);
        this.zzam();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzd() {
    }

    public final void zzd(long v) {
    }

    private final String zze(long v) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzb zze() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzhr zzf() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzfg zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziz zzh() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziy zzi() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzff zzj() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzke zzk() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzla zzp() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzgj zzq() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzfj zzr() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
        return super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
        return super.zzt();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzw zzu() {
        return super.zzu();
    }

    @Override  // com.google.android.gms.measurement.internal.zze
    protected final boolean zzz() {
        return false;
    }
}

