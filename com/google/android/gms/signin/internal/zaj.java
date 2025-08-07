package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class zaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final ConnectionResult zadi;
    private final int zalf;
    private final ResolveAccountResponse zase;

    static {
        zaj.CREATOR = new zak();
    }

    public zaj(int v) {
    }

    zaj(int v, ConnectionResult connectionResult0, ResolveAccountResponse resolveAccountResponse0) {
    }

    private zaj(ConnectionResult connectionResult0, ResolveAccountResponse resolveAccountResponse0) {
        this(1, connectionResult0, null);
    }

    public final ConnectionResult getConnectionResult() {
        return this.zadi;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    public final ResolveAccountResponse zacx() {
    }
}

