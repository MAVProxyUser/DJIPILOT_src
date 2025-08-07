package com.google.android.gms.location;

import com.google.android.gms.common.api.CommonStatusCodes;

public final class GeofenceStatusCodes extends CommonStatusCodes {
    public static final int GEOFENCE_NOT_AVAILABLE;
    public static final int GEOFENCE_TOO_MANY_GEOFENCES;
    public static final int GEOFENCE_TOO_MANY_PENDING_INTENTS;

    @Override  // com.google.android.gms.common.api.CommonStatusCodes
    public static String getStatusCodeString(int v) {
    }
}

