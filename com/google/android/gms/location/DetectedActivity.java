package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Comparator;

public class DetectedActivity extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public static final int IN_VEHICLE;
    public static final int ON_BICYCLE;
    public static final int ON_FOOT;
    public static final int RUNNING;
    public static final int STILL;
    public static final int TILTING;
    public static final int UNKNOWN;
    public static final int WALKING;
    private int zzi;
    private static final Comparator zzo;
    private static final int[] zzp;
    private static final int[] zzq;
    private static final int[] zzr;
    private int zzs;

    static {
    }

    public DetectedActivity(int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && this.zzi == ((DetectedActivity)object0).zzi && this.zzs == ((DetectedActivity)object0).zzs;
    }

    public int getConfidence() {
    }

    public int getType() {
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

    public static void zzb(int v) {
    }
}

