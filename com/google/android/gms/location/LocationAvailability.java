package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    private int zzar;
    private int zzas;
    private long zzat;
    private int zzau;
    private zzaj[] zzav;

    static {
    }

    LocationAvailability(int v, int v1, int v2, long v3, zzaj[] arr_zzaj) {
    }

    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && this.zzar == ((LocationAvailability)object0).zzar && this.zzas == ((LocationAvailability)object0).zzas && this.zzat == ((LocationAvailability)object0).zzat && this.zzau == ((LocationAvailability)object0).zzau && (Arrays.equals(this.zzav, ((LocationAvailability)object0).zzav));
    }

    public static LocationAvailability extractLocationAvailability(Intent intent0) {
    }

    public static boolean hasLocationAvailability(Intent intent0) {
    }

    @Override
    public final int hashCode() {
    }

    public final boolean isLocationAvailable() {
        return this.zzau < 1000;
    }

    @Override
    public final String toString() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

