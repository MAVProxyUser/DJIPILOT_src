package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

public final class zzbd extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private String moduleId;
    private String tag;
    static final List zzcd;
    private LocationRequest zzdg;
    private boolean zzdh;
    private boolean zzdi;
    private boolean zzdj;
    private boolean zzdk;
    private List zzm;

    static {
    }

    zzbd(LocationRequest locationRequest0, List list0, String s, boolean z, boolean z1, boolean z2, String s1) {
    }

    @Override
    public final boolean equals(Object object0) {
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
        SafeParcelWriter.writeParcelable(parcel0, 1, this.zzdg, v, false);
        SafeParcelWriter.writeTypedList(parcel0, 5, this.zzm, false);
        SafeParcelWriter.writeString(parcel0, 6, this.tag, false);
        SafeParcelWriter.writeBoolean(parcel0, 7, this.zzdh);
        SafeParcelWriter.writeBoolean(parcel0, 8, this.zzdi);
        SafeParcelWriter.writeBoolean(parcel0, 9, this.zzdj);
        SafeParcelWriter.writeString(parcel0, 10, this.moduleId, false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }

    public static zzbd zza(LocationRequest locationRequest0) {
    }
}

