package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

public final class zac implements Parcelable.Creator {
    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = SafeParcelReader.validateObjectHeader(parcel0);
        int v1 = 0;
        ArrayList arrayList0 = null;
        while(parcel0.dataPosition() < v) {
            int v2 = SafeParcelReader.readHeader(parcel0);
            switch(v2 & 0xFFFF) {
                case 1: {
                    v1 = SafeParcelReader.readInt(parcel0, v2);
                    continue;
                }
                case 2: {
                    goto label_10;
                }
            }
            SafeParcelReader.skipUnknownField(parcel0, v2);
            continue;
        label_10:
            arrayList0 = SafeParcelReader.createTypedList(parcel0, v2, zaa.CREATOR);
        }
        SafeParcelReader.ensureAtEnd(parcel0, v);
        return new StringToIntConverter(v1, arrayList0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
    }
}

