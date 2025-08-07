package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzbo.zzb.zza;
import com.google.android.gms.internal.measurement.zzbo.zzb;
import com.google.android.gms.internal.measurement.zzfd;
import com.google.android.gms.internal.measurement.zzju;
import java.util.Map;

public final class zzgk extends zzkp implements zzz {
    private static int zzb;
    private static int zzc;
    private final Map zzd;
    private final Map zze;
    private final Map zzf;
    private final Map zzg;
    private final Map zzh;
    private final Map zzi;

    static {
    }

    zzgk(zzks zzks0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzn e_() {
    }

    private final zzb zza(String s, byte[] arr_b) {
    }

    private static Map zza(zzb zzbo$zzb0) {
    }

    private final void zza(String s, zza zzbo$zzb$zza0) {
        ArrayMap arrayMap0 = new ArrayMap();
        ArrayMap arrayMap1 = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        if(zzbo$zzb$zza0 != null) {
            for(int v = 0; v < zzbo$zzb$zza0.zza(); ++v) {
                com.google.android.gms.internal.measurement.zzbo.zza.zza zzbo$zza$zza0 = (com.google.android.gms.internal.measurement.zzbo.zza.zza)zzbo$zzb$zza0.zza(v).zzbm();
                this.zzr().zzi().zza("EventConfig contained null event name");
            }
        }
        this.zze.put(s, arrayMap0);
        this.zzf.put(s, arrayMap1);
        this.zzh.put(s, arrayMap2);
    }

    protected final zzb zza(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzz
    public final String zza(String s, String s1) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zza() {
    }

    protected final boolean zza(String s, byte[] arr_b, String s1) {
    }

    protected final String zzb(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzb() {
    }

    final boolean zzb(String s, String s1) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzc() {
        super.zzc();
    }

    protected final void zzc(String s) {
    }

    final boolean zzc(String s, String s1) {
        this.zzd();
        this.zzi(s);
        if("ecommerce_purchase".equals(s1)) {
            return true;
        }
        if(zzju.zzb()) {
            zzfc zzfc0 = zzap.zzde;
            if((this.zzt().zza(zzfc0)) && (("purchase".equals(s1)) || ("refund".equals(s1)))) {
                return true;
            }
        }
        Map map0 = (Map)this.zzf.get(s);
        if(map0 != null) {
            Boolean boolean0 = (Boolean)map0.get(s1);
            return boolean0 == null ? false : boolean0.booleanValue();
        }
        return false;
    }

    final int zzd(String s, String s1) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzd() {
        super.zzd();
    }

    final void zzd(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkp
    protected final boolean zze() {
        return false;
    }

    final boolean zze(String s) {
    }

    final long zzf(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzkw zzg() {
    }

    final boolean zzg(String s) {
    }

    final boolean zzh(String s) {
        return "1".equals(this.zza(s, "measurement.upload.blacklist_public"));
    }

    private final void zzi(String s) {
        this.zzak();
        this.zzd();
        Preconditions.checkNotEmpty(s);
        if(this.zzg.get(s) == null) {
            byte[] arr_b = this.zzi().zzd(s);
            if(arr_b == null) {
                this.zzd.put(s, null);
                this.zze.put(s, null);
                this.zzf.put(s, null);
                this.zzg.put(s, null);
                this.zzi.put(s, null);
                this.zzh.put(s, null);
                return;
            }
            zza zzbo$zzb$zza0 = (zza)this.zza(s, arr_b).zzbm();
            this.zza(s, zzbo$zzb$zza0);
            Map map0 = zzgk.zza(((zzb)(((zzfd)zzbo$zzb$zza0.zzu()))));
            this.zzd.put(s, map0);
            zzb zzbo$zzb0 = (zzb)(((zzfd)zzbo$zzb$zza0.zzu()));
            this.zzg.put(s, zzbo$zzb0);
            this.zzi.put(s, null);
        }
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzac zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzgk zzj() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzla zzp() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzgj zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzfj zzr() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzw zzu() {
    }
}

