package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.List;

public class ActivityTransitionResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final List zzn;

    static {
        ActivityTransitionResult.CREATOR = new zzg();
    }

    public ActivityTransitionResult(List list0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static ActivityTransitionResult extractResult(Intent intent0) {
        return ActivityTransitionResult.hasResult(intent0) ? ((ActivityTransitionResult)SafeParcelableSerializer.deserializeFromIntentExtra(intent0, "com.google.android.location.internal.EXTRA_ACTIVITY_TRANSITION_RESULT", ActivityTransitionResult.CREATOR)) : null;
    }

    public List getTransitionEvents() {
    }

    public static boolean hasResult(Intent intent0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

