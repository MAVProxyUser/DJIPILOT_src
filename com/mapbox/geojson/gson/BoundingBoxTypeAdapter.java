package com.mapbox.geojson.gson;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.BoundingBox;
import java.io.IOException;

public class BoundingBoxTypeAdapter extends TypeAdapter {
    public BoundingBox read(JsonReader jsonReader0) throws IOException {
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
        return this.read(jsonReader0);
    }

    public void write(JsonWriter jsonWriter0, BoundingBox boundingBox0) throws IOException {
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
    }
}

