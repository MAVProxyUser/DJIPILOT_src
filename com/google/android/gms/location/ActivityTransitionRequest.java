package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class ActivityTransitionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public static final Comparator IS_SAME_TRANSITION;
    private final String tag;
    private final List zzl;
    private final List zzm;

    static {
    }

    public ActivityTransitionRequest(List list0) {
        this(list0, null, null);
    }

    public ActivityTransitionRequest(List list0, String s, List list1) {
        Preconditions.checkNotNull(list0, "transitions can\'t be null");
        Preconditions.checkArgument(list0.size() > 0, "transitions can\'t be empty.");
        TreeSet treeSet0 = new TreeSet(ActivityTransitionRequest.IS_SAME_TRANSITION);
        for(Object object0: list0) {
            Preconditions.checkArgument(treeSet0.add(((ActivityTransition)object0)), String.format("Found duplicated transition: %s.", ((ActivityTransition)object0)));
        }
        this.zzl = Collections.unmodifiableList(list0);
        this.tag = s;
        this.zzm = list1 == null ? Collections.emptyList() : Collections.unmodifiableList(list1);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public void serializeToIntentExtra(Intent intent0) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeTypedList(parcel0, 1, this.zzl, false);
        SafeParcelWriter.writeString(parcel0, 2, this.tag, false);
        SafeParcelWriter.writeTypedList(parcel0, 3, this.zzm, false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }
}

