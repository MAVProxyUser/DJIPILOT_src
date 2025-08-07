package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.io.IOException;

public final class Feature implements GeoJson {
    static final class GsonTypeAdapter extends TypeAdapter {
        private volatile TypeAdapter boundingBoxTypeAdapter;
        private volatile TypeAdapter geometryTypeAdapter;
        private final Gson gson;
        private volatile TypeAdapter jsonObjectTypeAdapter;
        private volatile TypeAdapter stringTypeAdapter;

        GsonTypeAdapter(Gson gson0) {
        }

        public Feature read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public void write(JsonWriter jsonWriter0, Feature feature0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final Geometry geometry;
    private final String id;
    private final JsonObject properties;
    private final String type;

    Feature(String s, BoundingBox boundingBox0, String s1, Geometry geometry0, JsonObject jsonObject0) {
        if(s != null) {
            this.type = s;
            this.bbox = boundingBox0;
            this.id = s1;
            this.geometry = geometry0;
            this.properties = jsonObject0;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public void addBooleanProperty(String s, Boolean boolean0) {
    }

    public void addCharacterProperty(String s, Character character0) {
    }

    public void addNumberProperty(String s, Number number0) {
    }

    public void addProperty(String s, JsonElement jsonElement0) {
    }

    public void addStringProperty(String s, String s1) {
        this.properties().addProperty(s, s1);
    }

    @Override  // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Feature fromGeometry(Geometry geometry0) {
    }

    public static Feature fromGeometry(Geometry geometry0, JsonObject jsonObject0) {
        if(jsonObject0 == null) {
            jsonObject0 = new JsonObject();
        }
        return new Feature("Feature", null, null, geometry0, jsonObject0);
    }

    public static Feature fromGeometry(Geometry geometry0, JsonObject jsonObject0, BoundingBox boundingBox0) {
    }

    public static Feature fromGeometry(Geometry geometry0, JsonObject jsonObject0, String s) {
    }

    public static Feature fromGeometry(Geometry geometry0, JsonObject jsonObject0, String s, BoundingBox boundingBox0) {
    }

    public static Feature fromGeometry(Geometry geometry0, BoundingBox boundingBox0) {
        return new Feature("Feature", boundingBox0, null, geometry0, new JsonObject());
    }

    public static Feature fromJson(String s) {
        GsonBuilder gsonBuilder0 = new GsonBuilder();
        gsonBuilder0.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        gsonBuilder0.registerTypeAdapterFactory(GeometryAdapterFactory.create());
        Feature feature0 = (Feature)gsonBuilder0.create().fromJson(s, Feature.class);
        return feature0.properties() == null ? new Feature("Feature", feature0.bbox(), feature0.id(), feature0.geometry(), new JsonObject()) : feature0;
    }

    public Geometry geometry() {
    }

    public Boolean getBooleanProperty(String s) {
    }

    public Character getCharacterProperty(String s) {
    }

    public Number getNumberProperty(String s) {
    }

    public JsonElement getProperty(String s) {
    }

    public String getStringProperty(String s) {
    }

    public boolean hasNonNullValueForProperty(String s) {
    }

    public boolean hasProperty(String s) {
    }

    @Override
    public int hashCode() {
    }

    public String id() {
    }

    public JsonObject properties() {
    }

    public JsonElement removeProperty(String s) {
        return this.properties().remove(s);
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String toJson() {
    }

    @Override
    public String toString() {
        return "Feature{type=" + this.type + ", bbox=" + this.bbox + ", id=" + this.id + ", geometry=" + this.geometry + ", properties=" + this.properties + "}";
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String type() {
    }

    public static TypeAdapter typeAdapter(Gson gson0) {
    }
}

