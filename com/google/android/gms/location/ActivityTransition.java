package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class ActivityTransition extends AbstractSafeParcelable {
    public static class Builder {
        private int zzi;
        private int zzj;

        public ActivityTransition build() {
        }

        public Builder setActivityTransition(int v) {
            ActivityTransition.zza(v);
            this.zzj = v;
            return this;
        }

        public Builder setActivityType(int v) {
        }
    }

    public @interface SupportedActivityTransition {
    }

    public static final int ACTIVITY_TRANSITION_ENTER;
    public static final int ACTIVITY_TRANSITION_EXIT;
    public static final Parcelable.Creator CREATOR;
    private final int zzi;
    private final int zzj;

    static {
    }

    ActivityTransition(int v, int v1) {
        this.zzi = v;
        this.zzj = v1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof ActivityTransition) ? false : this.zzi == ((ActivityTransition)object0).zzi && this.zzj == ((ActivityTransition)object0).zzj;
    }

    public int getActivityType() {
    }

    public int getTransitionType() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeInt(parcel0, 1, this.getActivityType());
        SafeParcelWriter.writeInt(parcel0, 2, this.getTransitionType());
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }

    public static void zza(int v) {
    }
}

