package com.mapbox.geojson;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

abstract class BaseCoordinatesTypeAdapter extends TypeAdapter {
    protected Point readPoint(JsonReader jsonReader0) throws IOException {
    }

    protected List readPointList(JsonReader jsonReader0) throws IOException {
    }

    protected void writePoint(JsonWriter jsonWriter0, Point point0) throws IOException {
    }

    protected void writePointList(JsonWriter jsonWriter0, List list0) throws IOException {
    }
}

