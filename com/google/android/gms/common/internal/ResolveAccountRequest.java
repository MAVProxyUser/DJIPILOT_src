package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class ResolveAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final int zapa;
    private final GoogleSignInAccount zapb;
    private final Account zax;

    static {
    }

    ResolveAccountRequest(int v, Account account0, int v1, GoogleSignInAccount googleSignInAccount0) {
    }

    public ResolveAccountRequest(Account account0, int v, GoogleSignInAccount googleSignInAccount0) {
    }

    public Account getAccount() {
    }

    public int getSessionId() {
    }

    public GoogleSignInAccount getSignInAccountHint() {
        return this.zapb;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

