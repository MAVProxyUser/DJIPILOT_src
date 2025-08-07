package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final String name;
    private final int zzk;
    private final long zzl;

    static {
    }

    public Feature(String s, int v, long v1) {
    }

    public Feature(String s, long v) {
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof Feature)) && (this.getName() != null && (this.getName().equals(((Feature)object0).getName())) || this.getName() == null && ((Feature)object0).getName() == null) && this.getVersion() == ((Feature)object0).getVersion();
    }

    public String getName() {
    }

    public long getVersion() {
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

