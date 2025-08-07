package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Map;

public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    final String className;
    private final int versionCode;
    final ArrayList zaqy;

    static {
        zal.CREATOR = new zao();
    }

    zal(int v, String s, ArrayList arrayList0) {
    }

    zal(String s, Map map0) {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

