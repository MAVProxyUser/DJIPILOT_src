package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.location.Geofence;

public final class zzbh extends AbstractSafeParcelable implements Geofence {
    public static final Parcelable.Creator CREATOR;
    private final String zzad;
    private final int zzae;
    private final short zzag;
    private final double zzah;
    private final double zzai;
    private final float zzaj;
    private final int zzak;
    private final int zzal;
    private final long zzdo;

    static {
        zzbh.CREATOR = new zzbi();
    }

    public zzbh(String s, int v, short v1, double f, double f1, float f2, long v2, int v3, int v4) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    @Override  // com.google.android.gms.location.Geofence
    public final String getRequestId() {
    }

    @Override
    public final int hashCode() {
    }

    @Override
    public final String toString() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeString(parcel0, 1, this.getRequestId(), false);
        SafeParcelWriter.writeLong(parcel0, 2, this.zzdo);
        SafeParcelWriter.writeShort(parcel0, 3, this.zzag);
        SafeParcelWriter.writeDouble(parcel0, 4, this.zzah);
        SafeParcelWriter.writeDouble(parcel0, 5, this.zzai);
        SafeParcelWriter.writeFloat(parcel0, 6, this.zzaj);
        SafeParcelWriter.writeInt(parcel0, 7, this.zzae);
        SafeParcelWriter.writeInt(parcel0, 8, this.zzak);
        SafeParcelWriter.writeInt(parcel0, 9, this.zzal);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }

    public static zzbh zza(byte[] arr_b) {
    }
}

