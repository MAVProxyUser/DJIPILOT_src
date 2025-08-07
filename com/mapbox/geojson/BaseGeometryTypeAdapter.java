package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

abstract class BaseGeometryTypeAdapter extends TypeAdapter {
    private volatile TypeAdapter boundingBoxAdapter;
    private volatile TypeAdapter coordinatesAdapter;
    private final Gson gson;
    private volatile TypeAdapter stringAdapter;

    BaseGeometryTypeAdapter(Gson gson0, TypeAdapter typeAdapter0) {
    }

    abstract CoordinateContainer createCoordinateContainer(String arg1, BoundingBox arg2, Object arg3);

    public CoordinateContainer readCoordinateContainer(JsonReader jsonReader0) throws IOException {
    }

    public void writeCoordinateContainer(JsonWriter jsonWriter0, CoordinateContainer coordinateContainer0) throws IOException {
    }
}

