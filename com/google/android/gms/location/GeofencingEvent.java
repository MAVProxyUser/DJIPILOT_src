package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import java.util.List;

public class GeofencingEvent {
    private final int errorCode;
    private final int zzam;
    private final List zzan;
    private final Location zzao;

    private GeofencingEvent(int v, int v1, List list0, Location location0) {
    }

    public static GeofencingEvent fromIntent(Intent intent0) {
    }

    public int getErrorCode() {
    }

    public int getGeofenceTransition() {
    }

    public List getTriggeringGeofences() {
    }

    public Location getTriggeringLocation() {
        return this.zzao;
    }

    public boolean hasError() {
    }
}

