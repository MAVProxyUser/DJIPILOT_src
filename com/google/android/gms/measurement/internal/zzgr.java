package com.google.android.gms.measurement.internal;

import android.os.Binder;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.internal.measurement.zzkz;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public final class zzgr extends zzfe {
    private final zzks zza;
    private Boolean zzb;
    private String zzc;

    public zzgr(zzks zzks0) {
    }

    private zzgr(zzks zzks0, String s) {
    }

    private final void zza(Runnable runnable0) {
    }

    private final void zza(String s, boolean z) {
        if(!TextUtils.isEmpty(s)) {
            if(!z) {
                goto label_5;
            }
            try {
                if(this.zzb == null) {
                    this.zzb = Boolean.valueOf(("com.google.android.gms".equals(this.zzc)) || (UidVerifier.isGooglePlayServicesUid(this.zza.zzn(), Binder.getCallingUid())) || (GoogleSignatureVerifier.getInstance(this.zza.zzn()).isUidGoogleSigned(Binder.getCallingUid())));
                }
                if(this.zzb.booleanValue()) {
                    return;
                }
                else {
                label_5:
                    if(this.zzc == null && (GooglePlayServicesUtilLight.uidHasPackageName(this.zza.zzn(), Binder.getCallingUid(), s))) {
                        this.zzc = s;
                    }
                    if(s.equals(this.zzc)) {
                        return;
                    }
                }
                throw new SecurityException(String.format("Unknown calling package name \'%s\'.", s));
            }
            catch(SecurityException securityException0) {
                this.zza.zzr().zzf().zza("Measurement Service called with invalid calling package. appId", zzfj.zza(s));
                throw securityException0;
            }
        }
        this.zza.zzr().zzf().zza("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final List zza(zzm zzm0, boolean z) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final List zza(String s, String s1, zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final List zza(String s, String s1, String s2) {
        this.zza(s, true);
        Future future0 = this.zza.zzq().zza(new zzgx(this, s, s1, s2));
        try {
            return (List)future0.get();
        }
        catch(ExecutionException | InterruptedException interruptedException0) {
            if((zzkz.zzb()) && (this.zza.zzb().zze(s, zzap.zzcy))) {
                this.zza.zzr().zzf().zza("Failed to get conditional user properties as", interruptedException0);
                return Collections.emptyList();
            }
            this.zza.zzr().zzf().zza("Failed to get conditional user properties", interruptedException0);
            return Collections.emptyList();
        }
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final List zza(String s, String s1, String s2, boolean z) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final List zza(String s, String s1, boolean z, zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zza(long v, String s, String s1, String s2) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zza(zzan zzan0, zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zza(zzan zzan0, String s, String s1) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zza(com.google.android.gms.measurement.internal.zzkz zzkz0, zzm zzm0) {
        Preconditions.checkNotNull(zzkz0);
        this.zzb(zzm0, false);
        this.zza(new zzhe(this, zzkz0, zzm0));
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zza(zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zza(zzv zzv0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zza(zzv zzv0, zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final byte[] zza(zzan zzan0, String s) {
    }

    private final void zzb(zzm zzm0, boolean z) {
    }

    final zzan zzb(zzan zzan0, zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zzb(zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final String zzc(zzm zzm0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzfb
    public final void zzd(zzm zzm0) {
        this.zza(zzm0.zza, false);
        this.zza(new zzha(this, zzm0));
    }
}

