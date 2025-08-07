package com.google.android.gms.internal.measurement;

import java.io.IOException;

public class zzfo extends IOException {
    private zzgo zza;

    public zzfo(String s) {
        super(s);
        this.zza = null;
    }

    static zzfo zza() {
        return new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static zzfo zzb() {
    }

    static zzfo zzc() {
    }

    static zzfo zzd() {
    }

    static zzfo zze() {
    }

    static zzfn zzf() {
    }

    static zzfo zzg() {
        return new zzfo("Failed to parse the message.");
    }

    static zzfo zzh() {
    }
}

