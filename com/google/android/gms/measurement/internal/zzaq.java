package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zzaq implements Parcelable.Creator {
    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = SafeParcelReader.validateObjectHeader(parcel0);
        String s = null;
        zzam zzam0 = null;
        String s1 = null;
        long v1 = 0L;
        while(parcel0.dataPosition() < v) {
            int v2 = SafeParcelReader.readHeader(parcel0);
            switch(v2 & 0xFFFF) {
                case 2: {
                    s = SafeParcelReader.createString(parcel0, v2);
                    continue;
                }
                case 3: {
                    zzam0 = (zzam)SafeParcelReader.createParcelable(parcel0, v2, zzam.CREATOR);
                    continue;
                }
                case 4: {
                    s1 = SafeParcelReader.createString(parcel0, v2);
                    continue;
                }
                case 5: {
                    goto label_16;
                }
            }
            SafeParcelReader.skipUnknownField(parcel0, v2);
            continue;
        label_16:
            v1 = SafeParcelReader.readLong(parcel0, v2);
        }
        SafeParcelReader.ensureAtEnd(parcel0, v);
        return new zzan(s, zzam0, s1, v1);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
    }
}

