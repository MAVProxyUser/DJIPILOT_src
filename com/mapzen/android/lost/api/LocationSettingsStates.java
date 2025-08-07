package com.mapzen.android.lost.api;

public class LocationSettingsStates {
    private final boolean iqW;
    private final boolean iqX;
    private final boolean iqY;
    private final boolean iqZ;
    private final boolean ira;
    private final boolean irb;

    public LocationSettingsStates(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5) {
    }

    public boolean isBlePresent() {
    }

    public boolean isBleUsable() {
    }

    public boolean isGpsPresent() {
    }

    public boolean isGpsUsable() {
        return this.iqW;
    }

    public boolean isLocationPresent() {
    }

    public boolean isLocationUsable() {
    }

    public boolean isNetworkLocationPresent() {
        return this.ira;
    }

    public boolean isNetworkLocationUsable() {
        return this.iqX;
    }
}

