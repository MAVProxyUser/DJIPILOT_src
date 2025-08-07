package com.mapbox.geojson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.exception.GeoJsonException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class ListOfPointCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter {
    @Override  // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader0) throws IOException {
    }

    public List read(JsonReader jsonReader0) throws IOException {
        if(jsonReader0.peek() != JsonToken.NULL) {
            if(jsonReader0.peek() == JsonToken.BEGIN_ARRAY) {
                List list0 = new ArrayList();
                jsonReader0.beginArray();
                while(jsonReader0.peek() == JsonToken.BEGIN_ARRAY) {
                    list0.add(this.readPoint(jsonReader0));
                }
                jsonReader0.endArray();
                return list0;
            }
            throw new GeoJsonException("coordinates should be non-null array of array of double");
        }
        throw new NullPointerException();
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        this.write(jsonWriter0, ((List)object0));
    }

    public void write(JsonWriter jsonWriter0, List list0) throws IOException {
    }
}

