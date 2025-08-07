package com.mapbox.geojson.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

public abstract class GeoJsonAdapterFactory implements TypeAdapterFactory {
    public static final class GeoJsonAdapterFactoryIml extends GeoJsonAdapterFactory {
        @Override  // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson0, TypeToken typeToken0) {
        }
    }

    public static TypeAdapterFactory create() {
    }
}

