package com.mapbox.mapboxsdk.location.engine;

import android.content.Intent;
import android.location.Location;
import com.google.android.gms.location.LocationResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LocationEngineResult {
    private static final String ifS;
    private final List ifT;

    private LocationEngineResult(List list0) {
    }

    private static LocationEngineResult Wwwwwwwwwww(Intent intent0) {
    }

    private static LocationEngineResult Wwwwwwwwwwww(Intent intent0) {
        LocationResult locationResult0 = LocationResult.extractResult(intent0);
        return locationResult0 == null ? null : LocationEngineResult.dL(locationResult0.getLocations());
    }

    public static LocationEngineResult Wwwwwwwwwwwww(Intent intent0) {
    }

    public static LocationEngineResult Wwwwwwwwwwwwwwwwww(Location location0) {
    }

    public static LocationEngineResult dL(List list0) {
        if(list0 != null) {
            ArrayList arrayList0 = new ArrayList(list0);
            arrayList0.removeAll(Collections.singleton(null));
            return new LocationEngineResult(arrayList0);
        }
        return new LocationEngineResult(Collections.emptyList());
    }

    public Location getLastLocation() {
    }

    public List getLocations() {
    }

    private static boolean hasResult(Intent intent0) {
        return intent0 != null && (intent0.hasExtra("location"));
    }
}

