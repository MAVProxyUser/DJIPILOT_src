package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.List;

public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final String zza;
    public final String zzb;
    public final String zzc;
    public final String zzd;
    public final long zze;
    public final long zzf;
    public final String zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final long zzj;
    public final String zzk;
    public final long zzl;
    public final long zzm;
    public final int zzn;
    public final boolean zzo;
    public final boolean zzp;
    public final boolean zzq;
    public final String zzr;
    public final Boolean zzs;
    public final long zzt;
    public final List zzu;
    public final String zzv;

    static {
    }

    zzm(String s, String s1, String s2, long v, String s3, long v1, long v2, String s4, boolean z, boolean z1, String s5, long v3, long v4, int v5, boolean z2, boolean z3, boolean z4, String s6, Boolean boolean0, long v6, List list0, String s7) {
    }

    zzm(String s, String s1, String s2, String s3, long v, long v1, String s4, boolean z, boolean z1, long v2, String s5, long v3, long v4, int v5, boolean z2, boolean z3, boolean z4, String s6, Boolean boolean0, long v6, List list0, String s7) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeString(parcel0, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel0, 3, this.zzb, false);
        SafeParcelWriter.writeString(parcel0, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel0, 5, this.zzd, false);
        SafeParcelWriter.writeLong(parcel0, 6, this.zze);
        SafeParcelWriter.writeLong(parcel0, 7, this.zzf);
        SafeParcelWriter.writeString(parcel0, 8, this.zzg, false);
        SafeParcelWriter.writeBoolean(parcel0, 9, this.zzh);
        SafeParcelWriter.writeBoolean(parcel0, 10, this.zzi);
        SafeParcelWriter.writeLong(parcel0, 11, this.zzj);
        SafeParcelWriter.writeString(parcel0, 12, this.zzk, false);
        SafeParcelWriter.writeLong(parcel0, 13, this.zzl);
        SafeParcelWriter.writeLong(parcel0, 14, this.zzm);
        SafeParcelWriter.writeInt(parcel0, 15, this.zzn);
        SafeParcelWriter.writeBoolean(parcel0, 16, this.zzo);
        SafeParcelWriter.writeBoolean(parcel0, 17, this.zzp);
        SafeParcelWriter.writeBoolean(parcel0, 18, this.zzq);
        SafeParcelWriter.writeString(parcel0, 19, this.zzr, false);
        SafeParcelWriter.writeBooleanObject(parcel0, 21, this.zzs, false);
        SafeParcelWriter.writeLong(parcel0, 22, this.zzt);
        SafeParcelWriter.writeStringList(parcel0, 23, this.zzu, false);
        SafeParcelWriter.writeString(parcel0, 24, this.zzv, false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }
}

