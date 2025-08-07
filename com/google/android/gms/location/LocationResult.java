package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Iterator;
import java.util.List;

public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    static final List zzbb;
    private final List zzbc;

    static {
    }

    LocationResult(List list0) {
    }

    public static LocationResult create(List list0) {
        if(list0 == null) {
            list0 = LocationResult.zzbb;
        }
        return new LocationResult(list0);
    }

    @Override
    public final boolean equals(Object object0) {
        if(!(object0 instanceof LocationResult)) {
            return false;
        }
        if(((LocationResult)object0).zzbc.size() != this.zzbc.size()) {
            return false;
        }
        Iterator iterator0 = ((LocationResult)object0).zzbc.iterator();
        Iterator iterator1 = this.zzbc.iterator();
        while(iterator0.hasNext()) {
            Object object1 = iterator1.next();
            Object object2 = iterator0.next();
            if(((Location)object1).getTime() == ((Location)object2).getTime()) {
                continue;
            }
            return false;
        }
        return true;
    }

    public static LocationResult extractResult(Intent intent0) {
    }

    public final Location getLastLocation() {
        int v = this.zzbc.size();
        return v == 0 ? null : ((Location)this.zzbc.get(v - 1));
    }

    public final List getLocations() {
    }

    public static boolean hasResult(Intent intent0) {
    }

    @Override
    public final int hashCode() {
    }

    @Override
    public final String toString() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeTypedList(parcel0, 1, this.getLocations(), false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }
}

