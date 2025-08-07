package com.dji.mapkit.map.mapbox.plugin;

import com.mapbox.mapboxsdk.style.layers.CircleLayer;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.sources.GeoJsonOptions;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.concurrent.atomic.AtomicLong;

class CircleElementProvider implements CoreElementProvider {
    private static final AtomicLong had;
    private static final String hae;
    private static final String haf;
    private final String hag;
    private final String layerId;

    static {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.CoreElementProvider
    public GeoJsonSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJsonOptions geoJsonOptions0) {
        return new GeoJsonSource(this.hag, geoJsonOptions0);
    }

    public CircleLayer bVU() {
        return new CircleLayer(this.layerId, this.hag);
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.CoreElementProvider
    public Layer bVV() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.CoreElementProvider
    public String getLayerId() {
    }
}

