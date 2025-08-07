package com.mapbox.mapboxsdk.utils;

import android.content.Context;
import android.os.Bundle;
import com.mapbox.mapboxsdk.maps.MapboxMapOptions;

public class MapFragmentUtils {
    public static Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0) {
    }

    public static MapboxMapOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Bundle bundle0) {
        return bundle0 == null || !bundle0.containsKey("MapboxMapOptions") ? MapboxMapOptions.bN(context0) : ((MapboxMapOptions)bundle0.getParcelable("MapboxMapOptions"));
    }
}

