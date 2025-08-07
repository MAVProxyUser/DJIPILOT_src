package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzd;

public final class zzgb {
    final zzgq zza;

    zzgb(zzgq zzgq0) {
        this.zza = zzgq0;
    }

    final Bundle zza(String s, zzd zzd0) {
    }

    protected final void zza() {
    }

    protected final void zza(String s) {
    }

    private final boolean zzb() {
        try {
            PackageManagerWrapper packageManagerWrapper0 = Wrappers.packageManager(this.zza.zzn());
            if(packageManagerWrapper0 == null) {
                this.zza.zzr().zzx().zza("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                return false;
            }
            return packageManagerWrapper0.getPackageInfo("com.android.vending", 0x80).versionCode >= 80837300;
        }
        catch(Exception exception0) {
            this.zza.zzr().zzx().zza("Failed to retrieve Play Store version for Install Referrer", exception0);
            return false;
        }
    }
}

