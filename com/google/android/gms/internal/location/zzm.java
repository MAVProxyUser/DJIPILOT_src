package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.location.zzj;
import java.util.List;

public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private String tag;
    static final List zzcd;
    static final zzj zzce;
    private zzj zzcf;
    private List zzm;

    static {
    }

    zzm(zzj zzj0, List list0, String s) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    @Override
    public final int hashCode() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeParcelable(parcel0, 1, this.zzcf, v, false);
        SafeParcelWriter.writeTypedList(parcel0, 2, this.zzm, false);
        SafeParcelWriter.writeString(parcel0, 3, this.tag, false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }
}

