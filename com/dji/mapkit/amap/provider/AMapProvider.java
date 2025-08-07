package com.dji.mapkit.amap.provider;

import android.content.Context;
import com.dji.mapkit.core.MapkitOptions;
import com.dji.mapkit.core.maps.DJIMapViewInternal;
import com.dji.mapkit.core.places.IInternalPlacesClient;
import com.dji.mapkit.core.providers.MapProvider;

public class AMapProvider extends MapProvider {
    @Override  // com.dji.mapkit.core.providers.MapProvider
    public IInternalPlacesClient requestGeocodingClient(Context context0, MapkitOptions mapkitOptions0) {
    }

    @Override  // com.dji.mapkit.core.providers.MapProvider
    public DJIMapViewInternal requestMapView(Context context0, MapkitOptions mapkitOptions0) {
    }
}

