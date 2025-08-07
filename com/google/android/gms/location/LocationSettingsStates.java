package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean zzbn;
    private final boolean zzbo;
    private final boolean zzbp;
    private final boolean zzbq;
    private final boolean zzbr;
    private final boolean zzbs;

    static {
    }

    public LocationSettingsStates(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.zzbn = z;
        this.zzbo = z1;
        this.zzbp = z2;
        this.zzbq = z3;
        this.zzbr = z4;
        this.zzbs = z5;
    }

    public static LocationSettingsStates fromIntent(Intent intent0) {
        return (LocationSettingsStates)SafeParcelableSerializer.deserializeFromIntentExtra(intent0, "com.google.android.gms.location.LOCATION_SETTINGS_STATES", LocationSettingsStates.CREATOR);
    }

    public final boolean isBlePresent() {
    }

    public final boolean isBleUsable() {
    }

    public final boolean isGpsPresent() {
    }

    public final boolean isGpsUsable() {
    }

    public final boolean isLocationPresent() {
    }

    public final boolean isLocationUsable() {
    }

    public final boolean isNetworkLocationPresent() {
    }

    public final boolean isNetworkLocationUsable() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

