package com.mapbox.mapboxsdk.style.sources;

import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.util.HashMap;

public class GeoJsonOptions extends HashMap {
    public GeoJsonOptions withBuffer(int v) {
        this.put("buffer", Integer.valueOf(v));
        return this;
    }

    public GeoJsonOptions withCluster(boolean z) {
    }

    public GeoJsonOptions withClusterMaxZoom(int v) {
    }

    public GeoJsonOptions withClusterProperty(String s, Expression expression0, Expression expression1) {
    }

    public GeoJsonOptions withClusterRadius(int v) {
    }

    public GeoJsonOptions withLineMetrics(boolean z) {
    }

    public GeoJsonOptions withMaxZoom(int v) {
    }

    public GeoJsonOptions withMinZoom(int v) {
    }

    public GeoJsonOptions withTolerance(float f) {
    }
}

