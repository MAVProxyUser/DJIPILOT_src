package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.SystemClock;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    public static final int PRIORITY_BALANCED_POWER_ACCURACY;
    public static final int PRIORITY_HIGH_ACCURACY;
    public static final int PRIORITY_LOW_POWER;
    public static final int PRIORITY_NO_POWER;
    private int priority;
    private long zzaf;
    private long zzaw;
    private long zzax;
    private boolean zzay;
    private float zzaz;
    private long zzba;
    private int zzx;

    static {
    }

    public LocationRequest() {
    }

    LocationRequest(int v, long v1, long v2, boolean z, long v3, int v4, float f, long v5) {
    }

    public static LocationRequest create() {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public final long getExpirationTime() {
    }

    public final long getFastestInterval() {
        return this.zzax;
    }

    public final long getInterval() {
    }

    public final long getMaxWaitTime() {
        return this.zzba >= this.zzaw ? this.zzba : this.zzaw;
    }

    public final int getNumUpdates() {
    }

    public final int getPriority() {
        return this.priority;
    }

    public final float getSmallestDisplacement() {
    }

    @Override
    public final int hashCode() {
    }

    public final boolean isFastestIntervalExplicitlySet() {
        return this.zzay;
    }

    public final LocationRequest setExpirationDuration(long v) {
        long v1 = SystemClock.elapsedRealtime();
        this.zzaf = v > 0x7FFFFFFFFFFFFFFFL - v1 ? 0x7FFFFFFFFFFFFFFFL : v + v1;
        if(this.zzaf < 0L) {
            this.zzaf = 0L;
        }
        return this;
    }

    public final LocationRequest setExpirationTime(long v) {
    }

    public final LocationRequest setFastestInterval(long v) {
        LocationRequest.zza(v);
        this.zzay = true;
        this.zzax = v;
        return this;
    }

    public final LocationRequest setInterval(long v) {
        LocationRequest.zza(v);
        this.zzaw = v;
        if(!this.zzay) {
            this.zzax = (long)(((double)this.zzaw) / 6.0);
        }
        return this;
    }

    public final LocationRequest setMaxWaitTime(long v) {
    }

    public final LocationRequest setNumUpdates(int v) {
    }

    public final LocationRequest setPriority(int v) {
        switch(v) {
            case 100: 
            case 102: 
            case 104: 
            case 105: {
                this.priority = v;
                return this;
            }
            default: {
                throw new IllegalArgumentException("invalid quality: " + v);
            }
        }
    }

    public final LocationRequest setSmallestDisplacement(float f) {
    }

    @Override
    public final String toString() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    private static void zza(long v) {
    }
}

