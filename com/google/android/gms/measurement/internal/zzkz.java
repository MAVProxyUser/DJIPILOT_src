package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zzkz extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final String zza;
    public final long zzb;
    public final Long zzc;
    public final String zzd;
    public final String zze;
    public final Double zzf;
    private final int zzg;
    private final Float zzh;

    static {
    }

    zzkz(int v, String s, long v1, Long long0, Float float0, String s1, String s2, Double double0) {
    }

    zzkz(zzlb zzlb0) {
    }

    zzkz(String s, long v, Object object0, String s1) {
    }

    zzkz(String s, long v, String s1) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeInt(parcel0, 1, this.zzg);
        SafeParcelWriter.writeString(parcel0, 2, this.zza, false);
        SafeParcelWriter.writeLong(parcel0, 3, this.zzb);
        SafeParcelWriter.writeLongObject(parcel0, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel0, 6, this.zzd, false);
        SafeParcelWriter.writeString(parcel0, 7, this.zze, false);
        SafeParcelWriter.writeDoubleObject(parcel0, 8, this.zzf, false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }

    public final Object zza() {
        Object object0 = this.zzc;
        if(object0 != null) {
            return object0;
        }
        Object object1 = this.zzf;
        if(object1 != null) {
            return object1;
        }
        return this.zzd == null ? null : this.zzd;
    }
}

