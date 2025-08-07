package com.dji.mapkit.map.mapbox.plugin;

import com.mapbox.mapboxsdk.maps.Style.OnStyleLoaded;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.sources.GeoJsonOptions;

public final class -..Lambda.AnnotationManager.oRpIOpG6LcNWe_n-hFwEaQzvmCI implements OnStyleLoaded {
    private final AnnotationManager f$0;
    private final GeoJsonOptions f$1;

    public -..Lambda.AnnotationManager.oRpIOpG6LcNWe_n-hFwEaQzvmCI(AnnotationManager annotationManager0, GeoJsonOptions geoJsonOptions0) {
        this.f$0 = annotationManager0;
        this.f$1 = geoJsonOptions0;
    }

    @Override  // com.mapbox.mapboxsdk.maps.Style$OnStyleLoaded
    public final void onStyleLoaded(Style style0) {
        AnnotationManager.lambda$oRpIOpG6LcNWe_n-hFwEaQzvmCI(this.f$0, this.f$1, style0);
    }
}

