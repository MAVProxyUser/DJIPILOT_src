package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Set;
import javax.annotation.Nullable;

public class AuthAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final IBinder zanx;
    private final Scope[] zany;
    private Integer zanz;
    private Integer zaoa;
    private Account zax;

    static {
        AuthAccountRequest.CREATOR = new zaa();
    }

    AuthAccountRequest(int v, IBinder iBinder0, Scope[] arr_scope, Integer integer0, Integer integer1, Account account0) {
    }

    public AuthAccountRequest(Account account0, Set set0) {
    }

    public AuthAccountRequest(IAccountAccessor iAccountAccessor0, Set set0) {
    }

    public Account getAccount() {
    }

    public Integer getOauthPolicy() {
    }

    @Nullable
    public Integer getPolicyAction() {
        return this.zaoa;
    }

    public Set getScopes() {
    }

    public AuthAccountRequest setOauthPolicy(Integer integer0) {
    }

    public AuthAccountRequest setPolicyAction(Integer integer0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeInt(parcel0, 1, this.zalf);
        SafeParcelWriter.writeIBinder(parcel0, 2, this.zanx, false);
        SafeParcelWriter.writeTypedArray(parcel0, 3, this.zany, v, false);
        SafeParcelWriter.writeIntegerObject(parcel0, 4, this.zanz, false);
        SafeParcelWriter.writeIntegerObject(parcel0, 5, this.zaoa, false);
        SafeParcelWriter.writeParcelable(parcel0, 6, this.zax, v, false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }
}

