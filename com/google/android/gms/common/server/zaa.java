package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class zaa implements Parcelable.Creator {
    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new FavaDiagnosticsEntity[v];
    }
}

