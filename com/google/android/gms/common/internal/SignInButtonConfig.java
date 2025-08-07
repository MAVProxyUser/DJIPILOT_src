package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class SignInButtonConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final Scope[] zany;
    private final int zapd;
    private final int zape;

    static {
        SignInButtonConfig.CREATOR = new zao();
    }

    SignInButtonConfig(int v, int v1, int v2, Scope[] arr_scope) {
        this.zalf = v;
        this.zapd = v1;
        this.zape = v2;
        this.zany = arr_scope;
    }

    public SignInButtonConfig(int v, int v1, Scope[] arr_scope) {
    }

    public int getButtonSize() {
        return this.zapd;
    }

    public int getColorScheme() {
    }

    public Scope[] getScopes() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

