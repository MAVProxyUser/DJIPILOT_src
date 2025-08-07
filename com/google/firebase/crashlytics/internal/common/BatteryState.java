package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;

class BatteryState {
    static final int VELOCITY_CHARGING;
    static final int VELOCITY_FULL;
    static final int VELOCITY_UNPLUGGED;
    private final Float level;
    private final boolean powerConnected;

    private BatteryState(Float float0, boolean z) {
    }

    public static BatteryState get(Context context0) {
    }

    public Float getBatteryLevel() {
    }

    public int getBatteryVelocity() {
        if(this.powerConnected) {
            Float float0 = this.level;
            if(float0 != null) {
                return ((double)(((float)float0))) < 0.99 ? 2 : 3;
            }
        }
        return 1;
    }

    private static Float getLevel(Intent intent0) {
    }

    private static boolean isPowerConnected(Intent intent0) {
    }

    boolean isPowerConnected() {
    }
}

