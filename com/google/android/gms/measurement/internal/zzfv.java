package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

final class zzfv extends zzhk {
    static final Pair zza;
    private boolean zzaa;
    private long zzab;
    public zzfz zzb;
    public final zzga zzc;
    public final zzga zzd;
    public final zzga zze;
    public final zzga zzf;
    public final zzga zzg;
    public final zzga zzh;
    public final zzga zzi;
    public final zzgc zzj;
    public final zzga zzk;
    public final zzga zzl;
    public final zzfx zzm;
    public final zzgc zzn;
    public final zzfx zzo;
    public final zzfx zzp;
    public final zzga zzq;
    public final zzga zzr;
    public boolean zzs;
    public zzfx zzt;
    public zzfx zzu;
    public zzga zzv;
    public final zzgc zzw;
    private SharedPreferences zzy;
    private String zzz;

    static {
    }

    zzfv(zzgq zzgq0) {
        super(zzgq0);
        this.zzc = new zzga(this, "last_upload", 0L);
        this.zzd = new zzga(this, "last_upload_attempt", 0L);
        this.zze = new zzga(this, "backoff", 0L);
        this.zzf = new zzga(this, "last_delete_stale", 0L);
        this.zzk = new zzga(this, "time_before_start", 10000L);
        this.zzl = new zzga(this, "session_timeout", 1800000L);
        this.zzm = new zzfx(this, "start_new_session", true);
        this.zzq = new zzga(this, "last_pause_time", 0L);
        this.zzr = new zzga(this, "time_active", 0L);
        this.zzn = new zzgc(this, "non_personalized_ads", null);
        this.zzo = new zzfx(this, "use_dynamite_api", false);
        this.zzp = new zzfx(this, "allow_remote_dynamite", false);
        this.zzg = new zzga(this, "midnight_offset", 0L);
        this.zzh = new zzga(this, "first_open_time", 0L);
        this.zzi = new zzga(this, "app_install_time", 0L);
        this.zzj = new zzgc(this, "app_instance_id", null);
        this.zzt = new zzfx(this, "app_backgrounded", false);
        this.zzu = new zzfx(this, "deep_link_retrieval_complete", false);
        this.zzv = new zzga(this, "deep_link_retrieval_attempts", 0L);
        this.zzw = new zzgc(this, "firebase_feature_rollouts", null);
    }

    @Override  // com.google.android.gms.measurement.internal.zzhk
    protected final void f_() {
    }

    final Pair zza(String s) {
    }

    final void zza(boolean z) {
    }

    final boolean zza(long v) {
    }

    final String zzb(String s) {
        this.zzd();
        String s1 = (String)this.zza(s).first;
        MessageDigest messageDigest0 = zzla.zzi();
        return messageDigest0 == null ? null : String.format(Locale.US, "%032X", new BigInteger(1, messageDigest0.digest(s1.getBytes())));
    }

    final void zzb(boolean z) {
    }

    final void zzc(String s) {
    }

    final void zzc(boolean z) {
    }

    final void zzd(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhk
    protected final boolean zze() {
    }

    protected final SharedPreferences zzg() {
    }

    final String zzh() {
    }

    final String zzi() {
        this.zzd();
        return this.zzg().getString("admob_app_id", null);
    }

    final Boolean zzj() {
    }

    final void zzk() {
        this.zzd();
        Boolean boolean0 = this.zzv();
        SharedPreferences.Editor sharedPreferences$Editor0 = this.zzg().edit();
        sharedPreferences$Editor0.clear();
        sharedPreferences$Editor0.apply();
        if(boolean0 != null) {
            this.zzb(boolean0.booleanValue());
        }
    }

    final Boolean zzv() {
    }

    protected final String zzw() {
    }

    final boolean zzx() {
    }
}

