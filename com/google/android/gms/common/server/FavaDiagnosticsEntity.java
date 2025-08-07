package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final String zapj;
    private final int zapk;

    static {
    }

    public FavaDiagnosticsEntity(int v, String s, int v1) {
        this.zalf = v;
        this.zapj = s;
        this.zapk = v1;
    }

    public FavaDiagnosticsEntity(String s, int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

