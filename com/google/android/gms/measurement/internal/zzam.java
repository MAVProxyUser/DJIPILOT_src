package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Iterator;

public final class zzam extends AbstractSafeParcelable implements Iterable {
    public static final Parcelable.Creator CREATOR;
    private final Bundle zza;

    static {
    }

    zzam(Bundle bundle0) {
        this.zza = bundle0;
    }

    @Override
    public final Iterator iterator() {
        return new zzal(this);
    }

    @Override
    public final String toString() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    static Bundle zza(zzam zzam0) {
    }

    public final int zza() {
    }

    final Object zza(String s) {
    }

    public final Bundle zzb() {
    }

    final Long zzb(String s) {
    }

    final Double zzc(String s) {
        return this.zza.getDouble(s);
    }

    final String zzd(String s) {
    }
}

