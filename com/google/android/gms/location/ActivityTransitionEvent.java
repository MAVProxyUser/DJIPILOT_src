package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class ActivityTransitionEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zzi;
    private final int zzj;
    private final long zzk;

    static {
    }

    public ActivityTransitionEvent(int v, int v1, long v2) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof ActivityTransitionEvent) ? false : this.zzi == ((ActivityTransitionEvent)object0).zzi && this.zzj == ((ActivityTransitionEvent)object0).zzj && this.zzk == ((ActivityTransitionEvent)object0).zzk;
    }

    public int getActivityType() {
    }

    public long getElapsedRealTimeNanos() {
    }

    public int getTransitionType() {
        return this.zzj;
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

