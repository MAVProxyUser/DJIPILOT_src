package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int versionCode;
    final String zaqz;
    final Field zara;

    static {
        zam.CREATOR = new zaj();
    }

    zam(int v, String s, Field fastJsonResponse$Field0) {
    }

    zam(String s, Field fastJsonResponse$Field0) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

