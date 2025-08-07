package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final String zzbd;
    private final String zzbe;
    private final String zzbf;

    static {
    }

    zzae(String s, String s1, String s2) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeString(parcel0, 1, this.zzbd, false);
        SafeParcelWriter.writeString(parcel0, 2, this.zzbe, false);
        SafeParcelWriter.writeString(parcel0, 5, this.zzbf, false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }
}

