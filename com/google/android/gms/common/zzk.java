package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import javax.annotation.Nullable;

public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean zzaa;
    private final boolean zzab;
    private final String zzy;
    private final zze zzz;

    static {
    }

    zzk(String s, @Nullable IBinder iBinder0, boolean z, boolean z1) {
        this.zzy = s;
        this.zzz = zzk.zza(iBinder0);
        this.zzaa = z;
        this.zzab = z1;
    }

    zzk(String s, zze zze0, boolean z, boolean z1) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    private static zze zza(IBinder iBinder0) {
    }
}

