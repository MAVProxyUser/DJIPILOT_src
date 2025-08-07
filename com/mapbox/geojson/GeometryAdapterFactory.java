package com.mapbox.geojson;

import com.google.gson.TypeAdapterFactory;

public abstract class GeometryAdapterFactory implements TypeAdapterFactory {
    private static TypeAdapterFactory geometryTypeFactory;

    public static TypeAdapterFactory create() {
    }
}

