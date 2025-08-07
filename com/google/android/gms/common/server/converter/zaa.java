package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter;

public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final StringToIntConverter zapl;

    static {
        zaa.CREATOR = new zab();
    }

    zaa(int v, StringToIntConverter stringToIntConverter0) {
    }

    private zaa(StringToIntConverter stringToIntConverter0) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    public static zaa zaa(FieldConverter fastJsonResponse$FieldConverter0) {
    }

    public final FieldConverter zaci() {
    }
}

