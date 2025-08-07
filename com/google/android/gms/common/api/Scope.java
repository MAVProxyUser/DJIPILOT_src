package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    private final String zzaq;
    private final int zzg;

    static {
        Scope.CREATOR = new zza();
    }

    Scope(int v, String s) {
        Preconditions.checkNotEmpty(s, "scopeUri must not be null or empty");
        this.zzg = v;
        this.zzaq = s;
    }

    public Scope(String s) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public final String getScopeUri() {
    }

    @Override
    public final int hashCode() {
    }

    @Override
    public final String toString() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

