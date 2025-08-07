package com.dji.mapkit.core.providers;

import android.content.Context;
import com.dji.mapkit.core.MapkitOptions;
import com.dji.mapkit.core.maps.DJIMapViewInternal;
import com.dji.mapkit.core.places.IInternalPlacesClient;

public abstract class MapProvider {
    protected static final String TAG;
    protected MapProvider nextProvider;
    protected int providerType;

    static {
    }

    public IInternalPlacesClient dispatchGeocodingClientRequest(Context context0, MapkitOptions mapkitOptions0) {
        IInternalPlacesClient iInternalPlacesClient0 = this.requestGeocodingClient(context0, mapkitOptions0);
        if(iInternalPlacesClient0 != null) {
            return iInternalPlacesClient0;
        }
        return this.nextProvider == null ? null : this.nextProvider.dispatchGeocodingClientRequest(context0, mapkitOptions0);
    }

    public DJIMapViewInternal dispatchMapViewRequest(Context context0, MapkitOptions mapkitOptions0) {
        DJIMapViewInternal dJIMapViewInternal0 = this.requestMapView(context0, mapkitOptions0);
        if(dJIMapViewInternal0 != null) {
            return dJIMapViewInternal0;
        }
        return this.nextProvider == null ? null : this.nextProvider.dispatchMapViewRequest(context0, mapkitOptions0);
    }

    public MapProvider getNextProvider() {
        return this.nextProvider;
    }

    public int getProviderType() {
    }

    public MapProvider next(MapProvider mapProvider0) {
    }

    protected abstract IInternalPlacesClient requestGeocodingClient(Context arg1, MapkitOptions arg2);

    protected abstract DJIMapViewInternal requestMapView(Context arg1, MapkitOptions arg2);
}

