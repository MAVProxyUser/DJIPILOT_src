package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.io.IOException;
import java.util.List;

public final class MultiPolygon implements CoordinateContainer {
    static final class GsonTypeAdapter extends BaseGeometryTypeAdapter {
        GsonTypeAdapter(Gson gson0) {
        }

        @Override  // com.mapbox.geojson.BaseGeometryTypeAdapter
        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, Object object0) {
        }

        CoordinateContainer createCoordinateContainer(String s, BoundingBox boundingBox0, List list0) {
        }

        public MultiPolygon read(JsonReader jsonReader0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader0) throws IOException {
            return this.read(jsonReader0);
        }

        public void write(JsonWriter jsonWriter0, MultiPolygon multiPolygon0) throws IOException {
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter0, Object object0) throws IOException {
        }
    }

    private static final String TYPE;
    private final BoundingBox bbox;
    private final List coordinates;
    private final String type;

    MultiPolygon(String s, BoundingBox boundingBox0, List list0) {
        if(s != null) {
            this.type = s;
            this.bbox = boundingBox0;
            if(list0 != null) {
                this.coordinates = list0;
                return;
            }
            throw new NullPointerException("Null coordinates");
        }
        throw new NullPointerException("Null type");
    }

    @Override  // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
    }

    @Override  // com.mapbox.geojson.CoordinateContainer
    public Object coordinates() {
    }

    public List coordinates() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static MultiPolygon fromJson(String s) {
    }

    public static MultiPolygon fromLngLats(List list0) {
    }

    public static MultiPolygon fromLngLats(List list0, BoundingBox boundingBox0) {
    }

    static MultiPolygon fromLngLats(double[][][][] arr4_f) {
    }

    public static MultiPolygon fromPolygon(Polygon polygon0) {
    }

    public static MultiPolygon fromPolygon(Polygon polygon0, BoundingBox boundingBox0) {
    }

    public static MultiPolygon fromPolygons(List list0) {
    }

    public static MultiPolygon fromPolygons(List list0, BoundingBox boundingBox0) {
    }

    @Override
    public int hashCode() {
    }

    public List polygons() {
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder gsonBuilder0 = new GsonBuilder();
        gsonBuilder0.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return gsonBuilder0.create().toJson(this);
    }

    @Override
    public String toString() {
        return "Polygon{type=" + this.type + ", bbox=" + this.bbox + ", coordinates=" + this.coordinates + "}";
    }

    @Override  // com.mapbox.geojson.GeoJson
    public String type() {
    }

    public static TypeAdapter typeAdapter(Gson gson0) {
    }
}

