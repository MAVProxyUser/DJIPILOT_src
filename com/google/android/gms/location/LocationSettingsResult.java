package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class LocationSettingsResult extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator CREATOR;
    private final Status zzbl;
    private final LocationSettingsStates zzbm;

    static {
    }

    public LocationSettingsResult(Status status0) {
    }

    public LocationSettingsResult(Status status0, LocationSettingsStates locationSettingsStates0) {
    }

    public final LocationSettingsStates getLocationSettingsStates() {
    }

    @Override  // com.google.android.gms.common.api.Result
    public final Status getStatus() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

