package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class zac implements Parcelable.Creator {
    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new DataHolder[v];
    }
}

