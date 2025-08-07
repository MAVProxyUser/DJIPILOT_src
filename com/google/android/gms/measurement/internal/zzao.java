package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zzao implements Parcelable.Creator {
    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = SafeParcelReader.validateObjectHeader(parcel0);
        Bundle bundle0 = null;
        while(parcel0.dataPosition() < v) {
            int v1 = SafeParcelReader.readHeader(parcel0);
            if((v1 & 0xFFFF) != 2) {
                SafeParcelReader.skipUnknownField(parcel0, v1);
                continue;
            }
            bundle0 = SafeParcelReader.createBundle(parcel0, v1);
        }
        SafeParcelReader.ensureAtEnd(parcel0, v);
        return new zzam(bundle0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
    }
}

