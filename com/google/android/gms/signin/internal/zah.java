package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class zah extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final ResolveAccountRequest zasd;

    static {
        zah.CREATOR = new zai();
    }

    zah(int v, ResolveAccountRequest resolveAccountRequest0) {
        this.zalf = v;
        this.zasd = resolveAccountRequest0;
    }

    public zah(ResolveAccountRequest resolveAccountRequest0) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

