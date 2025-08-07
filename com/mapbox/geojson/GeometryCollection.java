package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public final class GeometryCollection implements Geometry {
    static final class GsonTypeAdapter extends TypeAdapter {
        private volatile TypeAdapter boundingBoxTypeAdapter;
        private final Gson gson;
        private volatile TypeAdapter listGeometryAdapter;
        private volatile TypeAdapter stringTypeAdapter;

        GsonTypeAdapter(Gson gson0) {
            this.gson = gson0;
        }

        public GeometryCollection read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
        }

        public void write(JsonWriter jsonWriter0, GeometryCollection geometryCollection0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List geometries;
    private final String type;

    GeometryCollection(String s, BoundingBox boundingBox0, List list0) {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static GeometryCollection fromGeometries(List list0) {
    }

    public static GeometryCollection fromGeometries(List list0, BoundingBox boundingBox0) {
    }

    public static GeometryCollection fromGeometry(Geometry geometry0) {
    }

    public static GeometryCollection fromGeometry(Geometry geometry0, BoundingBox boundingBox0) {
        return new GeometryCollection("GeometryCollection", boundingBox0, Arrays.asList(new Geometry[]{geometry0}));
    }

    public static GeometryCollection fromJson(String s) {
    }

    public List geometries() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String toJson() {
    }

    @Override
    public String toString() {
        return "GeometryCollection{type=" + this.type + ", bbox=" + this.bbox + ", geometries=" + this.geometries + "}";
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String type() {
    }

    public static TypeAdapter typeAdapter(Gson gson0) {
    }
}

