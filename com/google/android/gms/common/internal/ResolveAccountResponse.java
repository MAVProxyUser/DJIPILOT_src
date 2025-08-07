package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private ConnectionResult zadi;
    private boolean zagg;
    private final int zalf;
    private IBinder zanx;
    private boolean zapc;

    static {
        ResolveAccountResponse.CREATOR = new zan();
    }

    public ResolveAccountResponse(int v) {
    }

    ResolveAccountResponse(int v, IBinder iBinder0, ConnectionResult connectionResult0, boolean z, boolean z1) {
    }

    public ResolveAccountResponse(ConnectionResult connectionResult0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public IAccountAccessor getAccountAccessor() {
    }

    public ConnectionResult getConnectionResult() {
    }

    public boolean getSaveDefaultAccount() {
    }

    public boolean isFromCrossClientAuth() {
    }

    public ResolveAccountResponse setAccountAccessor(IAccountAccessor iAccountAccessor0) {
    }

    public ResolveAccountResponse setIsFromCrossClientAuth(boolean z) {
    }

    public ResolveAccountResponse setSaveDefaultAccount(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeInt(parcel0, 1, this.zalf);
        SafeParcelWriter.writeIBinder(parcel0, 2, this.zanx, false);
        SafeParcelWriter.writeParcelable(parcel0, 3, this.getConnectionResult(), v, false);
        SafeParcelWriter.writeBoolean(parcel0, 4, this.getSaveDefaultAccount());
        SafeParcelWriter.writeBoolean(parcel0, 5, this.isFromCrossClientAuth());
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }
}

