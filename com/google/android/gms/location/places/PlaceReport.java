package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class PlaceReport extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    private final String tag;
    private final int versionCode;
    private final String zza;
    private final String zzb;

    static {
    }

    PlaceReport(int v, String s, String s1, String s2) {
    }

    public static PlaceReport create(String s, String s1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getPlaceId() {
    }

    public String getTag() {
        return this.tag;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

