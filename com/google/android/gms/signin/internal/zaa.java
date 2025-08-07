package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class zaa extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private int zarz;
    private Intent zasa;

    static {
    }

    public zaa() {
    }

    zaa(int v, int v1, Intent intent0) {
    }

    private zaa(int v, Intent intent0) {
        this(2, 0, null);
    }

    @Override  // com.google.android.gms.common.api.Result
    public final Status getStatus() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

