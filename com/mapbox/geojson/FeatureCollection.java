package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

public final class FeatureCollection implements GeoJson {
    static final class GsonTypeAdapter extends TypeAdapter {
        private volatile TypeAdapter boundingBoxAdapter;
        private final Gson gson;
        private volatile TypeAdapter listFeatureAdapter;
        private volatile TypeAdapter stringAdapter;

        GsonTypeAdapter(Gson gson0) {
        }

        public FeatureCollection read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, FeatureCollection featureCollection0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
            this.write(jsonWriter0, ((FeatureCollection)object0));
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List features;
    private final String type;

    FeatureCollection(String s, BoundingBox boundingBox0, List list0) {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public List features() {
    }

    public static FeatureCollection fromFeature(Feature feature0) {
    }

    public static FeatureCollection fromFeature(Feature feature0, BoundingBox boundingBox0) {
    }

    public static FeatureCollection fromFeatures(List list0) {
    }

    public static FeatureCollection fromFeatures(List list0, BoundingBox boundingBox0) {
    }

    public static FeatureCollection fromFeatures(Feature[] arr_feature) {
    }

    public static FeatureCollection fromFeatures(Feature[] arr_feature, BoundingBox boundingBox0) {
    }

    public static FeatureCollection fromJson(String s) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String toJson() {
    }

    @Override
    public String toString() {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String type() {
    }

    public static TypeAdapter typeAdapter(Gson gson0) {
    }
}

